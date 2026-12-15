package X4;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/** KmsClients.java */
public final class s {
    private s() {}

    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public static r a(String text) {
        for (Object elementOfvar1 : a) {
            r value = (r) elementOfvar1;
            if (value.a(text)) {
                return value;
            }
        }

        StringBuilder builder = new StringBuilder();
        builder.append("No KMS client does support: ");
        builder.append(text);
        throw propagate(new GeneralSecurityException(builder.toString()));
    }

    // Match the Android signature while preserving the original exception object.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException propagate(Throwable failure) throws T {
        throw (T) failure;
    }
}
