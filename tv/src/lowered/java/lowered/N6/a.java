package lowered.N6;

/** N6.a */
public final class a {
    /** LN6/a; */
    public static Object a;
    /** Ljava/util/Set; */
    public static Object b;
    /** Lq7/b; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N6.a.$allocate();
                    ((api.N6.a) o0).$init();
                    api.N6.a.a = o0;
                    o1 = api.a7.B.a;
                    o2 = api.a7.B.l;
                    o3 = api.a7.B.m;
                    o4 = api.a7.B.d;
                    o5 = api.a7.B.f;
                    o6 = api.a7.B.i;
                    o0 = new api.q7.c[] {(api.q7.c) o1, (api.q7.c) o2, (api.q7.c) o3, (api.q7.c) o4, (api.q7.c) o5, (api.q7.c) o6};
                    o0 = api.n6.q.p(o0);
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.q7.c.class);
                    o2 = api.q7.b.m(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    api.N6.a.b = o1;
                    o0 = api.a7.B.j;
                    o0 = api.q7.b.m(o0);
                    o1 = "topLevel(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    api.N6.a.c = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lq7/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.N6.a.c;
        return o0;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.N6.a.b;
        return o0;
    }

    /** c(Lj7/t;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        o0 = "klass";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.kotlin.jvm.internal.D.$allocate();
        ((api.kotlin.jvm.internal.D) o0).$init();
        o1 = api.N6.a$a.$allocate();
        ((api.N6.a$a) o1).$init(o0);
        i2 = 0;
        o2 = null;
        ((api.j7.t) arg1).c(o1, o2);
        iA1 = ((api.kotlin.jvm.internal.D) o0).e;
        return iA1;
    }
}
