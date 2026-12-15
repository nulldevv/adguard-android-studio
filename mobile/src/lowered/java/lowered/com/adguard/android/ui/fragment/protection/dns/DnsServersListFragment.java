package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) */
public final class DnsServersListFragment {
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** LN4/Q; */
    public Object assistant;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object o;
    /** Le7/g; */
    public Object localization;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$B.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$B) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$D.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$D) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$E.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$E) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$F.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$F) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.L2.DnsServersViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$G.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$G) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$H.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$H) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).o = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$C.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$C) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).localization = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).subscriptions = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b; */
    public static Object A(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).Q(arg2, arg3);
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Ljava/util/List; */
    public static Object B(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).S(arg2, arg3);
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)LF5/f; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).getLocalization();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Ljava/util/List; */
    public static Object D(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).U(arg2, arg3);
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).recyclerView;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)LA2/b; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)LL2/f; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).getVm();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;ILandroid/os/Bundle;)V */
    public static void H(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;[IILandroid/os/Bundle;)V */
    public static void I(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Lh2/a;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).W(arg2);
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Lh2/b;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).X(arg2);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LN4/Q;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).assistant = arg2;
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object M(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).Z(arg2, arg3);
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;LC5/b;)V */
    public static void N(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).a0(arg2, arg3);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Ljava/lang/String;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).b0(arg2);
        return;
    }

    /** T()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** Y(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V */
    public static void Y(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** Z(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object Z(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j) o0).$init(configurationHolder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** a0(Landroid/view/View;LC5/b;)V */
    public static void a0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null;
        int i3 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i30 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$x) o3).$init(o0);
                    o15 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$y.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$y) o15).$init(o1);
                    o14 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$w) o14).$init(o0, o2);
                    o4 = ((api.android.view.View) arg1).getContext();
                    o13 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    o29 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Wu;
                    i12 = 0;
                    o12 = null;
                    o6 = new api.java.lang.Object[i12];
                    i11 = 63;
                    i30 = 0;
                    o30 = null;
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    o17 = o30;
                    block = 5; continue;
                case 4:
                    o6 = api.java.util.Arrays.copyOf(o6, i12);
                    o5 = ((api.android.content.Context) o4).getString(i5, o6);
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i11);
                    o17 = o5;
                case 5:
                    i5 = api.e.l.Tu;
                    o18 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.h2.DnsServersListFragment$P.$allocate();
                    ((api.h2.DnsServersListFragment$P) o4).$init(o0);
                    o5 = api.h2.DnsServersListFragment$Q.$allocate();
                    ((api.h2.DnsServersListFragment$Q) o5).$init(o0);
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$k) o6).$init(o2);
                    i27 = 992;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o16 = o29;
                    o19 = o4;
                    o20 = o5;
                    o21 = o6;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    o31 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Wu;
                    o6 = new api.java.lang.Object[i12];
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    o17 = o30;
                    block = 8; continue;
                case 7:
                    o6 = api.java.util.Arrays.copyOf(o6, i12);
                    o5 = ((api.android.content.Context) o4).getString(i5, o6);
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i11);
                    o17 = o5;
                case 8:
                    i5 = api.e.l.Tu;
                    o18 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.h2.DnsServersListFragment$P.$allocate();
                    ((api.h2.DnsServersListFragment$P) o4).$init(o0);
                    o5 = api.h2.DnsServersListFragment$Q.$allocate();
                    ((api.h2.DnsServersListFragment$Q) o5).$init(o0);
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$l) o6).$init(o2);
                    i27 = 992;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o16 = o31;
                    o19 = o4;
                    o20 = o5;
                    o21 = o6;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    o32 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Wu;
                    o6 = new api.java.lang.Object[i12];
                    if (i5 != 0) { block = 10; continue; }
                case 9:
                    o17 = o30;
                    block = 11; continue;
                case 10:
                    o6 = api.java.util.Arrays.copyOf(o6, i12);
                    o5 = ((api.android.content.Context) o4).getString(i5, o6);
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i11);
                    o17 = o5;
                case 11:
                    i5 = api.e.l.Tu;
                    o18 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.h2.DnsServersListFragment$P.$allocate();
                    ((api.h2.DnsServersListFragment$P) o4).$init(o0);
                    o5 = api.h2.DnsServersListFragment$Q.$allocate();
                    ((api.h2.DnsServersListFragment$Q) o5).$init(o0);
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$m) o6).$init(o2);
                    i27 = 992;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o16 = o32;
                    o19 = o4;
                    o20 = o5;
                    o21 = o6;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    o33 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Wu;
                    o6 = new api.java.lang.Object[i12];
                    if (i5 != 0) { block = 13; continue; }
                case 12:
                    o17 = o30;
                    block = 14; continue;
                case 13:
                    o6 = api.java.util.Arrays.copyOf(o6, i12);
                    o5 = ((api.android.content.Context) o4).getString(i5, o6);
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i11);
                    o17 = o5;
                case 14:
                    i5 = api.e.l.Tu;
                    o18 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.h2.DnsServersListFragment$P.$allocate();
                    ((api.h2.DnsServersListFragment$P) o4).$init(o0);
                    o5 = api.h2.DnsServersListFragment$Q.$allocate();
                    ((api.h2.DnsServersListFragment$Q) o5).$init(o0);
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$n) o6).$init(o2);
                    i27 = 992;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o16 = o33;
                    o19 = o4;
                    o20 = o5;
                    o21 = o6;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    o34 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Xu;
                    o6 = new api.java.lang.Object[i12];
                    if (i5 != 0) { block = 16; continue; }
                case 15:
                    o5 = o30;
                    block = 17; continue;
                case 16:
                    o6 = api.java.util.Arrays.copyOf(o6, i12);
                    o5 = ((api.android.content.Context) o4).getString(i5, o6);
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i11);
                case 17:
                    i6 = api.e.l.Uu;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$o) o9).$init(o2);
                    i16 = 992;
                    i17 = 0;
                    o17 = null;
                    i10 = 0;
                    o10 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    o4 = o34;
                    o7 = o3;
                    o8 = o3;
                    o11 = o18;
                    i12 = i19;
                    o37 = o13;
                    i13 = i20;
                    o20 = o14;
                    i14 = i21;
                    o38 = o15;
                    i15 = i16;
                    o16 = o17;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = ((api.android.view.View) arg1).getContext();
                    o15 = o37;
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o15);
                    o37 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Xu;
                    i14 = 0;
                    o14 = null;
                    o6 = new api.java.lang.Object[i14];
                    if (i5 != 0) { block = 19; continue; }
                case 18:
                    o5 = o30;
                    i13 = 63;
                    block = 20; continue;
                case 19:
                    o6 = api.java.util.Arrays.copyOf(o6, i14);
                    o5 = ((api.android.content.Context) o4).getString(i5, o6);
                    i13 = 63;
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i13);
                case 20:
                    i6 = api.e.l.Uu;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$p) o9).$init(o2);
                    i16 = 992;
                    i17 = 0;
                    o17 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    o4 = o37;
                    o7 = o3;
                    o8 = o3;
                    i13 = i18;
                    i14 = i19;
                    o39 = o15;
                    i15 = i16;
                    o16 = o17;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = ((api.android.view.View) arg1).getContext();
                    o15 = o39;
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o15);
                    o35 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Xu;
                    i14 = 0;
                    o14 = null;
                    o6 = new api.java.lang.Object[i14];
                    if (i5 != 0) { block = 22; continue; }
                case 21:
                    o5 = o30;
                    i13 = 63;
                    block = 23; continue;
                case 22:
                    o6 = api.java.util.Arrays.copyOf(o6, i14);
                    o5 = ((api.android.content.Context) o4).getString(i5, o6);
                    i13 = 63;
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i13);
                case 23:
                    i6 = api.e.l.Uu;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$q) o9).$init(o2);
                    i16 = 992;
                    i17 = 0;
                    o17 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    o4 = o35;
                    o7 = o3;
                    o8 = o3;
                    i13 = i18;
                    i14 = i19;
                    o40 = o15;
                    i15 = i16;
                    o16 = o17;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = ((api.android.view.View) arg1).getContext();
                    o15 = o40;
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o15);
                    o36 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Xu;
                    i14 = 0;
                    o14 = null;
                    o6 = new api.java.lang.Object[i14];
                    if (i5 != 0) { block = 25; continue; }
                case 24:
                    o5 = o30;
                    i13 = 63;
                    block = 26; continue;
                case 25:
                    o6 = api.java.util.Arrays.copyOf(o6, i14);
                    o5 = ((api.android.content.Context) o4).getString(i5, o6);
                    i13 = 63;
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i13);
                case 26:
                    i6 = api.e.l.Uu;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$r) o9).$init(o2);
                    i16 = 992;
                    i17 = 0;
                    o17 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    o4 = o36;
                    o7 = o3;
                    o8 = o3;
                    i3 = i13;
                    i13 = i18;
                    i3 = i14;
                    i14 = i19;
                    o3 = o15;
                    i15 = i16;
                    o16 = o17;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o39 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
                    i5 = api.e.l.dv;
                    i6 = 0;
                    o6 = null;
                    o7 = new api.java.lang.Object[i6];
                    if (i5 != 0) { block = 28; continue; }
                case 27:
                    o17 = o30;
                    block = 29; continue;
                case 28:
                    o7 = api.java.util.Arrays.copyOf(o7, i6);
                    o4 = ((api.android.content.Context) o4).getString(i5, o7);
                    i5 = 63;
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i5);
                    o17 = o4;
                case 29:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i5 = api.e.l.av;
                    o18 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$z) o4).$init(o0);
                    o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$A.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$A) o5).$init(o2);
                    i27 = 992;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o16 = o39;
                    o19 = o4;
                    o21 = o5;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
                    o25 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Yu;
                    i6 = 0;
                    o6 = null;
                    o7 = new api.java.lang.Object[i6];
                    if (i5 != 0) { block = 31; continue; }
                case 30:
                    o5 = o30;
                    block = 32; continue;
                case 31:
                    o7 = api.java.util.Arrays.copyOf(o7, i6);
                    o5 = ((api.android.content.Context) o4).getString(i5, o7);
                    i6 = 63;
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i6);
                case 32:
                    i6 = api.e.l.Vu;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$s) o9).$init(o2);
                    i15 = 992;
                    i16 = 0;
                    o16 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o4 = o25;
                    o7 = o38;
                    o8 = o38;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
                    o26 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Yu;
                    i6 = 0;
                    o6 = null;
                    o7 = new api.java.lang.Object[i6];
                    if (i5 != 0) { block = 34; continue; }
                case 33:
                    o5 = o30;
                    block = 35; continue;
                case 34:
                    o7 = api.java.util.Arrays.copyOf(o7, i6);
                    o5 = ((api.android.content.Context) o4).getString(i5, o7);
                    i6 = 63;
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i6);
                case 35:
                    i6 = api.e.l.Vu;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$t) o9).$init(o2);
                    i15 = 992;
                    i16 = 0;
                    o16 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o4 = o26;
                    o7 = o38;
                    o8 = o38;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
                    o27 = api.A2.TransitiveWarningBundle.$allocate();
                    i5 = api.e.l.Yu;
                    i6 = 0;
                    o6 = null;
                    o7 = new api.java.lang.Object[i6];
                    if (i5 != 0) { block = 37; continue; }
                case 36:
                    o5 = o30;
                    block = 38; continue;
                case 37:
                    o7 = api.java.util.Arrays.copyOf(o7, i6);
                    o5 = ((api.android.content.Context) o4).getString(i5, o7);
                    i6 = 63;
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i6);
                case 38:
                    i6 = api.e.l.Vu;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$u) o9).$init(o2);
                    i15 = 992;
                    i16 = 0;
                    o16 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o4 = o27;
                    o7 = o38;
                    o8 = o38;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
                    o28 = api.A2.TransitiveWarningBundle.$allocate();
                    i3 = api.e.l.Yu;
                    i5 = 0;
                    o5 = null;
                    o6 = new api.java.lang.Object[i5];
                    if (i3 != 0) { block = 40; continue; }
                case 39:
                    o5 = o30;
                    block = 41; continue;
                case 40:
                    o5 = api.java.util.Arrays.copyOf(o6, i5);
                    o3 = ((api.android.content.Context) o4).getString(i3, o5);
                    i5 = 63;
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(o3, i5);
                    o5 = o3;
                case 41:
                    i3 = api.e.l.Vu;
                    o6 = ((api.android.content.Context) o4).getText(i3);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$v) o9).$init(o2);
                    i15 = 992;
                    i16 = 0;
                    o16 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o4 = o28;
                    o7 = o38;
                    o8 = o38;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o16 = o29;
                    o17 = o31;
                    o18 = o32;
                    o19 = o33;
                    o20 = o34;
                    o21 = o37;
                    o22 = o35;
                    o23 = o36;
                    o24 = o39;
                    o2 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o16, (api.A2.TransitiveWarningBundle) o17, (api.A2.TransitiveWarningBundle) o18, (api.A2.TransitiveWarningBundle) o19, (api.A2.TransitiveWarningBundle) o20, (api.A2.TransitiveWarningBundle) o21, (api.A2.TransitiveWarningBundle) o22, (api.A2.TransitiveWarningBundle) o23, (api.A2.TransitiveWarningBundle) o24, (api.A2.TransitiveWarningBundle) o25, (api.A2.TransitiveWarningBundle) o26, (api.A2.TransitiveWarningBundle) o27, (api.A2.TransitiveWarningBundle) o28};
                    o2 = api.f7.q.p(o2);
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o1, o2);
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** w()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** x(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.Y(arg1, arg2);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Ljava/util/List; */
    public static Object y(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).P(arg2, arg3);
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)LN4/Q; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) arg1).assistant;
        return arg1;
    }

    /** P(LL2/f$e;Z)Ljava/util/List; */
    public static Object P(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.DnsServersViewModel$e) arg1).a();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.I3.DnsProvider.class);
                    o2 = ((api.I3.DnsProvider) o5).getServers();
                    i3 = (o2 instanceof api.java.util.Collection ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.java.util.Collection) o2).isEmpty();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.I3.FeaturedDnsServer.class);
                    o6 = ((api.L2.DnsServersViewModel$e) arg1).k();
                    i6 = (o6 instanceof api.L2.DnsServersViewModel$g$a ? 1 : 0);
                    if (i6 == 0) { block = 6; continue; }
                case 8:
                    o6 = ((api.L2.DnsServersViewModel$e) arg1).k();
                    o6 = bridge.Runtime.cast(o6, api.L2.DnsServersViewModel$g$a.class);
                    i6 = ((api.L2.DnsServersViewModel$g$a) o6).a();
                    i3 = ((api.I3.DnsServer) o3).getId();
                    if (i6 != i3) { block = 6; continue; }
                case 9:
                    i4 = 1;
                case 10:
                    o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c.$allocate();
                    o6 = api.C5.Holder.$allocate();
                    o3 = api.java.lang.Boolean.valueOf(i4);
                    ((api.C5.Holder) o6).$init(o3);
                    o8 = ((api.L2.DnsServersViewModel$e) arg1).b();
                    o3 = o2;
                    o4 = self;
                    i7 = arg2;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) o3).$init(o4, o5, o6, i7, o8);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 11:
                    return o1;
            }
        }
    }

    /** Q(LL2/f$e;Z)Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b; */
    public static Object Q(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o8 = null;
        int i4 = 0, i6 = 0, i7 = 0;
        o0 = ((api.L2.DnsServersViewModel$e) arg1).k();
        o1 = api.L2.DnsServersViewModel$g$b.a;
        i4 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b.$allocate();
        o5 = api.C5.Holder.$allocate();
        o1 = api.java.lang.Boolean.valueOf(i4);
        ((api.C5.Holder) o5).$init(o1);
        i6 = ((api.L2.DnsServersViewModel$e) arg1).f();
        o8 = ((api.L2.DnsServersViewModel$e) arg1).b();
        o2 = o0;
        o3 = self;
        i7 = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b) o2).$init(o3, i4, o5, i6, i7, o8);
        return o0;
    }

    /** R()Lz/e; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.DnsServerScreen;
        return o0;
    }

    /** S(LL2/f$e;Z)Ljava/util/List; */
    public static Object S(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.DnsServersViewModel$e) arg1).c();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.I3.DnsServer.class);
                    o2 = ((api.L2.DnsServersViewModel$e) arg1).k();
                    i2 = (o2 instanceof api.L2.DnsServersViewModel$g$c ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.I3.DnsServer) o5).getId();
                    o4 = ((api.L2.DnsServersViewModel$e) arg1).k();
                    o4 = bridge.Runtime.cast(o4, api.L2.DnsServersViewModel$g$c.class);
                    i4 = ((api.L2.DnsServersViewModel$g$c) o4).a();
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i3 = 1;
                case 5:
                    o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d.$allocate();
                    o6 = api.C5.Holder.$allocate();
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    ((api.C5.Holder) o6).$init(o3);
                    o8 = ((api.L2.DnsServersViewModel$e) arg1).b();
                    o3 = o2;
                    o4 = self;
                    i7 = arg2;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) o3).$init(o4, o5, o6, i7, o8);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** U(LL2/f$e;Z)Ljava/util/List; */
    public static Object U(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.DnsServersViewModel$e) arg1).h();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.I3.DnsProvider.class);
                    o2 = ((api.I3.DnsProvider) o5).getServers();
                    i3 = (o2 instanceof api.java.util.Collection ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.java.util.Collection) o2).isEmpty();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.I3.FeaturedDnsServer.class);
                    o6 = ((api.L2.DnsServersViewModel$e) arg1).k();
                    i6 = (o6 instanceof api.L2.DnsServersViewModel$g$d ? 1 : 0);
                    if (i6 == 0) { block = 6; continue; }
                case 8:
                    o6 = ((api.L2.DnsServersViewModel$e) arg1).k();
                    o6 = bridge.Runtime.cast(o6, api.L2.DnsServersViewModel$g$d.class);
                    i6 = ((api.L2.DnsServersViewModel$g$d) o6).a();
                    i3 = ((api.I3.DnsServer) o3).getId();
                    if (i6 != i3) { block = 6; continue; }
                case 9:
                    i4 = 1;
                case 10:
                    o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c.$allocate();
                    o6 = api.C5.Holder.$allocate();
                    o3 = api.java.lang.Boolean.valueOf(i4);
                    ((api.C5.Holder) o6).$init(o3);
                    o8 = ((api.L2.DnsServersViewModel$e) arg1).b();
                    o3 = o2;
                    o4 = self;
                    i7 = arg2;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) o3).$init(o4, o5, o6, i7, o8);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 11:
                    return o1;
            }
        }
    }

    /** V()LL2/f; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).o;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L2.DnsServersViewModel.class);
        return o0;
    }

    /** W(Lh2/a;)V */
    public static void W(Object self, Object dnsServerData) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).getVm();
                    o1 = ((api.h2.DnsServerNavigationEvents$a) dnsServerData).a();
                    o0 = ((api.L2.DnsServersViewModel) o0).E(o1);
                    i1 = (o0 instanceof api.L2.DnsServersViewModel$f$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.L2.DnsServersViewModel$f$b.class);
                    dnsServerData = ((api.L2.DnsServersViewModel$f$b) o0).a();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).getLocalization();
                    dnsServerData = ((api.I3.DnsProvider) dnsServerData).f(o0);
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).b0(dnsServerData);
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.L2.DnsServersViewModel$f$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.L2.DnsServersViewModel$f$a.class);
                    dnsServerData = ((api.L2.DnsServersViewModel$f$a) o0).a();
                    dnsServerData = ((api.I3.DnsServer) dnsServerData).getName();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).b0(dnsServerData);
                    block = 6; continue;
                case 4:
                    o1 = api.L2.DnsServersViewModel$f$c.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = api.e.f.o;
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = "server_upstream";
                    o3 = ((api.h2.DnsServerNavigationEvents$a) dnsServerData).a();
                    ((api.android.os.BaseBundle) o1).putString(o2, o3);
                    o2 = "server_name";
                    dnsServerData = ((api.h2.DnsServerNavigationEvents$a) dnsServerData).b();
                    ((api.android.os.BaseBundle) o1).putString(o2, dnsServerData);
                    dnsServerData = api.e7.Unit.a;
                    ((api.Z4.NavigationFragment) self).o(i0, o1);
                case 6:
                    dnsServerData = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).getBus();
                    o0 = api.h2.DnsServerNavigationEvents$a.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.m3.Bus$e) dnsServerData).d(o0);
                    return;
            }
        }
    }

    /** X(Lh2/b;)V */
    public static void X(Object self, Object dnsServerEvent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = api.e.f.o;
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).getVm();
        dnsServerEvent = ((api.h2.DnsServerNavigationEvents$b) dnsServerEvent).a();
        dnsServerEvent = ((api.L2.DnsServersViewModel) o2).q(dnsServerEvent);
        o2 = "server_upstream";
        ((api.android.os.BaseBundle) o1).putString(o2, dnsServerEvent);
        dnsServerEvent = api.e7.Unit.a;
        ((api.Z4.NavigationFragment) self).o(i0, o1);
        dnsServerEvent = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).getBus();
        o0 = api.h2.DnsServerNavigationEvents$b.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        ((api.m3.Bus$e) dnsServerEvent).d(o0);
        return;
    }

    /** b0(Ljava/lang/String;)V */
    public static void b0(Object self, Object serverName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o2).$init(o1);
                    i1 = api.e.e.a1;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = api.a5.SnackMessageBuilder$a.b(o2, i1, i5, i3, o4);
                    o1 = bridge.Runtime.cast(o1, api.a5.Snack$h.class);
                    i2 = api.e.l.Pu;
                    serverName = new api.java.lang.Object[] {(api.java.lang.Object) serverName};
                    serverName = ((api.android.content.Context) o0).getString(i2, serverName);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(serverName, o0);
                    serverName = ((api.a5.AbstractSnackBuilder) o1).v(serverName);
                    serverName = bridge.Runtime.cast(serverName, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) serverName).y();
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).R();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.F0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).transitiveWarningHandler = o0;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).assistant = o0;
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).getBus();
        o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).getVm();
        ((api.L2.DnsServersViewModel) o0).z();
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).subscriptions;
        o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).getBus();
        o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$f) o6).$init(self);
        o2 = api.h2.DnsServerNavigationEvents$b.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        i3 = 1;
        i4 = 1;
        i5 = 1;
        o1 = ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
        ((api.java.util.ArrayList) o0).add(o1);
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).subscriptions;
        o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).getBus();
        o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$g) o6).$init(self);
        o2 = api.h2.DnsServerNavigationEvents$a.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.m2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i0 = api.e.f.n1;
                    o0 = ((api.android.view.View) savedInstanceState).findViewById(i0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.h2.K.$allocate();
                    ((api.h2.K) o1).$init(self);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 2:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    o1 = api.e7.Tuples$t.a(o0, o1);
                    o1 = api.f7.L.e(o1);
                    i2 = api.e.f.z9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.m9;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
                    o2 = api.f7.q.p(o2);
                    o0 = api.e7.Tuples$t.a(o0, o2);
                    o0 = api.f7.L.e(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) savedInstanceState).i(o1, o0);
                    iA2 = api.e.f.f3;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).recyclerView = savedInstanceState;
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).getVm();
                    savedInstanceState = ((api.L2.DnsServersViewModel) savedInstanceState).getConfigurationLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$h) o1).$init(self, view);
                    view = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$i) view).$init(o1);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
                    view = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment) self).getVm();
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, o0, iA2, o0);
                    return;
            }
        }
    }
}
