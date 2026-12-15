package m5;

import f5.t;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/** SubtleUtil.java */
public final class y {
    private y() {}

    public static int a() {
        Integer integer = t.a();
        return integer != null ? integer : -1;
    }

    public static boolean b() {
        return "The Android Project".equals(System.getProperty("java.vendor"));
    }

    public static void c(ByteBuffer byteBuffer, long number) throws java.security.GeneralSecurityException {
        if (0L <= number && number < 4294967296L) {
            byteBuffer.putInt((int)number);
        } else {
            throw new GeneralSecurityException("Index out of range");
        }
    }
}
