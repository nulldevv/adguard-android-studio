package lowered.G8;

/** G8.b$c */
public final class b$c {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.A8.i0) self).$init();
        return;
    }

    /** k(LA8/h0;)LA8/l0; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.n8.b ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.n8.b.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o0 = ((api.n8.b) arg1).b();
                    i0 = ((api.A8.l0) o0).b();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.A8.n0.$allocate();
                    o1 = api.A8.x0.OUT_VARIANCE;
                    arg1 = ((api.n8.b) arg1).b();
                    arg1 = ((api.A8.l0) arg1).getType();
                    ((api.A8.n0) o0).$init(o1, arg1);
                    return o0;
                case 7:
                    arg1 = ((api.n8.b) arg1).b();
                    return arg1;
            }
        }
    }
}
