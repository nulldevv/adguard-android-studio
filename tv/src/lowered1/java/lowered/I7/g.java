package lowered.I7;

/** I7.g */
public abstract class g {
    /** LH7/i; */
    public Object b;
    public boolean c;

    /** h()Ljava/util/Collection; */
    public abstract Object h();

    /** l()LR6/e0; */
    public abstract Object l();

    /** <init>(LH7/n;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "storageManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.I7.m) self).$init();
        o0 = api.I7.g$c.$allocate();
        ((api.I7.g$c) o0).$init(self);
        o1 = api.I7.g$d.e;
        o2 = api.I7.g$e.$allocate();
        ((api.I7.g$e) o2).$init(self);
        arg1 = ((api.H7.n) arg1).e(o0, o1, o2);
        ((api.I7.g) self).b = arg1;
        return;
    }

    /** f(LI7/g;LI7/h0;Z)Ljava/util/Collection; */
    public static Object f(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.I7.g) arg1).g(arg2, arg3);
        return arg1;
    }

    /** g(LI7/h0;Z)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.I7.g ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I7.g.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.I7.g) o0).b;
                    o1 = ((api.B6.a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.I7.g$b.class);
                    o1 = ((api.I7.g$b) o1).a();
                    oA2 = ((api.I7.g) o0).j(arg2);
                    oA2 = api.n6.q.H0(o1, oA2);
                    if (oA2 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    oA2 = ((api.I7.h0) arg1).o();
                    arg1 = "getSupertypes(...)";
                    api.kotlin.jvm.internal.p.e(oA2, arg1);
                case 7:
                    return oA2;
            }
        }
    }

    /** i()LI7/G; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** j(Z)Ljava/util/Collection; */
    public static Object j(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.n6.q.m();
        return oA1;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I7.g) self).c;
        return i0;
    }

    /** m()Ljava/util/List; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.g) self).b;
        o0 = ((api.B6.a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.I7.g$b.class);
        o0 = ((api.I7.g$b) o0).b();
        return o0;
    }

    /** o()Ljava/util/Collection; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.g) self).m();
        return o0;
    }

    /** p(LJ7/g;)LI7/h0; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.I7.g$a.$allocate();
        ((api.I7.g$a) o0).$init(self, arg1);
        return o0;
    }

    /** s(Ljava/util/List;)Ljava/util/List; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "supertypes";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** t(LI7/G;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return;
    }

    /** u(LI7/G;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return;
    }
}
