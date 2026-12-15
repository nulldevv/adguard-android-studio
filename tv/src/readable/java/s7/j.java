package s7;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/** Internal.java */
public class j {
    private j() {}

    public static final byte[] a;
    public static final ByteBuffer b;

    static {
        byte[] bytes = new byte[0];
        a = bytes;
        b = ByteBuffer.wrap(bytes);
    }

    public static boolean a(byte[] bytes) {
        return y.e(bytes);
    }

    public static String b(byte[] bytes) {
        try {
            return new String(bytes, "UTF-8");
        } catch (UnsupportedEncodingException unsupportedEncodingException) {
            throw new RuntimeException("UTF-8 not supported?", unsupportedEncodingException);
        }
    }
}
