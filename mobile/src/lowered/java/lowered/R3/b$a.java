package lowered.R3;

/** R3.b$a */
public final class b$a {
    /** LR3/b; */
    public Object a;

    /** <init>(LR3/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.R3.b$a) self).a = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/net/URL;J)V */
    public static void a(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.R3.b$a) self).a;
                    o0 = api.R3.b.b(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.Q3.c.class);
                    o2 = ((api.java.net.URL) arg1).$toString();
                    o3 = "toString(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    ((api.Q3.c) o1).a(o2, arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
