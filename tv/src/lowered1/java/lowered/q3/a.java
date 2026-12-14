package lowered.q3;

/** q3.a */
public final class a {
    /** Lq3/a$a; */
    public static Object b;
    /** LF2/n; */
    public static Object c;
    /** Lq3/g; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q3.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q3.a$a) o0).$init(o1);
        api.q3.a.b = o0;
        o0 = api.F2.q.a;
        o1 = api.q3.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.q3.a.c = o0;
        return;
    }

    /** <init>(Lq3/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q3.a) self).a = arg1;
        return;
    }

    /** a()Lq3/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.q3.b$b.a;
        return o0;
    }

    /** b()Lq3/b; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q3.b$b.a;
                    o1 = api.q3.a.c;
                case 1:
                    try {
                        o0 = ((api.q3.a) self).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = caughtError;
                    o3 = "Adaptation has crashed and can\'t be applied";
                    ((api.F2.n) o1).error(o3, o2);
                case 4:
                    return o0;
            }
        }
    }

    /** c()Lq3/g; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q3.a) self).a;
        return o0;
    }
}
