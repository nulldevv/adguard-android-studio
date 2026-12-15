package p6;

import java.security.NoSuchAlgorithmException;
import o6.A;

/** StreamingAeadUtil.java */
public final class f {
    private f() {}

    public static String a(A value) {
        int number = f$a.a[value.ordinal()];
        if (number != 1) {
            if (number != 2) {
                if (number != 3) {
                    if (number != 4) {
                        if (number == 5) {
                            return "HmacSha512";
                        } else {
                            StringBuilder builder = new StringBuilder();
                            builder.append("hash unsupported for HMAC: ");
                            builder.append(value);
                            throw propagate(new NoSuchAlgorithmException(builder.toString()));
                        }
                    } else {
                        return "HmacSha384";
                    }
                } else {
                    return "HmacSha256";
                }
            } else {
                return "HmacSha224";
            }
        } else {
            return "HmacSha1";
        }
    }

    // Match the Android signature while preserving the original exception object.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException propagate(Throwable failure) throws T {
        throw (T) failure;
    }
}
