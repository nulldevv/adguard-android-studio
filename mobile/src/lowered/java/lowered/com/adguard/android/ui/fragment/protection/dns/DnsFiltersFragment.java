package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) */
public final class DnsFiltersFragment {
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$b; */
    public static Object q;
    /** LC3/a; */
    public static Object r;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object threading;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object localization;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** LN4/Q; */
    public Object recyclerAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.q = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.r = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$v.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$v) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$w) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).threading = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$y) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$z.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$z) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$A.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$A) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.L2.DnsFilterViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$B.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$B) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$C.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$C) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).m = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$x) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).localization = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)Lm3/N; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) arg1).getThreading();
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)LA2/b; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)LL2/c; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) arg1).getVm();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;ILandroid/os/Bundle;)V */
    public static void D(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;[IILandroid/os/Bundle;)V */
    public static void E(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Ljava/lang/String;)Ly/b; */
    public static Object F(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) arg1).O(arg2);
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;LN4/Q;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object H(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) arg1).P(arg2, arg3);
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Landroid/view/View;LC5/b;)V */
    public static void I(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) arg1).Q(arg2, arg3);
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Landroid/view/View;)V */
    public static void J(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) arg1).R(arg2, arg3, arg4, arg5);
        return;
    }

    /** L()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** M()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** P(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object P(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j) o0).$init(configurationHolder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** Q(Landroid/view/View;LC5/b;)V */
    public static void Q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o26 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o8 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$l) o8).$init(o0);
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$m) o3).$init(o1);
                    o15 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$k) o15).$init(o0, o2);
                    o14 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    o13 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    i5 = api.e.l.nu;
                    i12 = 0;
                    o12 = null;
                    o6 = new api.java.lang.Object[i12];
                    i11 = 63;
                    i29 = 0;
                    o29 = null;
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    o17 = o29;
                    block = 5; continue;
                case 4:
                    o6 = api.java.util.Arrays.copyOf(o6, i12);
                    o4 = ((api.android.content.Context) o4).getString(i5, o6);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i11);
                    o17 = o4;
                case 5:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i5 = api.e.l.ku;
                    o18 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$n) o4).$init(o0);
                    o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$o) o5).$init(o0);
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$p) o6).$init(o2);
                    i27 = 736;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 1;
                    i26 = 0;
                    o26 = null;
                    o16 = o14;
                    o19 = o4;
                    o20 = o5;
                    o21 = o6;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o10 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    i5 = api.e.l.ou;
                    o6 = new api.java.lang.Object[i12];
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    o5 = o29;
                    block = 8; continue;
                case 7:
                    o6 = api.java.util.Arrays.copyOf(o6, i12);
                    o4 = ((api.android.content.Context) o4).getString(i5, o6);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i11);
                    o5 = o4;
                case 8:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i6 = api.e.l.lu;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$q) o9).$init(o2);
                    i16 = 736;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 1;
                    i22 = 0;
                    o22 = null;
                    o4 = o10;
                    o7 = o8;
                    o30 = o10;
                    o10 = o18;
                    o11 = o19;
                    i12 = i20;
                    o31 = o13;
                    i13 = i21;
                    o32 = o14;
                    i14 = i22;
                    o22 = o15;
                    i15 = i16;
                    o16 = o17;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = api.A2.TransitiveWarningBundle.$allocate();
                    o5 = ((api.android.view.View) arg1).getContext();
                    o6 = o31;
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i7 = api.e.l.pu;
                    i8 = 0;
                    o8 = null;
                    o9 = new api.java.lang.Object[i8];
                    if (i7 != 0) { block = 10; continue; }
                case 9:
                    o10 = o29;
                    i7 = 63;
                    block = 11; continue;
                case 10:
                    o9 = api.java.util.Arrays.copyOf(o9, i8);
                    o5 = ((api.android.content.Context) o5).getString(i7, o9);
                    i7 = 63;
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i7);
                    o10 = o5;
                case 11:
                    o5 = ((api.android.view.View) arg1).getContext();
                    i9 = api.e.l.mu;
                    o11 = ((api.android.content.Context) o5).getText(i9);
                    o14 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$r) o14).$init(o2);
                    i20 = 736;
                    i21 = 0;
                    o21 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 1;
                    i19 = 0;
                    o19 = null;
                    o9 = o4;
                    o12 = o3;
                    o13 = o3;
                    ((api.A2.TransitiveWarningBundle) o9).$init(o10, o11, o12, o13, o14, o15, o16, i17, i18, i19, i20, o21);
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    o5 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i6 = api.e.l.dv;
                    o9 = new api.java.lang.Object[i8];
                    if (i6 != 0) { block = 13; continue; }
                case 12:
                    o10 = o29;
                    block = 14; continue;
                case 13:
                    o8 = api.java.util.Arrays.copyOf(o9, i8);
                    o5 = ((api.android.content.Context) o5).getString(i6, o8);
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i7);
                    o10 = o5;
                case 14:
                    o5 = ((api.android.view.View) arg1).getContext();
                    i6 = api.e.l.av;
                    o11 = ((api.android.content.Context) o5).getText(i6);
                    o12 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$s) o12).$init(o0);
                    o14 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$t) o14).$init(o2);
                    i20 = 992;
                    i21 = 0;
                    o21 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    o9 = o3;
                    o13 = o22;
                    ((api.A2.TransitiveWarningBundle) o9).$init(o10, o11, o12, o13, o14, o15, o16, i17, i18, i19, i20, o21);
                    o5 = o30;
                    o2 = o32;
                    o2 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o2, (api.A2.TransitiveWarningBundle) o5, (api.A2.TransitiveWarningBundle) o4, (api.A2.TransitiveWarningBundle) o3};
                    o2 = api.f7.q.p(o2);
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o1, o2);
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** w()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** x()LC3/a; */
    public static Object x() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.r;
        return o0;
    }

    /** y(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)LF5/f; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) arg1).getLocalization();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)LN4/Q; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** K()Lz/e; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.DnsFiltersScreen;
        return o0;
    }

    /** N()LL2/c; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L2.DnsFilterViewModel.class);
        return o0;
    }

    /** O(Ljava/lang/String;)Ly/b; */
    public static Object O(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i3 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).getBus();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).getThreading();
                    o1 = ((api.m3.Threading) o1).getBackground();
                    o2 = api.y.DnsFilteringManager$b.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    i3 = 1;
                    o4 = new api.kotlin.reflect.KClass[i3];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o4)[i3] = o2;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Start getting a DNS filter info for \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(url);
                    o3 = "\'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o5 = ((api.java.lang.StringBuilder) o2).$toString();
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$h) o9).$init(self, url);
                    i10 = 224;
                    i11 = 0;
                    o11 = null;
                    l2 = 100000L;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    url = api.m3.ChannelExtensions.b(o0, o1, l2, o4, o5, i6, i7, o8, o9, i10, o11);
                    url = bridge.Runtime.cast(url, api.y.DnsFilteringManager$b.class);
                    if (url == null) { block = 2; continue; }
                case 1:
                    url = ((api.y.DnsFilteringManager$b) url).a();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    url = null;
                case 3:
                    return url;
            }
        }
    }

    /** R(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Landroid/view/View;)V */
    public static void R(Object self, Object getFilterInfo, Object addCustomFilter, Object showErrorSnack, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) o4).$init(self, getFilterInfo, addCustomFilter, showErrorSnack);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Add a new DNS filter";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SceneDialogPackager$i.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).K();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.R4;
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
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).transitiveWarningHandler = o0;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).recyclerAssistant = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).getVm();
        ((api.L2.DnsFilterViewModel) o0).q();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).getVm();
        savedInstanceState = ((api.L2.DnsFilterViewModel) savedInstanceState).getConfigurationLiveData();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$g) o1).$init(self, view);
        view = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$i) view).$init(o1);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
        view = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
