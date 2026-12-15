package l6;

import g6.b$b;
import java.security.GeneralSecurityException;
import k6.g;

/** ChunkedAesCmacImpl.java */
public final class b implements g {
    public static final b$b b = b$b.ALGORITHM_NOT_FIPS;
    public final k6.a a;

    public b(k6.a value) {
        if (b.isCompatible()) {
            this.a = value;
        } else {
            throw propagate(new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode."));
        }
    }

    // Match the Android signature while preserving the original exception object.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException propagate(Throwable failure) throws T {
        throw (T) failure;
    }
}
