import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static final int ITERATIONS = 600000;
    private static final int MIN_ITERATIONS = 1;
    private static final int MAX_ITERATIONS = 1000000;

    private static final int SALT_LENGTH = 16;
    private static final int KEY_LENGTH = 256;
    private static final int HASH_LENGTH = KEY_LENGTH / 8;

    private static final String ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final String HASH_PREFIX = "pbkdf2_sha256";

    private static final SecureRandom RANDOM = new SecureRandom();

    // Generate a secure password hash
    public static String hashPassword(char[] password) {

        if (password == null || password.length == 0) {
            throw new IllegalArgumentException(
                    "Password cannot be null or empty."
            );
        }

        byte[] salt = new byte[SALT_LENGTH];
        RANDOM.nextBytes(salt);

        byte[] hash = generateHash(password, salt);

        return HASH_PREFIX + "$" + ITERATIONS + "$"
                + Base64.getEncoder().encodeToString(salt)
                + "$"
                + Base64.getEncoder().encodeToString(hash);
    }

    // Verify password against stored hash
    public static boolean verifyPassword(
            char[] password,
            String storedHash) {

        if (password == null || password.length == 0
                || storedHash == null || storedHash.isEmpty()) {
            return false;
        }

        try {
            String[] parts = storedHash.split("\\$", -1);

            if (parts.length != 4
                    || !HASH_PREFIX.equals(parts[0])) {
                return false;
            }

            int iterations = Integer.parseInt(parts[1]);

            if (iterations < MIN_ITERATIONS
                    || iterations > MAX_ITERATIONS) {
                return false;
            }

            byte[] salt = Base64.getDecoder().decode(parts[2]);
            byte[] expectedHash =
                    Base64.getDecoder().decode(parts[3]);

            if (salt.length != SALT_LENGTH
                    || expectedHash.length != HASH_LENGTH) {
                return false;
            }

            byte[] actualHash = generateHash(
                    password,
                    salt,
                    iterations
            );

            return MessageDigest.isEqual(
                    expectedHash,
                    actualHash
            );

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    // Generate hash using default iteration count
    private static byte[] generateHash(
            char[] password,
            byte[] salt) {

        return generateHash(password, salt, ITERATIONS);
    }

    // Generate hash using specified iteration count
    private static byte[] generateHash(
            char[] password,
            byte[] salt,
            int iterations) {

        PBEKeySpec spec = new PBEKeySpec(
                password,
                salt,
                iterations,
                KEY_LENGTH
        );

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(ALGORITHM);

            return factory.generateSecret(spec).getEncoded();

        } catch (GeneralSecurityException e) {

            throw new IllegalStateException(
                    "Password hashing failed.",
                    e
            );

        } finally {
            spec.clearPassword();
        }
    }
}