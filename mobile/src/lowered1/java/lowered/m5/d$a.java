package lowered.m5;

/** m5.d$a */
public final class d$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Number;Ljava/lang/Number;)I */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "n1";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "n2";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = (arg1 instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = (arg2 instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    iA2 = ((api.java.lang.Number) arg2).intValue();
                    iA1 = api.kotlin.jvm.internal.p.i(iA1, iA2);
                    block = 19; continue;
                case 3:
                    i0 = (arg1 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = (arg2 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    iA2 = ((api.java.lang.Number) arg2).intValue();
                    iA1 = api.kotlin.jvm.internal.p.i(iA1, iA2);
                    block = 19; continue;
                case 6:
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    i0 = (arg2 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Number) arg2).floatValue());
                    iA1 = api.java.lang.Float.compare(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA2));
                    block = 19; continue;
                case 9:
                    i0 = (arg1 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    i0 = (arg2 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    lA1 = Double.doubleToRawLongBits(((api.java.lang.Number) arg2).doubleValue());
                    iA1 = api.java.lang.Double.compare(Double.longBitsToDouble(l0), Double.longBitsToDouble(lA1));
                    block = 19; continue;
                case 12:
                    i0 = (arg1 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 13:
                    i0 = (arg2 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    lA1 = ((api.java.lang.Number) arg2).longValue();
                    iA1 = api.kotlin.jvm.internal.p.j(l0, lA1);
                    block = 19; continue;
                case 15:
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    i0 = (arg2 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    iA2 = ((api.java.lang.Number) arg2).intValue();
                    iA1 = api.kotlin.jvm.internal.p.i(iA1, iA2);
                    block = 19; continue;
                case 18:
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    lA1 = ((api.java.lang.Number) arg2).longValue();
                    iA1 = api.kotlin.jvm.internal.p.j(l0, lA1);
                case 19:
                    return iA1;
            }
        }
    }

    /** compare(Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int compare(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
        iA1 = ((api.m5.d$a) self).a(arg1, arg2);
        return iA1;
    }
}
