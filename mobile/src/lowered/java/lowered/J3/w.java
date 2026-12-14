package lowered.J3;

/** J3.w */
public final class w {
    /** LJ3/w; */
    public static Object a;
    /** LC3/n; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.J3.w.$allocate();
        ((api.J3.w) o0).$init();
        api.J3.w.a = o0;
        o0 = api.C3.q.a;
        o1 = api.J3.w.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.J3.w.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Long;)LJ3/l; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 15; continue; }
                case 1:
                    l1 = ((api.java.lang.Number) arg1).longValue();
                    l3 = 0L;
                    i1 = Long.compare(l1, l3);
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                case 4:
                    if (arg1 == null) { block = 15; continue; }
                case 5:
                    l0 = ((api.java.lang.Long) arg1).longValue();
                    l5 = api.x5.i.a();
                    l7 = l5 - l0;
                    iA1 = Long.compare(l7, l3);
                    if (iA1 >= 0) { block = 7; continue; }
                case 6:
                    arg1 = api.J3.w.b;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Negative elapsed time detected: current=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(l5);
                    o3 = ", start=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(l0);
                    o0 = ". Returning Day_1.";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) arg1).warn(o0);
                    arg1 = api.J3.l.Day_1;
                    return arg1;
                case 7:
                    arg1 = api.O8.b.e;
                    arg1 = api.O8.e.MILLISECONDS;
                    l0 = api.O8.d.q(l7, arg1);
                    l0 = api.O8.b.i(l0);
                    iA1 = Float.floatToRawIntBits((float) l0);
                    i0 = 0x41c00000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
                    i0 = 0x3f800000;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 9; continue; }
                case 8:
                    arg1 = api.J3.l.Day_1;
                    block = 14; continue;
                case 9:
                    i0 = 0x40e00000;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 11; continue; }
                case 10:
                    arg1 = api.J3.l.Week_1;
                    block = 14; continue;
                case 11:
                    i0 = 0x41f00000;
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (iA1 > 0) { block = 13; continue; }
                case 12:
                    arg1 = api.J3.l.Month_1;
                    block = 14; continue;
                case 13:
                    arg1 = api.J3.l.Longtime;
                case 14:
                    return arg1;
                case 15:
                    arg1 = api.J3.w.b;
                    o1 = "Can\'t calculate retention cohort, user hasn\'t started interaction yet";
                    ((api.C3.n) arg1).debug(o1);
                    return o0;
            }
        }
    }
}
