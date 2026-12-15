package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFilterDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) */
public final class DnsFilterDetailsFragment {
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$a; */
    public static Object n;
    /** LC3/a; */
    public static Object o;
    /** Le7/g; */
    public Object j;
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
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.n = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.o = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$A.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$A) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$B.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$B) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$C.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$C) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.DnsFilterDetailsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$D.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$D) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$E.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$E) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) self).j = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$z.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$z) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) self).localization = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;)LI2/t; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) arg1).getVm();
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;)V */
    public static void B(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) arg1).J();
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;[IILandroid/os/Bundle;)V */
    public static void C(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;LN4/Q;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object E(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) arg1).K(arg2, arg3);
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;Landroid/view/View;LC5/b;)V */
    public static void F(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) arg1).L(arg2, arg3);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;Lo1/b;Landroid/view/View;)V */
    public static void G(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) arg1).M(arg2, arg3);
        return;
    }

    /** H()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** J()V */
    public static void J(Object self) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(self);
        return;
    }

    /** K(Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object K(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = api.e.f.U7;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = arg1;
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        i1 = 0;
        o1 = null;
        o1 = new api.android.view.View[i1];
        i2 = 0;
        o2 = null;
        i3 = 2;
        api.W4.ShadowExtensions$o.f(o0, o1, o2, i3, o2);
        o1 = "also(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
        arg1 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k) arg1).$init(arg2, self);
        arg1 = api.N4.LinearRecyclerPackager$K.d(o0, o2, arg1, i3, o2);
        return arg1;
    }

    /** L(Landroid/view/View;LC5/b;)V */
    public static void L(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o8 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$m) o8).$init(o0);
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$n) o3).$init(o1);
                    o15 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$l) o15).$init(o0, o2);
                    o14 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    o13 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    i5 = api.e.l.Nt;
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
                    i5 = api.e.l.Jt;
                    o18 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$p) o4).$init(o0);
                    o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$q) o5).$init(o0);
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$r) o6).$init(o2);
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
                    o16 = o14;
                    o19 = o4;
                    o20 = o5;
                    o21 = o6;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o10 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    i5 = api.e.l.Ot;
                    o6 = new api.java.lang.Object[i12];
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    o31 = o29;
                    block = 8; continue;
                case 7:
                    o6 = api.java.util.Arrays.copyOf(o6, i12);
                    o4 = ((api.android.content.Context) o4).getString(i5, o6);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i11);
                    o31 = o4;
                case 8:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i5 = api.e.l.Kt;
                    o32 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$s) o4).$init(o0);
                    o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$t) o5).$init(o0);
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$u) o6).$init(o2);
                    i41 = 992;
                    i42 = 0;
                    o42 = null;
                    i36 = 0;
                    o36 = null;
                    i37 = 0;
                    o37 = null;
                    i38 = 0;
                    o38 = null;
                    i39 = 0;
                    o39 = null;
                    i40 = 0;
                    o40 = null;
                    o30 = o10;
                    o33 = o4;
                    o34 = o5;
                    o35 = o6;
                    ((api.A2.TransitiveWarningBundle) o30).$init(o31, o32, o33, o34, o35, o36, o37, i38, i39, i40, i41, o42);
                    o9 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    i5 = api.e.l.Pt;
                    o6 = new api.java.lang.Object[i12];
                    if (i5 != 0) { block = 10; continue; }
                case 9:
                    o5 = o29;
                    block = 11; continue;
                case 10:
                    o6 = api.java.util.Arrays.copyOf(o6, i12);
                    o4 = ((api.android.content.Context) o4).getString(i5, o6);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i11);
                    o5 = o4;
                case 11:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i6 = api.e.l.Lt;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o7 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$v) o7).$init(o2);
                    i16 = 992;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    o4 = o9;
                    o23 = o7;
                    o7 = o8;
                    o43 = o9;
                    o9 = o23;
                    o44 = o10;
                    o10 = o18;
                    o11 = o19;
                    i12 = i20;
                    o45 = o13;
                    i13 = i21;
                    o46 = o14;
                    i14 = i22;
                    o22 = o15;
                    i15 = i16;
                    o16 = o17;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = api.A2.TransitiveWarningBundle.$allocate();
                    o5 = ((api.android.view.View) arg1).getContext();
                    o6 = o45;
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i7 = api.e.l.Qt;
                    i8 = 0;
                    o8 = null;
                    o9 = new api.java.lang.Object[i8];
                    if (i7 != 0) { block = 13; continue; }
                case 12:
                    o10 = o29;
                    i7 = 63;
                    block = 14; continue;
                case 13:
                    o9 = api.java.util.Arrays.copyOf(o9, i8);
                    o5 = ((api.android.content.Context) o5).getString(i7, o9);
                    i7 = 63;
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i7);
                    o10 = o5;
                case 14:
                    o5 = ((api.android.view.View) arg1).getContext();
                    i9 = api.e.l.Mt;
                    o11 = ((api.android.content.Context) o5).getText(i9);
                    o14 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$w) o14).$init(o2);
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
                    o9 = o4;
                    o12 = o3;
                    o13 = o3;
                    ((api.A2.TransitiveWarningBundle) o9).$init(o10, o11, o12, o13, o14, o15, o16, i17, i18, i19, i20, o21);
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    o5 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i6 = api.e.l.dv;
                    o9 = new api.java.lang.Object[i8];
                    if (i6 != 0) { block = 16; continue; }
                case 15:
                    o10 = o29;
                    block = 17; continue;
                case 16:
                    o8 = api.java.util.Arrays.copyOf(o9, i8);
                    o5 = ((api.android.content.Context) o5).getString(i6, o8);
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i7);
                    o10 = o5;
                case 17:
                    o5 = ((api.android.view.View) arg1).getContext();
                    i6 = api.e.l.av;
                    o11 = ((api.android.content.Context) o5).getText(i6);
                    o12 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$x) o12).$init(o0);
                    o14 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$o) o14).$init(o2);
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
                    o6 = o43;
                    o5 = o44;
                    o2 = o46;
                    o2 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o2, (api.A2.TransitiveWarningBundle) o5, (api.A2.TransitiveWarningBundle) o6, (api.A2.TransitiveWarningBundle) o4, (api.A2.TransitiveWarningBundle) o3};
                    o2 = api.f7.q.p(o2);
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o1, o2);
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** w()LC3/a; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.o;
        return o0;
    }

    /** x(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;)LF5/f; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) arg1).getLocalization();
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;)LN4/Q; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;)LA2/b; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** I()LI2/t; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) self).j;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.DnsFilterDetailsViewModel.class);
        return o0;
    }

    /** M(Lo1/b;Landroid/view/View;)V */
    public static void M(Object self, Object filterWithMeta, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$y.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$y) o4).$init(filterWithMeta, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Remove DNS filter";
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
        iA3 = api.e.g.Q4;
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
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) self).transitiveWarningHandler = o0;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) self).recyclerAssistant = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "dns_filter_key";
                    i0 = ((api.android.os.BaseBundle) o0).getInt(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) self).getVm();
                    ((api.I2.DnsFilterDetailsViewModel) o1).m(i0);
                    return;
                case 2:
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) self).J();
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment) self).getVm();
        savedInstanceState = ((api.I2.DnsFilterDetailsViewModel) savedInstanceState).getConfigurationLiveData();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$i) o1).$init(self, view);
        view = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$j) view).$init(o1);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
        return;
    }
}
