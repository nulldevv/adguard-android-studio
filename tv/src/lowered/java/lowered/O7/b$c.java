package lowered.O7;

/** O7.b$c */
public final class b$c {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.I7.i0) self).$init();
        return;
    }

    /** k(LI7/h0;)LI7/l0; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (arg1 instanceof api.v7.b ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.v7.b.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o0 = ((api.v7.b) arg1).b();
                    i0 = ((api.I7.l0) o0).b();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.I7.n0.$allocate();
                    o1 = api.I7.x0.OUT_VARIANCE;
                    arg1 = ((api.v7.b) arg1).b();
                    arg1 = ((api.I7.l0) arg1).getType();
                    ((api.I7.n0) o0).$init(o1, arg1);
                    return o0;
                case 7:
                    arg1 = ((api.v7.b) arg1).b();
                    return arg1;
            }
        }
    }
}
