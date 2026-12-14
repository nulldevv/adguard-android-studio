package lowered.N4;

/** N4.c */
public final class c {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.C5.b) self).$init(o0, i1, o0);
        return;
    }

    /** g(Ljava/util/List;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                    o2 = ((api.e7.n) o1).c();
                    o2 = bridge.Runtime.cast(o2, api.kotlin.reflect.KClass.class);
                    o2 = api.s7.a.b(o2);
                    o1 = ((api.e7.n) o1).d();
                    o1 = bridge.Runtime.cast(o1, api.kotlin.reflect.KClass.class);
                    o1 = api.s7.a.b(o1);
                    o1 = api.e7.t.a(o2, o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    ((api.C5.b) self).f(o0);
                    return;
            }
        }
    }
}
