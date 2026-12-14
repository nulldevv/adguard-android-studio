package lowered.X7;

/** X7.v0 */
public final class v0 {
    /** Lc8/F; */
    public static Object a;
    /** Lc8/F; */
    public static Object b;
    /** Lc8/F; */
    public static Object c;
    /** Lc8/F; */
    public static Object d;
    /** Lc8/F; */
    public static Object e;
    /** LX7/W; */
    public static Object f;
    /** LX7/W; */
    public static Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.c8.F.$allocate();
        o1 = "COMPLETING_ALREADY";
        ((api.c8.F) o0).$init(o1);
        api.X7.v0.a = o0;
        o0 = api.c8.F.$allocate();
        o1 = "COMPLETING_WAITING_CHILDREN";
        ((api.c8.F) o0).$init(o1);
        api.X7.v0.b = o0;
        o0 = api.c8.F.$allocate();
        o1 = "COMPLETING_RETRY";
        ((api.c8.F) o0).$init(o1);
        api.X7.v0.c = o0;
        o0 = api.c8.F.$allocate();
        o1 = "TOO_LATE_TO_CANCEL";
        ((api.c8.F) o0).$init(o1);
        api.X7.v0.d = o0;
        o0 = api.c8.F.$allocate();
        o1 = "SEALED";
        ((api.c8.F) o0).$init(o1);
        api.X7.v0.e = o0;
        o0 = api.X7.W.$allocate();
        i1 = 0;
        o1 = null;
        ((api.X7.W) o0).$init(i1);
        api.X7.v0.f = o0;
        o0 = api.X7.W.$allocate();
        i1 = 1;
        ((api.X7.W) o0).$init(i1);
        api.X7.v0.g = o0;
        return;
    }

    /** a()Lc8/F; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.X7.v0.a;
        return o0;
    }

    /** b()Lc8/F; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.X7.v0.c;
        return o0;
    }

    /** c()LX7/W; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.X7.v0.g;
        return o0;
    }

    /** d()LX7/W; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.X7.v0.f;
        return o0;
    }

    /** e()Lc8/F; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.X7.v0.e;
        return o0;
    }

    /** f()Lc8/F; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.X7.v0.d;
        return o0;
    }

    /** g(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.i0 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.X7.j0.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.X7.i0.class);
                    ((api.X7.j0) o0).$init(arg1);
                    arg1 = o0;
                case 2:
                    return arg1;
            }
        }
    }

    /** h(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.j0 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.X7.j0.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.X7.j0) o0).a;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = o0;
                case 7:
                    return arg1;
            }
        }
    }
}
