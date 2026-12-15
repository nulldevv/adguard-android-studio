package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) */
public final class QuickActionsFragment {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$b; */
    public static Object r;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object iconCache;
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
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.r = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$u.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$u) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$v) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$w) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.QuickActionsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$x) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$y) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$t) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).iconCache = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(Landroid/view/View;)V */
    public static void B(Object arg1) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.Z(arg1);
        return;
    }

    /** C(LL4/b;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.c0(arg1, arg2);
        return;
    }

    /** D(Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/view/View;)V */
    public static void D(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.Y(arg1, arg2, arg3);
        return;
    }

    /** E(Landroid/view/View;)V */
    public static void E(Object arg1) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.a0(arg1);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)Lx5/n; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).getIconCache();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)LN4/Q; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;J)Ljava/lang/String; */
    public static Object H(Object arg1, long arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).V(arg2);
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)LA2/b; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)LI2/W; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).getVm();
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;ILandroid/os/Bundle;)V */
    public static void K(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;[IILandroid/os/Bundle;)V */
    public static void L(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LN4/Q;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/widget/TextView;I)V */
    public static void N(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).X(arg2, arg3);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q; */
    public static Object O(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).d0(arg2, arg3, arg4);
        return arg1;
    }

    /** P(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LC5/b;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).e0(arg2);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void Q(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).f0(arg2, arg3);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).g0(arg2);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LI2/W$f;)Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a; */
    public static Object S(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg1).h0(arg2);
        return arg1;
    }

    /** U()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** Y(Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/view/View;)V */
    public static void Y(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        arg3 = "$counter";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        iA2 = 8;
        ((api.android.view.View) arg1).setVisibility(iA2);
        arg3 = api.i2.F.$allocate();
        ((api.i2.F) arg3).$init();
        ((api.android.view.View) arg1).setOnClickListener(arg3);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) arg2).getVm();
        ((api.I2.QuickActionsViewModel) arg1).B();
        return;
    }

    /** Z(Landroid/view/View;)V */
    public static void Z(Object arg1) throws Throwable {
        return;
    }

    /** a0(Landroid/view/View;)V */
    public static void a0(Object arg1) throws Throwable {
        return;
    }

    /** b0(Landroid/view/View;)V */
    public static void b0(Object self, Object option) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.g;
        o1 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i) o1).$init(self, option);
        o0 = api.L4.PopupPackager$f.a(option, i0, o1);
        o1 = api.i2.E.$allocate();
        ((api.i2.E) o1).$init(o0);
        ((api.android.view.View) option).setOnClickListener(o1);
        return;
    }

    /** c0(LL4/b;Landroid/view/View;)V */
    public static void c0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** d0(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q; */
    public static Object d0(Object self, Object recyclerView, Object searchView, Object configurationHolder) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j) o0).$init(searchView, configurationHolder, self);
        iA2 = 2;
        iA3 = 0;
        configurationHolder = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, configurationHolder, o0, iA2, configurationHolder);
        return recyclerView;
    }

    /** e0(LC5/b;)V */
    public static void e0(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o27 = null, o28 = null, o30 = null;
        int i3 = 0, i4 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i16 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) o0).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$k.$allocate();
                    o3 = configurationHolder;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$k) o2).$init(o3);
                    o15 = api.A2.TransitiveWarningBundle.$allocate();
                    i3 = api.e.l.Fa;
                    o4 = ((api.android.content.Context) o1).getText(i3);
                    i3 = api.e.l.Ea;
                    o5 = ((api.android.content.Context) o1).getText(i3);
                    o6 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$l) o6).$init(o0, o2);
                    o7 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$m) o7).$init(o0);
                    o8 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$n) o8).$init(o2);
                    i14 = 992;
                    i16 = 0;
                    o16 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o15;
                    o17 = o15;
                    o15 = o16;
                    ((api.A2.TransitiveWarningBundle) o3).$init$2(o4, o5, o6, o7, o8, o9, o10, i11, i12, i13, i14, o15);
                    i3 = api.e.l.Ga;
                    i4 = 0;
                    o4 = null;
                    o5 = new api.java.lang.Object[i4];
                    i6 = 0;
                    o6 = null;
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    o19 = o6;
                    block = 7; continue;
                case 6:
                    o4 = api.java.util.Arrays.copyOf(o5, i4);
                    o3 = ((api.android.content.Context) o1).getString(i3, o4);
                    i4 = 63;
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(o3, i4);
                    o19 = o3;
                case 7:
                    i3 = api.e.l.Ea;
                    o20 = ((api.android.content.Context) o1).getText(i3);
                    i26 = api.e.e.e3;
                    o1 = api.A2.TransitiveWarningBundle.$allocate();
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$o) o3).$init(o0);
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$p) o4).$init(o0);
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$q) o5).$init(o2);
                    i29 = 864;
                    i30 = 0;
                    o30 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    o18 = o1;
                    o21 = o3;
                    o22 = o4;
                    o23 = o5;
                    ((api.A2.TransitiveWarningBundle) o18).$init(o19, o20, o21, o22, o23, o24, o25, i26, i27, i28, i29, o30);
                    o2 = o17;
                    o1 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o2, (api.A2.TransitiveWarningBundle) o1};
                    o1 = api.f7.q.p(o1);
                    o2 = ((api.androidx.fragment.app.Fragment) self).getParentFragment();
                    if (o2 == null) { block = 10; continue; }
                case 8:
                    o2 = ((api.androidx.fragment.app.Fragment) o2).getView();
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o6 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o6).$init(o2, o1);
                case 10:
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) o0).transitiveWarningHandler = o6;
                    return;
            }
        }
    }

    /** f0(Ljava/lang/String;Landroid/view/View;)V */
    public static void f0(Object self, Object privacyUrl, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$r) o4).$init(self, sourceView);
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$s) o5).$init(self);
                    i7 = 32;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = sourceView;
                    o3 = privacyUrl;
                    api.B2.RelatedToUsageAccessExtensions.d(o0, o1, o2, o3, o4, o5, o6, i7, o8);
                    return;
            }
        }
    }

    /** g0(Landroid/view/View;)V */
    public static void g0(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i7 = 60;
                    i8 = 0;
                    o8 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = sourceView;
                    api.B2.RelatedToUsageAccessExtensions.b(o0, o1, o2, i3, i4, i5, o6, i7, o8);
                    return;
            }
        }
    }

    /** T()Lz/e; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.QuickActionsFirewallScreen;
        return o0;
    }

    /** V(J)Ljava/lang/String; */
    public static Object V(Object self, long time) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        long l0 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    l0 = l0 - time;
                    iA1 = 1000;
                    time = (long) iA1;
                    l0 = l0 / time;
                    iA1 = 60;
                    time = (long) iA1;
                    i2 = Long.compare(l0, time);
                    i3 = 0;
                    o3 = null;
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    i5 = api.e.l.Ca;
                    o6 = new api.java.lang.Object[i3];
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = self;
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o4, i5, o6, o7, i8, o9);
                    block = 9; continue;
                case 2:
                    i2 = 3600;
                    l4 = (long) i2;
                    i2 = Long.compare(l0, l4);
                    if (i2 >= 0) { block = 4; continue; }
                case 3:
                    i7 = api.e.l.Da;
                    l0 = l0 / time;
                    oA1 = api.java.lang.Long.valueOf(l0);
                    o8 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    i10 = 4;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o6 = self;
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o6, i7, o8, o9, i10, o11);
                    block = 9; continue;
                case 4:
                    iA1 = 0x15180;
                    time = (long) iA1;
                    iA1 = Long.compare(l0, time);
                    if (iA1 >= 0) { block = 6; continue; }
                case 5:
                    i7 = api.e.l.Ba;
                    l0 = l0 / l4;
                    oA1 = api.java.lang.Long.valueOf(l0);
                    o8 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    i10 = 4;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o6 = self;
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o6, i7, o8, o9, i10, o11);
                    block = 9; continue;
                case 6:
                    iA1 = 0x2a300;
                    time = (long) iA1;
                    iA1 = Long.compare(l0, time);
                    if (iA1 >= 0) { block = 8; continue; }
                case 7:
                    i5 = api.e.l.Ia;
                    o6 = new api.java.lang.Object[i3];
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = self;
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o4, i5, o6, o7, i8, o9);
                    block = 9; continue;
                case 8:
                    i1 = api.e.l.qa;
                    o2 = new api.java.lang.Object[i3];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                case 9:
                    return oA1;
            }
        }
    }

    /** W()LI2/W; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.QuickActionsViewModel.class);
        return o0;
    }

    /** X(Landroid/widget/TextView;I)V */
    public static void X(Object self, Object counter, int count) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (count <= 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) counter).setVisibility(i0);
                    o1 = ((api.android.view.View) counter).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = api.e.j.d;
                    o3 = api.java.lang.Integer.valueOf(count);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    oA2 = api.y3.StringExtensions.c(o1, i2, count, i0, o3);
                    ((api.android.widget.TextView) counter).setText(oA2);
                    oA2 = api.i2.C.$allocate();
                    ((api.i2.C) oA2).$init(counter, self);
                    ((api.android.view.View) counter).setOnClickListener(oA2);
                    block = 3; continue;
                case 2:
                    count = 8;
                    ((api.android.view.View) counter).setVisibility(count);
                    oA2 = api.i2.D.$allocate();
                    ((api.i2.D) oA2).$init();
                    ((api.android.view.View) counter).setOnClickListener(oA2);
                case 3:
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).T();
        return o0;
    }

    /** h0(LI2/W$f;)Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a; */
    public static Object h0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o7 = null, o8 = null, o14 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.QuickActionsViewModel$f) arg1).getFirewallState();
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$f.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    switch (i0) {
                        case 1: block = 11; continue;
                        case 2: block = 10; continue;
                        case 3: block = 9; continue;
                        case 4: block = 8; continue;
                        case 5: block = 7; continue;
                        case 6: block = 6; continue;
                        case 7: block = 5; continue;
                        case 8: block = 4; continue;
                        case 9: block = 3; continue;
                        case 10: block = 2; continue;
                    }
                case 1:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 2:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a.$allocate();
                    i2 = api.e.e.p3;
                    i3 = api.e.l.ua;
                    i4 = api.e.l.Aa;
                    i5 = api.e.l.ta;
                    i6 = api.e.e.D3;
                    o7 = ((api.I2.QuickActionsViewModel$f) arg1).getColorStrategy();
                    o1 = o0;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o1).$init(i2, i3, i4, i5, i6, o7);
                    block = 12; continue;
                case 3:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a.$allocate();
                    i9 = api.e.e.G0;
                    i10 = api.e.l.ua;
                    i11 = api.e.l.za;
                    i12 = api.e.l.ta;
                    i13 = api.e.e.D3;
                    o14 = ((api.I2.QuickActionsViewModel$f) arg1).getColorStrategy();
                    o8 = o0;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o8).$init(i9, i10, i11, i12, i13, o14);
                    block = 12; continue;
                case 4:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a.$allocate();
                    i2 = api.e.e.G0;
                    i3 = api.e.l.ua;
                    i4 = api.e.l.za;
                    i5 = api.e.l.ra;
                    i6 = api.e.e.D3;
                    o7 = ((api.I2.QuickActionsViewModel$f) arg1).getColorStrategy();
                    o1 = o0;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o1).$init(i2, i3, i4, i5, i6, o7);
                    block = 12; continue;
                case 5:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a.$allocate();
                    i9 = api.e.e.p3;
                    i10 = api.e.l.ua;
                    i11 = api.e.l.Aa;
                    i12 = api.e.l.ra;
                    i13 = api.e.e.D3;
                    o14 = ((api.I2.QuickActionsViewModel$f) arg1).getColorStrategy();
                    o8 = o0;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o8).$init(i9, i10, i11, i12, i13, o14);
                    block = 12; continue;
                case 6:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a.$allocate();
                    i2 = api.e.e.E0;
                    i3 = api.e.l.Ha;
                    i4 = api.e.l.xa;
                    i5 = api.e.l.va;
                    i6 = api.e.e.E3;
                    o7 = ((api.I2.QuickActionsViewModel$f) arg1).getColorStrategy();
                    o1 = o0;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o1).$init(i2, i3, i4, i5, i6, o7);
                    block = 12; continue;
                case 7:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a.$allocate();
                    i9 = api.e.e.n3;
                    i10 = api.e.l.Ha;
                    i11 = api.e.l.ya;
                    i12 = api.e.l.va;
                    i13 = api.e.e.E3;
                    o14 = ((api.I2.QuickActionsViewModel$f) arg1).getColorStrategy();
                    o8 = o0;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o8).$init(i9, i10, i11, i12, i13, o14);
                    block = 12; continue;
                case 8:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a.$allocate();
                    i2 = api.e.e.G0;
                    i3 = api.e.l.ua;
                    i4 = api.e.l.za;
                    i5 = api.e.l.sa;
                    i6 = api.e.e.D3;
                    o7 = ((api.I2.QuickActionsViewModel$f) arg1).getColorStrategy();
                    o1 = o0;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o1).$init(i2, i3, i4, i5, i6, o7);
                    block = 12; continue;
                case 9:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a.$allocate();
                    i9 = api.e.e.p3;
                    i10 = api.e.l.ua;
                    i11 = api.e.l.Aa;
                    i12 = api.e.l.sa;
                    i13 = api.e.e.D3;
                    o14 = ((api.I2.QuickActionsViewModel$f) arg1).getColorStrategy();
                    o8 = o0;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o8).$init(i9, i10, i11, i12, i13, o14);
                    block = 12; continue;
                case 10:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a.$allocate();
                    i2 = api.e.e.E0;
                    i3 = api.e.l.Ha;
                    i4 = api.e.l.xa;
                    i5 = api.e.l.wa;
                    i6 = api.e.e.E3;
                    o7 = ((api.I2.QuickActionsViewModel$f) arg1).getColorStrategy();
                    o1 = o0;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o1).$init(i2, i3, i4, i5, i6, o7);
                    block = 12; continue;
                case 11:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a.$allocate();
                    i9 = api.e.e.n3;
                    i10 = api.e.l.Ha;
                    i11 = api.e.l.ya;
                    i12 = api.e.l.wa;
                    i13 = api.e.e.E3;
                    o14 = ((api.I2.QuickActionsViewModel$f) arg1).getColorStrategy();
                    o8 = o0;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o8).$init(i9, i10, i11, i12, i13, o14);
                case 12:
                    return o0;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.S0;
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
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).recyclerAssistant = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o1).b();
                case 2:
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).getVm();
        ((api.I2.QuickActionsViewModel) o0).z();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).softInputModeAssistant;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) savedInstanceState).A(o0);
                    iA2 = api.e.f.U7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o5 = savedInstanceState;
                    o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.RecyclerView.class);
                    iA2 = api.e.f.z8;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o6 = savedInstanceState;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    iA2 = api.e.f.u7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o8 = savedInstanceState;
                    o8 = bridge.Runtime.cast(o8, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    iA2 = api.e.f.V6;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o11 = savedInstanceState;
                    o11 = bridge.Runtime.cast(o11, api.android.widget.TextView.class);
                    iA2 = api.e.f.w8;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o9 = savedInstanceState;
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                    iA2 = api.e.f.k2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o12 = savedInstanceState;
                    o12 = bridge.Runtime.cast(o12, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    iA2 = api.e.f.m2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o10 = savedInstanceState;
                    o10 = bridge.Runtime.cast(o10, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    iA2 = api.e.f.V5;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o3 = savedInstanceState;
                    o3 = bridge.Runtime.cast(o3, api.android.widget.ImageView.class);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 5; continue; }
                case 1:
                    o2 = "search query";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o2);
                    if (savedInstanceState == null) { block = 5; continue; }
                case 2:
                    o4 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    ((api.android.os.Bundle) o4).remove(o2);
                case 4:
                    o7 = savedInstanceState;
                    block = 6; continue;
                case 5:
                    o7 = o0;
                case 6:
                    iA2 = api.e.f.i7;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    api.kotlin.jvm.internal.Intrinsics.f(view, o1);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).b0(view);
                    view = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).getVm();
                    view = ((api.I2.QuickActionsViewModel) view).getLiveData();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g.$allocate();
                    o2 = o1;
                    o4 = self;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12);
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$h) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) view).observe(savedInstanceState, o2);
                    view = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment) self).getVm();
                    iA2 = 1;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, o0, iA2, o0);
                    return;
            }
        }
    }
}
