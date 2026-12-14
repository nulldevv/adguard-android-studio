package lowered.E2;

/** E2.b */
public final class b {
    /** LE2/c; */
    public Object e;
    /** Ljava/util/ArrayList; */
    public Object i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.E2.b) self).i = o0;
        return;
    }

    /** a(LE2/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.E2.b) self).e;
                    i0 = api.kotlin.jvm.internal.p.a(o0, arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.E2.b) self).e = arg1;
                    o0 = ((api.E2.b) self).i;
                    o0 = api.n6.q.Z0(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E2.a.class);
                    ((api.E2.a) o1).a(self, arg1);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }
}
