package h5;

import c5.b$b;
import g5.g;
import java.security.GeneralSecurityException;

/** ChunkedAesCmacImpl.java */
public final class b implements g {
    public static final b$b b = b$b.ALGORITHM_NOT_FIPS;
    public final g5.a a;

    public b(g5.a value) {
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
