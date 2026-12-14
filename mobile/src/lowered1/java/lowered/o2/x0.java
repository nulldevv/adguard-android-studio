package lowered.o2;

/** o2.x0 */
public final class x0 {
    /** Ly/c; */
    public Object e;
    /** LJ/i; */
    public Object i;
    /** LQ0/a; */
    public Object j;
    /** Lo/a; */
    public Object k;
    /** LZ0/a; */
    public Object l;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object m;
    /** LD1/h; */
    public Object n;
    /** Lp0/a; */
    public Object o;
    /** Lm3/N; */
    public Object p;

    /** <init>(Ly/c;LJ/i;LQ0/a;Lo/a;LZ0/a;Lcom/adguard/android/management/filtering/a;LD1/h;Lp0/a;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "samsungPayManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.x0) self).e = arg1;
        ((api.o2.x0) self).i = arg2;
        ((api.o2.x0) self).j = arg3;
        ((api.o2.x0) self).k = arg4;
        ((api.o2.x0) self).l = arg5;
        ((api.o2.x0) self).m = arg6;
        ((api.o2.x0) self).n = arg7;
        ((api.o2.x0) self).o = arg8;
        ((api.o2.x0) self).p = arg9;
        return;
    }

    /** a(Lo2/x0;)Lo/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.o2.x0) arg1).k;
        return arg1;
    }

    /** b(Lo2/x0;)Ly/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.o2.x0) arg1).e;
        return arg1;
    }

    /** c(Lo2/x0;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.x0) arg1).m;
        return arg1;
    }

    /** d(Lo2/x0;)LJ/i; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.x0) arg1).i;
        return arg1;
    }

    /** e(Lo2/x0;)LD1/h; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.x0) arg1).n;
        return arg1;
    }

    /** f(Lo2/x0;)Lp0/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.o2.x0) arg1).o;
        return arg1;
    }

    /** g(Lo2/x0;)LQ0/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.o2.x0) arg1).j;
        return arg1;
    }

    /** h(Lo2/x0;)LZ0/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.o2.x0) arg1).l;
        return arg1;
    }

    /** i(Lo2/x0;)Lm3/N; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.o2.x0) arg1).p;
        return arg1;
    }

    /** j(Lo2/w0;Lo2/z0;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "request";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = (arg1 instanceof api.o2.w0$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.w0$a.class);
                    iA1 = ((api.o2.w0$a) arg1).b();
                    ((api.o2.x0) self).l(iA1, arg2);
                    block = 14; continue;
                case 2:
                    i0 = (arg1 instanceof api.o2.w0$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.o2.x0) self).n();
                    block = 14; continue;
                case 4:
                    i0 = (arg1 instanceof api.o2.w0$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.o2.x0) self).k(arg2);
                    block = 14; continue;
                case 6:
                    i0 = (arg1 instanceof api.o2.w0$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.o2.x0) self).m(arg2);
                    block = 14; continue;
                case 8:
                    i0 = (arg1 instanceof api.o2.w0$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.o2.x0) self).o(arg2);
                    block = 14; continue;
                case 10:
                    i0 = (arg1 instanceof api.o2.w0$f ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    ((api.o2.x0) self).p(arg2);
                    block = 14; continue;
                case 12:
                    i0 = (arg1 instanceof api.o2.w0$g ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.w0$g.class);
                    ((api.o2.x0) self).q(arg1, arg2);
                case 14:
                    return;
            }
        }
    }

    /** k(Lo2/z0;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.z0) arg1).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.o2.z0) arg1).i();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = api.o2.x0$a.$allocate();
                    ((api.o2.x0$a) o1).$init(o0, arg1);
                    api.b2.o0.a(self, o0, arg1, o1);
                    return;
            }
        }
    }

    /** l(ILo2/z0;)V */
    public static void l(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o2.o.a;
        o0 = ((api.o2.o) o0).b();
        o1 = api.o2.x0$b.$allocate();
        ((api.o2.x0$b) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** m(Lo2/z0;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        arg1 = ((api.o2.z0) arg1).c();
        api.b2.q.a(arg1);
        return;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o2.o.a;
        o0 = ((api.o2.o) o0).b();
        o1 = api.o2.x0$c.$allocate();
        ((api.o2.x0$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o(Lo2/z0;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o2.o.a;
        o0 = ((api.o2.o) o0).b();
        o1 = api.o2.x0$d.$allocate();
        ((api.o2.x0$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** p(Lo2/z0;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.o2.z0) arg1).k();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    arg1 = ((api.o2.z0) arg1).b();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    api.x3.c.i(o3, arg1);
                case 4:
                    o0 = api.g5.k.a;
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.PromoActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.g5.k.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    return;
            }
        }
    }

    /** q(Lo2/w0$g;Lo2/z0;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o2.o.a;
        o0 = ((api.o2.o) o0).b();
        o1 = api.o2.x0$e.$allocate();
        ((api.o2.x0$e) o1).$init(self, arg2, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
