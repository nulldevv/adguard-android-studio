package lowered.t2;

/** Traffic.kt (t2.c$a) */
public final class Traffic$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.t2.Traffic$a) self).$init();
        return;
    }

    /** a(J)D */
    public static double a(Object self, long arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        arg1 = Double.doubleToRawLongBits((double) arg1);
        i0 = 0x40000000;
        l0 = Double.doubleToRawLongBits((double) i0);
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) / Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(arg1);
    }

    /** b(J)D */
    public static double b(Object self, long arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        arg1 = Double.doubleToRawLongBits((double) arg1);
        i0 = 1024;
        l0 = Double.doubleToRawLongBits((double) i0);
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) / Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(arg1);
    }

    /** c(J)D */
    public static double c(Object self, long arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        arg1 = Double.doubleToRawLongBits((double) arg1);
        i0 = 0x100000;
        l0 = Double.doubleToRawLongBits((double) i0);
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) / Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(arg1);
    }

    /** d(J)Lt2/c; */
    public static Object d(Object self, long traffic) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(traffic, l0);
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    oA1 = api.t2.Traffic$b.KB;
                    l0 = 0L;
                    block = 9; continue;
                case 2:
                    l0 = 1024L;
                    i0 = Long.compare(traffic, l0);
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    oA1 = api.t2.Traffic$b.KB;
                    l0 = 4607182418800017408L;
                    block = 9; continue;
                case 4:
                    l0 = 1048576L;
                    i0 = Long.compare(traffic, l0);
                    if (i0 >= 0) { block = 6; continue; }
                case 5:
                    l0 = Double.doubleToRawLongBits(((api.t2.Traffic$a) self).b(traffic));
                    oA1 = api.t2.Traffic$b.KB;
                    block = 9; continue;
                case 6:
                    l0 = 1073741824L;
                    i0 = Long.compare(traffic, l0);
                    if (i0 >= 0) { block = 8; continue; }
                case 7:
                    l0 = Double.doubleToRawLongBits(((api.t2.Traffic$a) self).c(traffic));
                    oA1 = api.t2.Traffic$b.MB;
                    block = 9; continue;
                case 8:
                    l0 = Double.doubleToRawLongBits(((api.t2.Traffic$a) self).a(traffic));
                    oA1 = api.t2.Traffic$b.GB;
                case 9:
                    oA2 = api.t2.Traffic.$allocate();
                    ((api.t2.Traffic) oA2).$init(Double.longBitsToDouble(l0), oA1);
                    return oA2;
            }
        }
    }
}
