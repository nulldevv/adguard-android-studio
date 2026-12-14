package lowered.v4;

/** v4.b$e */
public final class b$e {
    /** Lv4/b$e; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.v4.b$e.$allocate();
        ((api.v4.b$e) o0).$init();
        api.v4.b$e.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.v4.c.Terabytes;
        i1 = 0;
        o1 = null;
        ((api.v4.b) self).$init(o0, o1);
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
                    l0 = 1125899906842624L;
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
        long l0 = 0L;
        arg1 = Double.doubleToRawLongBits((double) arg1);
        l0 = 1099511627776L;
        l0 = Double.doubleToRawLongBits((double) l0);
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) / Double.longBitsToDouble(l0));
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
                    iA1 = (arg1 instanceof api.v4.b$e ? 1 : 0);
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
        i0 = -890299942;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "UpToPetabytesInTerabytes";
        return o0;
    }
}
