package b6;

import java.security.GeneralSecurityException;

/** KeyTemplates.java */
public final class m {
    private m() {}

    public static l a(String text) {
        l value = (l)x.i().get(text);
        if (value != null) {
            return value;
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("cannot find key template: ");
            builder.append(text);
            throw propagate(new GeneralSecurityException(builder.toString()));
        }
    }

    // Match the Android signature while preserving the original exception object.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException propagate(Throwable failure) throws T {
        throw (T) failure;
    }
}
