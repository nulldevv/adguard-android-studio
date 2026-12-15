package m5;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Locale;
import java.util.regex.Pattern;

/** Validators.java */
public final class z {
    private z() {}

    public static final Pattern a = Pattern.compile(
        String.format(
            "^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s$",
            "([0-9a-zA-Z\\-\\.\\_~])+",
            "([0-9a-zA-Z\\-\\.\\_~])+",
            "([0-9a-zA-Z\\-\\.\\_~])+",
            "([0-9a-zA-Z\\-\\.\\_~])+"
        ),
        2
    );
    public static final Pattern b = Pattern.compile(
        String.format(
            "^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s/cryptoKeyVersions/%s$",
            "([0-9a-zA-Z\\-\\.\\_~])+",
            "([0-9a-zA-Z\\-\\.\\_~])+",
            "([0-9a-zA-Z\\-\\.\\_~])+",
            "([0-9a-zA-Z\\-\\.\\_~])+",
            "([0-9a-zA-Z\\-\\.\\_~])+"
        ),
        2
    );

    public static void a(int number) throws java.security.InvalidAlgorithmParameterException {
        if (number != 16 && number != 32) {
            throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", number * 8));
        }
    }

    public static String b(String text, String text2) {
        if (text2.toLowerCase(Locale.US).startsWith(text)) {
            return text2.substring(text.length());
        } else {
            throw new IllegalArgumentException(String.format("key URI must start with %s", text));
        }
    }

    public static void c(int number, int number2) throws java.security.GeneralSecurityException {
        if (number < 0 || number > number2) {
            throw new GeneralSecurityException(String.format("key has version %d; only keys with version in range [0..%d] are supported", number, number2));
        }
    }
}
