package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) */
public final class DnsProviderDetailsFragment {
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$a; */
    public static Object n;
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
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.n = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.Z4.NavigationFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$u.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$u) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) self).j = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$v) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) self).localization = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;[IILandroid/os/Bundle;)V */
    public static void A(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LN4/Q;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object C(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) arg1).H(arg2, arg3);
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;Landroid/view/View;LC5/b;)V */
    public static void D(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) arg1).I(arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LL2/e$b;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) arg1).J(arg2, arg3);
        return;
    }

    /** F()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** H(Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object H(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = api.e.f.U7;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o1 = o0;
        o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
        api.kotlin.jvm.internal.Intrinsics.d(o1);
        i2 = 0;
        o2 = null;
        o2 = new api.android.view.View[i2];
        i3 = 0;
        o3 = null;
        i4 = 2;
        api.W4.ShadowExtensions$o.f(o1, o2, o3, i4, o3);
        o2 = "also(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i) o0).$init(arg2, self, arg1);
        arg1 = api.N4.LinearRecyclerPackager$K.d(o1, o3, o0, i4, o3);
        return arg1;
    }

    /** I(Landroid/view/View;LC5/b;)V */
    public static void I(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o8 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$k) o8).$init(o0);
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$l) o3).$init(o1);
                    o15 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$j) o15).$init(o0, o2);
                    o14 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    o13 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    i5 = api.e.l.Cu;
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
                    i5 = api.e.l.zu;
                    o18 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$m) o4).$init(o2, o0);
                    o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$n) o5).$init(o0);
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$o) o6).$init(o2);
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
                    i5 = api.e.l.Du;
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
                    i6 = api.e.l.Au;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$p) o9).$init(o2);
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
                    i7 = api.e.l.Eu;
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
                    i9 = api.e.l.Bu;
                    o11 = ((api.android.content.Context) o5).getText(i9);
                    o14 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$q) o14).$init(o2);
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
                    o12 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$r) o12).$init(o0);
                    o14 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$s) o14).$init(o2);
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
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** w(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)LF5/f; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) arg1).getLocalization();
        return arg1;
    }

    /** x(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)LN4/Q; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)LA2/b; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)LL2/e; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) arg1).getVm();
        return arg1;
    }

    /** G()LL2/e; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) self).j;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L2.DnsProviderDetailsViewModel.class);
        return o0;
    }

    /** J(LL2/e$b;Landroid/view/View;)V */
    public static void J(Object self, Object configuration, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t) o4).$init(configuration, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Choose a DNS provider server type";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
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
        iA3 = api.e.g.E0;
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
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) self).transitiveWarningHandler = o0;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) self).recyclerAssistant = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "provider_id";
                    i0 = ((api.android.os.BaseBundle) o0).getInt(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) self).getVm();
                    ((api.L2.DnsProviderDetailsViewModel) o1).q(i0);
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i0, o2, i1, o2);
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
        savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment) self).getVm();
        savedInstanceState = ((api.L2.DnsProviderDetailsViewModel) savedInstanceState).getConfigurationLiveData();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$g) o1).$init(self, view);
        view = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$h) view).$init(o1);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
        return;
    }
}
