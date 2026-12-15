package b6;

import java.security.GeneralSecurityException;

/** SecretKeyAccess.java */
public final class y {
    public static final y a = new y();

    public static y a() {
        return a;
    }

    public static y b(y value) throws java.security.GeneralSecurityException {
        if (value != null) {
            return value;
        } else {
            throw new GeneralSecurityException("SecretKeyAccess is required");
        }
    }
}
