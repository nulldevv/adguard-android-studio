package lowered.w4;

/** w4.d$a */
public final class d$a {
    /** Lw4/d$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.w4.d$a.$allocate();
        ((api.w4.d$a) o0).$init();
        api.w4.d$a.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w4.e.Billions;
        i1 = 0;
        o1 = null;
        ((api.w4.d) self).$init(o0, o1);
        return;
    }

    /** a(J)Z */
    public static int a(Object self, long arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }

    /** c(J)D */
    public static double c(Object self, long arg1) throws Throwable {
        long l0 = 0L;
        arg1 = Double.doubleToRawLongBits((double) arg1);
        l0 = 4741671816366391296L;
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
                    iA1 = (arg1 instanceof api.w4.d$a ? 1 : 0);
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
        i0 = -66332606;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "AlwaysInBillions";
        return o0;
    }
}
