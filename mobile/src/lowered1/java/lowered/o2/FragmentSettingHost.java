package lowered.o2;

/** FragmentSettingHost.kt (o2.u) */
public final class FragmentSettingHost {
    /** LZ4/k; */
    public Object fragment;
    /** Lp2/c; */
    public Object settingFlows;
    /** LJ3/k; */
    public Object promoRefPage;
    /** Lkotlin/jvm/functions/Function2; */
    public Object navigate;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object store;
    /** Ljava/util/Map; */
    public Object entityReuse;

    /** <init>(LZ4/k;Lp2/c;LJ3/k;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object fragment, Object settingFlows, Object promoRefPage, Object navigate) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, o0);
        o0 = "navigate";
        api.kotlin.jvm.internal.Intrinsics.g(navigate, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.FragmentSettingHost) self).fragment = fragment;
        ((api.o2.FragmentSettingHost) self).settingFlows = settingFlows;
        ((api.o2.FragmentSettingHost) self).promoRefPage = promoRefPage;
        ((api.o2.FragmentSettingHost) self).navigate = navigate;
        fragment = api.v3.d.a;
        fragment = api.o2.u$c.$allocate();
        iA2 = 0;
        settingFlows = null;
        ((api.o2.u$c) fragment).$init(settingFlows);
        fragment = api.e7.h.b(fragment);
        ((api.o2.FragmentSettingHost) self).bus = fragment;
        fragment = api.o2.u$d.$allocate();
        ((api.o2.u$d) fragment).$init(settingFlows);
        fragment = api.e7.h.b(fragment);
        ((api.o2.FragmentSettingHost) self).store = fragment;
        fragment = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) fragment).$init();
        ((api.o2.FragmentSettingHost) self).entityReuse = fragment;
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
                    ((api.o2.FragmentSettingHost) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a()Lp2/c; */
    public static Object getSettingFlows(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.FragmentSettingHost) self).settingFlows;
        return o0;
    }

    /** b()LJ3/k; */
    public static Object getPromoRefPage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.FragmentSettingHost) self).promoRefPage;
        return o0;
    }

    /** c()Landroidx/fragment/app/Fragment; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.FragmentSettingHost) self).getFragment();
        return o0;
    }

    /** d(Lo2/w0;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        api.o2.SettingHost$b.c(self, arg1);
        return;
    }

    /** e(Lo2/r0;)V */
    public static void e(Object self, Object snack) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "snack";
                    api.kotlin.jvm.internal.Intrinsics.g(snack, o0);
                    o0 = ((api.o2.FragmentSettingHost) self).getFragment();
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = (snack instanceof api.o2.RowSnack$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    snack = bridge.Runtime.cast(snack, api.o2.RowSnack$b.class);
                    iA1 = ((api.o2.RowSnack$b) snack).a();
                    snack = ((api.a5.AbstractSnackBuilder) o1).r(iA1);
                    snack = bridge.Runtime.cast(snack, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) snack).y();
                    block = 9; continue;
                case 4:
                    i1 = (snack instanceof api.o2.RowSnack$a ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    o2 = ((api.android.view.View) o0).getContext();
                    o3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = snack;
                    o3 = bridge.Runtime.cast(o3, api.o2.RowSnack$a.class);
                    i4 = ((api.o2.RowSnack$a) o3).getMessageRes();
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
                    o4 = api.o2.FragmentSettingHost$a.$allocate();
                    ((api.o2.FragmentSettingHost$a) o4).$init(snack, self);
                    o1 = ((api.a5.AbstractSnackBuilder) o1).u(o2, o4);
                    o1 = bridge.Runtime.cast(o1, api.a5.Snack$h.class);
                    o0 = ((api.android.view.View) o0).getContext();
                    i2 = ((api.o2.RowSnack$a) o3).getActionRes();
                    o0 = ((api.android.content.Context) o0).getText(i2);
                    o2 = api.o2.FragmentSettingHost$b.$allocate();
                    ((api.o2.FragmentSettingHost$b) o2).$init(snack, self);
                    snack = ((api.a5.DefaultSnackBuilder) o1).E(o0, o2);
                    snack = bridge.Runtime.cast(snack, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) snack).y();
                case 9:
                    return;
            }
        }
    }

    /** f(Lo2/B0;)V */
    public static void f(Object self, Object route) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "route";
        api.kotlin.jvm.internal.Intrinsics.g(route, o0);
        o0 = ((api.o2.FragmentSettingHost) self).navigate;
        i1 = ((api.o2.SettingRoute) route).b();
        o1 = api.java.lang.Integer.valueOf(i1);
        route = ((api.o2.FragmentSettingHost) self).m(route);
        ((api.kotlin.jvm.functions.Function2) o0).invoke(o1, route);
        return;
    }

    /** g()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.FragmentSettingHost) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** h()Ljava/util/Map; */
    public static Object getEntityReuse(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.FragmentSettingHost) self).entityReuse;
        return o0;
    }

    /** i()Landroid/view/View; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingHost$b.b(self);
        return o0;
    }

    /** j()Lo2/l; */
    public static Object getStore(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.FragmentSettingHost) self).store;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.o2.CatalogStore.class);
        return o0;
    }

    /** k()Landroid/app/Activity; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingHost$b.a(self);
        return o0;
    }

    /** l()LZ4/k; */
    public static Object getFragment(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.FragmentSettingHost) self).fragment;
        return o0;
    }

    /** m(Lo2/B0;)Landroid/os/Bundle; */
    public static Object m(Object self, Object route) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.FragmentSettingHost) self).getFragment();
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
                    route = ((api.o2.SettingRoute) route).a();
                    if (route == null) { block = 7; continue; }
                case 6:
                    ((api.kotlin.jvm.functions.Function1) route).invoke(o0);
                case 7:
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    api.x3.BundleExtensions.i(o0, o2);
                case 9:
                    return o0;
            }
        }
    }
}
