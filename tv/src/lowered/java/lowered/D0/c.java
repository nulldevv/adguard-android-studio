package lowered.D0;

/** D0.c */
public final class c {
    /** LD0/c$b; */
    public static Object g;
    /** [LD0/b; */
    public static Object[] h;
    /** [LD0/b; */
    public static Object[] i;
    /** LU0/a; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.D0.c$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.D0.c$b) o0).$init(o1);
        api.D0.c.g = o0;
        o0 = api.D0.b.Filters;
        o1 = api.D0.b.DnsFilters;
        o2 = api.D0.b.Extension;
        o3 = api.D0.b.Safebrowsing;
        o0 = new api.D0.b[] {(api.D0.b) o0, (api.D0.b) o1, (api.D0.b) o2, (api.D0.b) o3};
        api.D0.c.h = o0;
        o0 = api.D0.b.ApplicationUpdate;
        o1 = api.D0.b.CrLiteDbUpdate;
        o0 = new api.D0.b[] {(api.D0.b) o0, (api.D0.b) o1};
        api.D0.c.i = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ls1/a;Lp2/e;LU0/a;LD0/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "jobFactory";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        arg2 = ((api.s1.a) arg2).b();
        ((api.O2.c) self).$init(arg1, arg2, arg5);
        ((api.D0.c) self).f = arg4;
        o5 = api.D0.c$a.$allocate();
        ((api.D0.c$a) o5).$init(self);
        arg1 = api.h3.b.class;
        o1 = api.kotlin.jvm.internal.G.b(arg1);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg3;
        ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        return;
    }

    /** h()[LD0/b; */
    public static Object h() throws Throwable {
        Object o0 = null;
        o0 = api.D0.c.h;
        return o0;
    }

    /** i()[LD0/b; */
    public static Object i() throws Throwable {
        Object o0 = null;
        o0 = api.D0.c.i;
        return o0;
    }

    /** j(LD0/c;Lh3/b;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.D0.c) arg1).k(arg2);
        return;
    }

    /** k(Lh3/b;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.h3.b) arg1).a();
                    o0 = api.o1.p.AutoUpdatePeriod;
                    if (arg1 != o0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.D0.c) self).f;
                    iA1 = ((api.U0.a) arg1).B();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.D0.c.i;
                    o0 = api.D0.c.h;
                    arg1 = api.n6.i.t(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.D0.b[].class);
                    block = 4; continue;
                case 3:
                    arg1 = api.D0.c.i;
                case 4:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = api.java.util.Arrays.copyOf$2(arg1, i0);
                    o0 = bridge.Runtime.cast(o0, api.O2.a[].class);
                    ((api.O2.c) self).c(o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf$2(arg1, i0);
                    arg1 = bridge.Runtime.cast(arg1, api.O2.a[].class);
                    ((api.O2.c) self).g(arg1);
                    block = 15; continue;
                case 5:
                    o0 = api.o1.p.AutoUpdateEnabled;
                    if (arg1 != o0) { block = 9; continue; }
                case 6:
                    arg1 = ((api.D0.c) self).f;
                    iA1 = ((api.U0.a) arg1).B();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.D0.c.h;
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf$2(arg1, i0);
                    arg1 = bridge.Runtime.cast(arg1, api.O2.a[].class);
                    ((api.O2.c) self).g(arg1);
                    block = 15; continue;
                case 8:
                    arg1 = api.D0.c.h;
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf$2(arg1, i0);
                    arg1 = bridge.Runtime.cast(arg1, api.O2.a[].class);
                    ((api.O2.c) self).c(arg1);
                    block = 15; continue;
                case 9:
                    o0 = api.o1.p.BrowsingSecurityRecommendedUpdateTime;
                    if (arg1 != o0) { block = 13; continue; }
                case 10:
                    arg1 = ((api.D0.c) self).f;
                    iA1 = ((api.U0.a) arg1).B();
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    arg1 = api.O2.c.d;
                    arg1 = ((api.O2.c$a) arg1).a();
                    o0 = "Next recommended update time for Browsing Security has been changed";
                    ((api.F2.n) arg1).debug(o0);
                    arg1 = api.D0.b.Safebrowsing;
                    o0 = new api.D0.b[] {(api.D0.b) arg1};
                    o0 = bridge.Runtime.cast(o0, api.O2.a[].class);
                    ((api.O2.c) self).c(o0);
                    arg1 = new api.D0.b[] {(api.D0.b) arg1};
                    arg1 = bridge.Runtime.cast(arg1, api.O2.a[].class);
                    ((api.O2.c) self).g(arg1);
                    block = 15; continue;
                case 13:
                    o0 = api.o1.p.CRLiteRecommendedUpdateTime;
                    if (arg1 != o0) { block = 15; continue; }
                case 14:
                    arg1 = api.O2.c.d;
                    arg1 = ((api.O2.c$a) arg1).a();
                    o0 = "Next recommended update time for CRLite has been changed";
                    ((api.F2.n) arg1).debug(o0);
                    arg1 = api.D0.b.CrLiteDbUpdate;
                    o0 = new api.D0.b[] {(api.D0.b) arg1};
                    o0 = bridge.Runtime.cast(o0, api.O2.a[].class);
                    ((api.O2.c) self).c(o0);
                    arg1 = new api.D0.b[] {(api.D0.b) arg1};
                    arg1 = bridge.Runtime.cast(arg1, api.O2.a[].class);
                    ((api.O2.c) self).g(arg1);
                case 15:
                    return;
            }
        }
    }
}
