package lowered.J7;

/** J7.h */
public final class h {
    /** LR6/G; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.R6.G.$allocate();
        o1 = "KotlinTypeRefiner";
        ((api.R6.G) o0).$init(o1);
        api.J7.h.a = o0;
        return;
    }

    /** a()LR6/G; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.J7.h.a;
        return o0;
    }

    /** b(LJ7/g;Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "types";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.I7.G.class);
                    o1 = ((api.J7.g) arg1).h(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
