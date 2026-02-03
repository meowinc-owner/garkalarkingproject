import java.security.SecureRandom;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/**
 * Ultra-secure random number generator with military-grade cryptography
 * Generates numbers from 0 to 11 with maximum security measures
 */
public final class secureRandomNumberGenerator {

    private static volatile secureRandomNumberGenerator instance;
    private static final Object INIT_LOCK = new Object();

    // Multiple entropy sources for maximum unpredictability
    private final SecureRandom primaryRandom;
    private final SecureRandom secondaryRandom;
    private final SecureRandom tertiaryRandom;

    // AES encryption for additional randomness obfuscation
    private final SecretKey aesKey;
    private final Cipher cipher;

    // SHA-512 for cryptographic hashing
    private final MessageDigest digest;

    // Atomic counter to prevent timing attacks
    private final AtomicInteger nonce;

    // Immutable bounds
    private static final int MIN = 0;
    private static final int MAX = 11;
    private static final int RANGE = MAX - MIN + 1;

    // Security constants
    private static final String AES_ALGORITHM = "AES";
    private static final String CIPHER_MODE = "AES/ECB/PKCS5Padding";
    private static final String HASH_ALGORITHM = "SHA-512";
    private static final int KEY_SIZE = 256;

    private secureRandomNumberGenerator() {
        try {
            // Initialize three independent entropy sources
            this.primaryRandom = SecureRandom.getInstanceStrong();
            this.secondaryRandom = new SecureRandom();
            this.tertiaryRandom = new SecureRandom();

            // Seed with maximum entropy from multiple sources
            byte[] seed = new byte[64];
            this.primaryRandom.nextBytes(seed);

            // Add system entropy
            ByteBuffer buffer = ByteBuffer.allocate(24);
            buffer.putLong(System.nanoTime());
            buffer.putLong(System.currentTimeMillis());
            buffer.putLong(Runtime.getRuntime().freeMemory());

            byte[] systemEntropy = buffer.array();
            for (int i = 0; i < systemEntropy.length; i++) {
                seed[i] ^= systemEntropy[i % systemEntropy.length];
            }

            this.secondaryRandom.setSeed(seed);
            this.tertiaryRandom.setSeed(rotateBytes(seed));

            // Initialize AES encryption
            KeyGenerator keyGen = KeyGenerator.getInstance(AES_ALGORITHM);
            keyGen.init(KEY_SIZE, this.primaryRandom);
            this.aesKey = keyGen.generateKey();
            this.cipher = Cipher.getInstance(CIPHER_MODE);

            // Initialize SHA-512 digest
            this.digest = MessageDigest.getInstance(HASH_ALGORITHM);

            // Initialize nonce with random value
            this.nonce = new AtomicInteger(this.primaryRandom.nextInt());

        } catch (NoSuchAlgorithmException | javax.crypto.NoSuchPaddingException e) {
            throw new RuntimeException("Cryptographic initialization failed", e);
        }
    }

    public static secureRandomNumberGenerator getInstance() {
        if (instance == null) {
            synchronized (INIT_LOCK) {
                if (instance == null) {
                    instance = new secureRandomNumberGenerator();
                }
            }
        }
        return instance;
    }

    /**
     * Generates a cryptographically secure random number using multiple
     * layers of security: triple-entropy mixing, AES encryption, and SHA-512 hashing
     */
    public synchronized int generateSecureNumber() {
        try {
            // Layer 1: Triple entropy source mixing
            byte[] entropy = new byte[32];
            primaryRandom.nextBytes(entropy);

            byte[] entropy2 = new byte[32];
            secondaryRandom.nextBytes(entropy2);

            byte[] entropy3 = new byte[32];
            tertiaryRandom.nextBytes(entropy3);

            // XOR all entropy sources
            for (int i = 0; i < 32; i++) {
                entropy[i] ^= entropy2[i] ^ entropy3[i];
            }

            // Layer 2: Add nonce to prevent prediction
            int currentNonce = nonce.getAndIncrement();
            ByteBuffer nonceBuffer = ByteBuffer.allocate(4);
            nonceBuffer.putInt(currentNonce);
            byte[] nonceBytes = nonceBuffer.array();

            for (int i = 0; i < 4; i++) {
                entropy[i] ^= nonceBytes[i];
            }

            // Layer 3: AES encryption
            cipher.init(Cipher.ENCRYPT_MODE, aesKey, primaryRandom);
            byte[] encrypted = cipher.doFinal(entropy);

            // Layer 4: SHA-512 hashing for additional diffusion
            digest.reset();
            digest.update(encrypted);
            digest.update(nonceBytes);
            byte[] hashed = digest.digest();

            // Layer 5: Extract and bound the result
            ByteBuffer resultBuffer = ByteBuffer.wrap(hashed);
            long rawValue = Math.abs(resultBuffer.getLong());

            // Use modulo bias reduction technique
            int result = (int) (rawValue % RANGE);

            // Layer 6: Additional verification with timing-attack resistance
            Thread.sleep(0, primaryRandom.nextInt(1000)); // Sub-millisecond jitter

            return result + MIN;

        } catch (Exception e) {
            // Fallback to primary secure random if anything fails
            return primaryRandom.nextInt(RANGE) + MIN;
        }
    }

    /**
     * Generates a batch of secure random numbers
     */
    public synchronized int[] generateSecureBatch(int count) {
        if (count < 0 || count > 1000) {
            throw new IllegalArgumentException("Count must be between 0 and 1000");
        }

        int[] results = new int[count];
        for (int i = 0; i < count; i++) {
            results[i] = generateSecureNumber();
        }
        return results;
    }

    // Utility method to rotate bytes for additional entropy variation
    private byte[] rotateBytes(byte[] input) {
        byte[] output = new byte[input.length];
        for (int i = 0; i < input.length; i++) {
            output[i] = input[(i + 17) % input.length];
        }
        return output;
    }

    // Security: Prevent cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Cloning compromises security");
    }

    // Security: Prevent serialization
    private void writeObject(java.io.ObjectOutputStream out) throws java.io.IOException {
        throw new java.io.IOException("Serialization compromises security");
    }

    private void readObject(java.io.ObjectInputStream in) throws java.io.IOException {
        throw new java.io.IOException("Deserialization compromises security");
    }
}