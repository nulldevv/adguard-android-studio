package X4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import k5.I$c;

/** CryptoFormat.java */
public final class d {
    private d() {}

    public static final byte[] a = new byte[0];

    public static byte[] a(I$c value) throws java.security.GeneralSecurityException {
        int number = d$a.a[value.c0().ordinal()];
        if (number == 1 || number == 2) {
            return ByteBuffer.allocate(5).put((byte)0).putInt(value.b0()).array();
        } else if (number == 3) {
            return ByteBuffer.allocate(5).put((byte)1).putInt(value.b0()).array();
        } else if (number == 4) {
            return a;
        } else {
            throw new GeneralSecurityException("unknown output prefix type");
        }
    }
}
