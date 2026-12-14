package lowered.E;

/** E.b */
public final class b {
    /** LE/b$c; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** Lp2/e; */
    public Object a;
    /** Lh/l; */
    public Object b;
    /** LE/c; */
    public Object c;
    /** Lp2/M; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E.b$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E.b$c) o0).$init(o1);
        api.E.b.e = o0;
        o0 = api.F2.q.a;
        o1 = api.E.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.E.b.f = o0;
        return;
    }

    /** <init>(Lp2/e;Lh/l;LE/c;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "store";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E.b) self).a = arg1;
        ((api.E.b) self).b = arg2;
        ((api.E.b) self).c = arg3;
        ((api.E.b) self).d = arg4;
        o6 = api.E.b$a.$allocate();
        ((api.E.b$a) o6).$init(self);
        arg2 = api.l1.d$b.class;
        o2 = api.kotlin.jvm.internal.G.b(arg2);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = arg1;
        ((api.p2.e) o1).c(o2, i3, i4, i5, o6);
        arg1 = ((api.p2.M) arg4).getBackground();
        arg2 = api.E.b$b.$allocate();
        ((api.E.b$b) arg2).$init(self);
        ((api.p2.O) arg1).a(arg2);
        return;
    }

    /** a()LF2/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.E.b.f;
        return o0;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.b) self).c;
        o0 = ((api.E.c) o0).b();
        return o0;
    }

    /** c(Ll1/d$b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.l1.d$b) arg1).a();
                    o1 = "android.intent.action.PACKAGE_FULLY_REMOVED";
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.l1.d$b) arg1).a();
                    o1 = "android.intent.action.PACKAGE_REMOVED";
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.l1.d$b) arg1).b();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    return;
                case 5:
                    try {
                        arg1 = ((api.l1.d$b) arg1).c();
                        ((api.E.b) self).d(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    o0 = api.E.b.f;
                    o1 = "Failed to prune filter apps";
                    ((api.F2.n) o0).error(o1, arg1);
                case 8:
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E.b) self).c;
        o1 = api.E.b$d.$allocate();
        ((api.E.b$d) o1).$init(arg1);
        ((api.E.c) o0).a(o1);
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.b) self).b;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = api.h.l$a.a(o0, i3, i1, o2);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.h.d$d.class);
                    o2 = ((api.h.d$d) o2).b();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 5:
                    o0 = api.n6.q.d1(o1);
                    o1 = "com.adguard.system";
                    o0 = api.n6.V.m(o0, o1);
                    o1 = "com.adguard.dns";
                    o0 = api.n6.V.m(o0, o1);
                    o1 = ((api.E.b) self).c;
                    o2 = api.E.b$e.$allocate();
                    ((api.E.b$e) o2).$init(o0);
                    ((api.E.c) o1).a(o2);
                    return;
            }
        }
    }
}
