package h5;

import c5.b$b;
import g5.g;
import g5.i;
import java.security.GeneralSecurityException;

/** ChunkedHmacImpl.java */
public final class c implements g {
    public static final b$b b = b$b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    public final i a;

    public c(i value) {
        if (b.isCompatible()) {
            this.a = value;
        } else {
            throw propagate(new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available."));
        }
    }

    // Match the Android signature while preserving the original exception object.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException propagate(Throwable failure) throws T {
        throw (T) failure;
    }
}
