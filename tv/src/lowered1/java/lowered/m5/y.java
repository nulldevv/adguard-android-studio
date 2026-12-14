package lowered.m5;

/** m5.y */
public final class y {

    /** a()I */
    public static int a() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f5.t.a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    return i0;
                case 2:
                    i0 = -1;
                    return i0;
            }
        }
    }

    /** b()Z */
    public static int b() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "java.vendor";
        o0 = api.java.lang.System.getProperty(o0);
        o1 = "The Android Project";
        i0 = ((api.java.lang.String) o1).$equals(o0);
        return i0;
    }

    /** c(Ljava/nio/ByteBuffer;J)V */
    public static void c(Object arg1, long arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(l0, arg2);
                    if (i0 > 0) { block = 3; continue; }
                case 1:
                    l0 = 4294967296L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    iA1 = (int) arg2;
                    ((api.java.nio.ByteBuffer) arg1).putInt(iA1);
                    return;
                case 3:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    oA1 = "Index out of range";
                    ((api.java.security.GeneralSecurityException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }
}
