package lowered.o2;

/** o2.u */
public final class u {
    /** LZ4/k; */
    public Object a;
    /** Lp2/c; */
    public Object b;
    /** LJ3/k; */
    public Object c;
    /** Lkotlin/jvm/functions/Function2; */
    public Object d;
    /** Le7/g; */
    public Object e;
    /** Le7/g; */
    public Object f;
    /** Ljava/util/Map; */
    public Object g;

    /** <init>(LZ4/k;Lp2/c;LJ3/k;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "fragment";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "navigate";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.u) self).a = arg1;
        ((api.o2.u) self).b = arg2;
        ((api.o2.u) self).c = arg3;
        ((api.o2.u) self).d = arg4;
        arg1 = api.v3.d.a;
        arg1 = api.o2.u$c.$allocate();
        iA2 = 0;
        arg2 = null;
        ((api.o2.u$c) arg1).$init(arg2);
        arg1 = api.e7.h.b(arg1);
        ((api.o2.u) self).e = arg1;
        arg1 = api.o2.u$d.$allocate();
        ((api.o2.u$d) arg1).$init(arg2);
        arg1 = api.e7.h.b(arg1);
        ((api.o2.u) self).f = arg1;
        arg1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) arg1).$init();
        ((api.o2.u) self).g = arg1;
        return;
    }

    /** <init>(LZ4/k;Lp2/c;LJ3/k;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    ((api.o2.u) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a()Lp2/c; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.u) self).b;
        return o0;
    }

    /** b()LJ3/k; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.u) self).c;
        return o0;
    }

    /** c()Landroidx/fragment/app/Fragment; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.u) self).l();
        return o0;
    }

    /** d(Lo2/w0;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        api.o2.z0$b.c(self, arg1);
        return;
    }

    /** e(Lo2/r0;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "snack";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.o2.u) self).l();
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = (arg1 instanceof api.o2.r0$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.a5.h.$allocate();
                    ((api.a5.h) o1).$init(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.o2.r0$b.class);
                    iA1 = ((api.o2.r0$b) arg1).a();
                    arg1 = ((api.a5.b) o1).r(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    ((api.a5.b) arg1).y();
                    block = 9; continue;
                case 4:
                    i1 = (arg1 instanceof api.o2.r0$a ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    o1 = api.a5.h.$allocate();
                    ((api.a5.h) o1).$init(o0);
                    o2 = ((api.android.view.View) o0).getContext();
                    o3 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.o2.r0$a.class);
                    i4 = ((api.o2.r0$a) o3).d();
                    i5 = 0;
                    o5 = null;
                    o6 = new api.java.lang.Object[i5];
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    i2 = 0;
                    o2 = null;
                    block = 8; continue;
                case 7:
                    o5 = api.java.util.Arrays.copyOf(o6, i5);
                    o2 = ((api.android.content.Context) o2).getString(i4, o5);
                    i4 = 63;
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(o2, i4);
                case 8:
                    o4 = api.o2.u$a.$allocate();
                    ((api.o2.u$a) o4).$init(arg1, self);
                    o1 = ((api.a5.b) o1).u(o2, o4);
                    o1 = bridge.Runtime.cast(o1, api.a5.h.class);
                    o0 = ((api.android.view.View) o0).getContext();
                    i2 = ((api.o2.r0$a) o3).b();
                    o0 = ((api.android.content.Context) o0).getText(i2);
                    o2 = api.o2.u$b.$allocate();
                    ((api.o2.u$b) o2).$init(arg1, self);
                    arg1 = ((api.a5.e) o1).E(o0, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    ((api.a5.b) arg1).y();
                case 9:
                    return;
            }
        }
    }

    /** f(Lo2/B0;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "route";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.o2.u) self).d;
        i1 = ((api.o2.B0) arg1).b();
        o1 = api.java.lang.Integer.valueOf(i1);
        arg1 = ((api.o2.u) self).m(arg1);
        ((api.kotlin.jvm.functions.Function2) o0).invoke(o1, arg1);
        return;
    }

    /** g()Lm3/e; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.u) self).e;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.e.class);
        return o0;
    }

    /** h()Ljava/util/Map; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.u) self).g;
        return o0;
    }

    /** i()Landroid/view/View; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.z0$b.b(self);
        return o0;
    }

    /** j()Lo2/l; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.u) self).f;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.o2.l.class);
        return o0;
    }

    /** k()Landroid/app/Activity; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.z0$b.a(self);
        return o0;
    }

    /** l()LZ4/k; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.u) self).a;
        return o0;
    }

    /** m(Lo2/B0;)Landroid/os/Bundle; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.u) self).l();
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant) o0).c();
                case 5:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    arg1 = ((api.o2.B0) arg1).a();
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                case 7:
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    api.x3.c.i(o0, o2);
                case 9:
                    return o0;
            }
        }
    }
}
