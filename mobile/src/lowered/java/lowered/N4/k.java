package lowered.N4;

/** N4.k */
public final class k {

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.N4.b0) self).$init(arg1);
        return;
    }

    /** d(Lkotlin/jvm/functions/Function1;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "action";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.N4.b0) self).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
