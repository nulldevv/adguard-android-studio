package p6;

import b6.v;
import b6.z;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;

/** StreamingAeadHelper.java */
public final class e implements z {
    public v a;

    public e(v value) {
        if (value.e() != null) {
            this.a = value;
        } else {
            throw propagate(new GeneralSecurityException("Missing primary primitive."));
        }
    }

    public OutputStream a(OutputStream outputStream, byte[] bytes) {
        return ((z)this.a.e().g()).a(outputStream, bytes);
    }

    public InputStream b(InputStream inputStream, byte[] bytes) {
        return new c(this.a, inputStream, bytes);
    }

    // Match the Android signature while preserving the original exception object.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException propagate(Throwable failure) throws T {
        throw (T) failure;
    }
}
