package lowered.z5;

/** z5.b$c */
public final class b$c {
    /** Lz5/b$c; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.z5.b$c.$allocate();
        ((api.z5.b$c) o0).$init();
        api.z5.b$c.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.z5.c.Bytes;
        i1 = 0;
        o1 = null;
        ((api.z5.b) self).$init(o0, o1);
        return;
    }

    /** a(J)Z */
    public static int a(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 1024L;
                    iA1 = Long.compare(arg1, l0);
                    if (iA1 >= 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    oA1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** c(J)D */
    public static double c(Object self, long arg1) throws Throwable {
        arg1 = Double.doubleToRawLongBits((double) arg1);
        return Double.longBitsToDouble(arg1);
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = (arg1 instanceof api.z5.b$c ? 1 : 0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = -805747847;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "UpToKilobytesInBytes";
        return o0;
    }
}
