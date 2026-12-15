package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** AppsOperatingThroughOutboundProxyFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) */
public final class AppsOperatingThroughOutboundProxyFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$c; */
    public static Object v;
    /** LC3/n; */
    public static Object w;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object iconCache;
    /** Le7/g; */
    public Object threading;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object searchView;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object progress;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$c) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.v = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.w = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$r.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$r) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$s) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$t) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.AppsOperatingThroughOutboundProxyViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$u) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$v) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$p) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).iconCache = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$q) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).threading = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.Y(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;LI2/l$c;LX4/a;)Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b; */
    public static Object C(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).S(arg2, arg3);
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;)Lx5/n; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).getIconCache();
        return arg1;
    }

    /** E()LC3/n; */
    public static Object E() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.w;
        return o0;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).progress;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;)LN4/Q; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).recyclerView;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).searchView;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;)Lm3/N; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).getThreading();
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;)LA2/b; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;)LI2/l; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).getVm();
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;)V */
    public static void M(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).W();
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;LN4/Q;)V */
    public static void N(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;LC5/b;)LN4/Q; */
    public static Object O(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).Z(arg2);
        return arg1;
    }

    /** P(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;LC5/b;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).a0(arg2);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;Landroid/view/View;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).b0(arg2);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) arg1).c0(arg2);
        return;
    }

    /** T()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** U()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** W()V */
    public static void W(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).recyclerView;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(o1);
                    o1 = o2;
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).getLayoutManager();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).onSaveInstanceState();
                case 7:
                    o1 = "recent_list_state";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).set(o1, o2);
                case 8:
                    return;
            }
        }
    }

    /** X(Landroid/view/View;)V */
    public static void X(Object self, Object option) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.c;
        o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$h) o1).$init(self, option);
        o0 = api.L4.PopupPackager$f.a(option, i0, o1);
        o1 = api.a2.a.$allocate();
        ((api.a2.a) o1).$init(o0);
        ((api.android.view.View) option).setOnClickListener(o1);
        return;
    }

    /** Y(LL4/b;Landroid/view/View;)V */
    public static void Y(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** Z(LC5/b;)LN4/Q; */
    public static Object Z(Object self, Object holder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).recyclerView;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i) o2).$init(self, holder);
                    iA1 = 2;
                    holder = api.N4.LinearRecyclerPackager$K.d(o0, o1, o2, iA1, o1);
                    return holder;
            }
        }
    }

    /** a0(LC5/b;)V */
    public static void a0(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o19 = null;
        int i3 = 0, i4 = 0, i6 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$j) o2).$init(o0);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    ((api.t7.Functions$a) o2).invoke();
                    return;
                case 4:
                    i3 = api.e.l.Nq;
                    i4 = 0;
                    o4 = null;
                    o5 = new api.java.lang.Object[i4];
                    i6 = 0;
                    o6 = null;
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    o8 = o6;
                    block = 7; continue;
                case 6:
                    o4 = api.java.util.Arrays.copyOf(o5, i4);
                    o3 = ((api.android.content.Context) o1).getString(i3, o4);
                    i4 = 63;
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(o3, i4);
                    o8 = o3;
                case 7:
                    if (o8 != null) { block = 9; continue; }
                case 8:
                    ((api.t7.Functions$a) o2).invoke();
                    return;
                case 9:
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    i4 = api.e.l.Mq;
                    o9 = ((api.android.content.Context) o1).getText(i4);
                    o10 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$k) o10).$init(o0);
                    o11 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$l) o11).$init(o0);
                    o12 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$m.$allocate();
                    o1 = configurationHolder;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$m) o12).$init(o1);
                    i18 = 992;
                    i19 = 0;
                    o19 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    o7 = o3;
                    ((api.A2.TransitiveWarningBundle) o7).$init(o8, o9, o10, o11, o12, o13, o14, i15, i16, i17, i18, o19);
                    o1 = api.f7.q.e(o3);
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) o0).recyclerView;
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    o4 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(o4);
                    block = 12; continue;
                case 11:
                    o6 = o4;
                case 12:
                    ((api.A2.TransitiveWarningHandler) o3).$init(o6, o1);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) o0).transitiveWarningHandler = o3;
                    ((api.t7.Functions$a) o2).invoke();
                    return;
            }
        }
    }

    /** S(LI2/l$c;LX4/a;)Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b; */
    public static Object S(Object self, Object groupToShow, Object colorStrategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$c) groupToShow).a();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o5 = api.g.AppExtensions.a(o0, o1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = api.e.j.c;
                    o2 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$c) groupToShow).a();
                    i2 = ((api.java.util.List) o2).size();
                    o3 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$c) groupToShow).a();
                    i3 = ((api.java.util.List) o3).size();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    i4 = 0;
                    o4 = null;
                    o0 = api.y3.StringExtensions.c(o0, i1, i2, i4, o3);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o6 = o0;
                    block = 5; continue;
                case 4:
                    o0 = "";
                    block = 3; continue;
                case 5:
                    o0 = api.C5.OptionalHolder.$allocate();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    ((api.C5.OptionalHolder) o0).$init(o2, i1, o2);
                    o1 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$c) groupToShow).a();
                    o14 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o14).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d.$allocate();
                    o9 = ((api.h.AppsProvider$d) o2).a();
                    o10 = ((api.h.AppsProvider$d) o2).b();
                    i11 = ((api.h.AppsProvider$d) o2).c();
                    o7 = o3;
                    o8 = self;
                    o12 = o0;
                    o13 = colorStrategy;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d) o7).$init(o8, o9, o10, i11, o12, o13);
                    ((api.java.util.Collection) o14).add(o3);
                    block = 6; continue;
                case 8:
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b.$allocate();
                    i4 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$c) groupToShow).d();
                    i7 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$c) groupToShow).c();
                    o8 = api.C5.Holder.$allocate();
                    i2 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel$c) groupToShow).b();
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    ((api.C5.Holder) o8).$init(o2);
                    o10 = api.C5.Holder.$allocate();
                    o2 = api.java.lang.Boolean.FALSE;
                    ((api.C5.Holder) o10).$init(o2);
                    o2 = o1;
                    o3 = self;
                    o9 = o14;
                    o11 = colorStrategy;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b) o2).$init(o3, i4, o5, o6, i7, o8, o9, o10, o11);
                    ((api.C5.OptionalHolder) o0).e(o1);
                    return o1;
            }
        }
    }

    /** V()LI2/l; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AppsOperatingThroughOutboundProxyViewModel.class);
        return o0;
    }

    /** b0(Landroid/view/View;)V */
    public static void b0(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$n) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Disable \'Process through outbound proxy\' for all apps";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** c0(Landroid/view/View;)V */
    public static void c0(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$o) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Enable \'Process through outbound proxy\' for all apps";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.t1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).recyclerAssistant = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o1).b();
                case 2:
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i2 = api.e.f.m2;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o1).o();
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o2 = "is_collapsing_view_collapsed";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).set(o2, o1);
                case 8:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o6 = view;
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) o9).softInputModeAssistant;
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) o6).findViewById(i1);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) o0).A(o1);
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    i10 = 0;
                    o10 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "recent_list_state";
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.os.Parcelable.class);
                    o7 = o0;
                    block = 5; continue;
                case 4:
                    o7 = o10;
                case 5:
                    i0 = api.e.f.z8;
                    o0 = ((api.android.view.View) o6).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) o9).searchView = o0;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) o6).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) o9).recyclerView = o0;
                    i0 = api.e.f.x7;
                    o0 = ((api.android.view.View) o6).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) o9).progress = o0;
                    i0 = api.e.f.V5;
                    o0 = ((api.android.view.View) o6).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    i0 = api.e.f.k2;
                    o0 = ((api.android.view.View) o6).findViewById(i0);
                    o14 = o0;
                    o14 = bridge.Runtime.cast(o14, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i0 = api.e.f.m2;
                    o0 = ((api.android.view.View) o6).findViewById(i0);
                    o12 = o0;
                    o12 = bridge.Runtime.cast(o12, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i0 = api.e.f.w8;
                    o0 = ((api.android.view.View) o6).findViewById(i0);
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup.class);
                    i0 = api.e.f.i7;
                    o4 = ((api.android.view.View) o6).findViewById(i0);
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) o4).setEnabled(i0);
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) o9).X(o4);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).getVm();
                    o11 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) o0).getConfigurationLiveData();
                    o13 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o0);
                    o15 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f.$allocate();
                    o0 = o15;
                    o2 = self;
                    o5 = o12;
                    o6 = view;
                    o8 = o14;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$g) o0).$init(o15);
                    ((api.g5.RealTimeLiveData) o11).observe(o13, o0);
                    o11 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) o9).searchView;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = "searchView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o13 = o10;
                    block = 8; continue;
                case 7:
                    o13 = o0;
                case 8:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.z9;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.V5;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.w8;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i4 = api.e.f.m9;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o3, (api.java.lang.Integer) o4};
                    o1 = api.f7.q.p(o1);
                    o1 = api.e7.Tuples$t.a(o0, o1);
                    o15 = api.f7.L.e(o1);
                    i1 = api.e.f.k2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.l2;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2};
                    o1 = api.f7.q.p(o1);
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    o16 = api.f7.L.e(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o11).a(o12, o13, o14, o15, o16);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).getVm();
                    ((api.I2.AppsOperatingThroughOutboundProxyViewModel) o0).k();
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "recent_list_state";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                    o1 = "is_collapsing_view_collapsed";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment) self).searchView;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = "searchView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 6:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).t();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 1;
                    block = 9; continue;
                case 8:
                    i0 = ((api.Z4.NavigationFragment) self).$parent$v();
                case 9:
                    return i0;
            }
        }
    }
}
