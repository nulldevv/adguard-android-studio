package lowered.b6;

/** b6.d */
public final class d {
    /** [B */
    public static byte[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new byte[i0];
        api.b6.d.a = o0;
        return;
    }

    /** a(Lo6/I$c;)[B */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b6.d$a.a;
                    o1 = ((api.o6.I$c) arg1).c0();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 5;
                    i2 = 1;
                    if (i0 == i2) { block = 7; continue; }
                case 1:
                    i3 = 2;
                    if (i0 == i3) { block = 7; continue; }
                case 2:
                    i3 = 3;
                    if (i0 == i3) { block = 6; continue; }
                case 3:
                    iA0 = 4;
                    if (i0 != iA0) { block = 5; continue; }
                case 4:
                    arg1 = api.b6.d.a;
                    return arg1;
                case 5:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "unknown output prefix type";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    o0 = api.java.nio.ByteBuffer.allocate(i1);
                    o0 = ((api.java.nio.ByteBuffer) o0).put(i2);
                    iA0 = ((api.o6.I$c) arg1).b0();
                    arg1 = ((api.java.nio.ByteBuffer) o0).putInt(iA0);
                    arg1 = ((api.java.nio.ByteBuffer) arg1).array();
                    return arg1;
                case 7:
                    o0 = api.java.nio.ByteBuffer.allocate(i1);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.nio.ByteBuffer) o0).put(i1);
                    iA0 = ((api.o6.I$c) arg1).b0();
                    arg1 = ((api.java.nio.ByteBuffer) o0).putInt(iA0);
                    arg1 = ((api.java.nio.ByteBuffer) arg1).array();
                    return arg1;
            }
        }
    }
}
