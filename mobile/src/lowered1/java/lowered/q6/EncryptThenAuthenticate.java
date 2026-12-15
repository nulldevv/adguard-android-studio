package lowered.q6;

/** EncryptThenAuthenticate.java (q6.j) */
public final class EncryptThenAuthenticate {
    /** Lq6/o; */
    public Object a;
    /** Lb6/t; */
    public Object b;
    public int c;

    /** <init>(Lq6/o;Lb6/t;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.q6.EncryptThenAuthenticate) self).a = arg1;
        ((api.q6.EncryptThenAuthenticate) self).b = arg2;
        ((api.q6.EncryptThenAuthenticate) self).c = arg3;
        return;
    }

    /** a([B[B)[B */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q6.EncryptThenAuthenticate) self).a;
                    arg1 = ((api.q6.IndCpaCipher) o0).a(arg1);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                    arg2 = new byte[iA2];
                case 2:
                    i0 = 8;
                    o1 = api.java.nio.ByteBuffer.allocate(i0);
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    l2 = (long) i2;
                    l4 = 8L;
                    l2 = l2 * l4;
                    o1 = ((api.java.nio.ByteBuffer) o1).putLong(l2);
                    o1 = ((api.java.nio.ByteBuffer) o1).array();
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    o1 = ((api.q6.EncryptThenAuthenticate) self).b;
                    arg2 = new byte[][] {(byte[]) arg2, (byte[]) arg1, (byte[]) o0};
                    arg2 = api.q6.Bytes.a(arg2);
                    arg2 = ((api.b6.Mac) o1).b(arg2);
                    arg1 = new byte[][] {(byte[]) arg1, (byte[]) arg2};
                    arg1 = api.q6.Bytes.a(arg1);
                    return arg1;
            }
        }
    }

    /** b([B[B)[B */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.q6.EncryptThenAuthenticate) self).c;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 - i1;
                    i1 = 0;
                    o1 = null;
                    o0 = api.java.util.Arrays.copyOfRange(arg1, i1, i0);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = ((api.q6.EncryptThenAuthenticate) self).c;
                    i2 = i2 - i3;
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOfRange(arg1, i2, i3);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = new byte[i1];
                case 3:
                    i1 = 8;
                    o2 = api.java.nio.ByteBuffer.allocate(i1);
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    l3 = (long) i3;
                    l5 = 8L;
                    l3 = l3 * l5;
                    o2 = ((api.java.nio.ByteBuffer) o2).putLong(l3);
                    o2 = ((api.java.nio.ByteBuffer) o2).array();
                    o1 = api.java.util.Arrays.copyOf$4(o2, i1);
                    o2 = ((api.q6.EncryptThenAuthenticate) self).b;
                    arg2 = new byte[][] {(byte[]) arg2, (byte[]) o0, (byte[]) o1};
                    arg2 = api.q6.Bytes.a(arg2);
                    ((api.b6.Mac) o2).a(arg1, arg2);
                    arg1 = ((api.q6.EncryptThenAuthenticate) self).a;
                    arg1 = ((api.q6.IndCpaCipher) arg1).b(o0);
                    return arg1;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "ciphertext too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
