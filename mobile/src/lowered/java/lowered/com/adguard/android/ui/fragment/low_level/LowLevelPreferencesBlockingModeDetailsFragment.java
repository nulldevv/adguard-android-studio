package lowered.com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBlockingModeDetailsFragment.kt (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) */
public final class LowLevelPreferencesBlockingModeDetailsFragment {
    /** Le7/g; */
    public Object m;
    /** LN4/Q; */
    public Object recyclerAssistant;
    public String ipv4InputText;
    public String ipv6InputText;
    /** LA2/b; */
    public Object transitiveWarningHandler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$p.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$p) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$q) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$r) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.P2.LowLevelPreferencesBlockingModeViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$s) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$t) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)I */
    public static int B(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).P(arg2);
        return iA0;
    }

    /** C(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)I */
    public static int C(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).Q(arg2);
        return iA0;
    }

    /** D(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;)Ljava/lang/String; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).ipv4InputText;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;)Ljava/lang/String; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).ipv6InputText;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;)LN4/Q; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object G(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).R(arg2, arg3);
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;)LA2/b; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;)LP2/a; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).getVm();
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;Ljava/lang/String;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).ipv4InputText = arg2;
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;Ljava/lang/String;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).ipv6InputText = arg2;
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;LN4/Q;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object M(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).T(arg2, arg3);
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;Landroid/view/View;LC5/b;)V */
    public static void N(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) arg1).U(arg2, arg3);
        return;
    }

    /** O()Lcom/adguard/android/ui/preferences/catalog/BlockingModeType; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "blocking_mode_type";
                    i0 = ((api.android.os.BaseBundle) o0).getInt(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).getVm();
                    o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) o1).l(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** P(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)I */
    public static int P(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$d.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.l.Cn;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = api.e.l.xn;
                case 5:
                    return iA1;
            }
        }
    }

    /** Q(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)I */
    public static int Q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$d.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.l.Dn;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = api.e.l.yn;
                case 5:
                    return iA1;
            }
        }
    }

    /** R(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$d.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    o1 = "getString(...)";
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.l.Im;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 9; continue;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    iA1 = api.e.l.Om;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 9; continue;
                case 7:
                    iA1 = api.e.l.Km;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 9; continue;
                case 8:
                    iA1 = api.e.l.Lm;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                case 9:
                    return arg1;
            }
        }
    }

    /** S()LP2/a; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.P2.LowLevelPreferencesBlockingModeViewModel.class);
        return o0;
    }

    /** T(Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object T(Object self, Object view, Object configurationHolder) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        i1 = api.e.f.U7;
        o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$g) o3).$init(configurationHolder, self, view);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = view;
        view = api.N4.LinearRecyclerPackager$K.c(o0, i1, o2, o3, i4, o5);
        return view;
    }

    /** U(Landroid/view/View;LC5/b;)V */
    public static void U(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o36 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).O();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    i1 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(o0, i4, o5, i1, o5);
                    return;
                case 4:
                    o10 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$h) o10).$init(o1);
                    o9 = api.A2.TransitiveWarningBundle.$allocate();
                    o6 = ((api.android.view.View) arg1).getContext();
                    o7 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    i8 = api.e.l.ym;
                    o11 = new api.java.lang.Object[i4];
                    i15 = 63;
                    if (i8 != 0) { block = 6; continue; }
                case 5:
                    o12 = o5;
                    block = 7; continue;
                case 6:
                    o11 = api.java.util.Arrays.copyOf(o11, i4);
                    o6 = ((api.android.content.Context) o6).getString(i8, o11);
                    o6 = api.androidx.core.text.HtmlCompat.fromHtml(o6, i15);
                    o12 = o6;
                case 7:
                    o6 = ((api.android.view.View) arg1).getContext();
                    i8 = api.e.l.xm;
                    o13 = ((api.android.content.Context) o6).getText(i8);
                    o14 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$i) o14).$init(o0, o3);
                    o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$j) o3).$init(o0);
                    o6 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$k) o6).$init(o2);
                    i22 = 992;
                    i23 = 0;
                    o23 = null;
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
                    o11 = o9;
                    i8 = i15;
                    o15 = o3;
                    o16 = o6;
                    ((api.A2.TransitiveWarningBundle) o11).$init(o12, o13, o14, o15, o16, o17, o18, i19, i20, i21, i22, o23);
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    o6 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    i11 = api.e.l.Em;
                    o12 = new api.java.lang.Object[i4];
                    if (i11 != 0) { block = 9; continue; }
                case 8:
                    o25 = o5;
                    block = 10; continue;
                case 9:
                    o12 = api.java.util.Arrays.copyOf(o12, i4);
                    o6 = ((api.android.content.Context) o6).getString(i11, o12);
                    o6 = api.androidx.core.text.HtmlCompat.fromHtml(o6, i8);
                    o25 = o6;
                case 10:
                    o6 = ((api.android.view.View) arg1).getContext();
                    i11 = api.e.l.Fm;
                    o26 = ((api.android.content.Context) o6).getText(i11);
                    o6 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$l) o6).$init(o0);
                    o11 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$m) o11).$init(o0);
                    o12 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$n) o12).$init(o2);
                    i35 = 992;
                    i36 = 0;
                    o36 = null;
                    i30 = 0;
                    o30 = null;
                    i31 = 0;
                    o31 = null;
                    i32 = 0;
                    o32 = null;
                    i33 = 0;
                    o33 = null;
                    i34 = 0;
                    o34 = null;
                    o24 = o3;
                    o27 = o6;
                    o28 = o11;
                    o29 = o12;
                    ((api.A2.TransitiveWarningBundle) o24).$init(o25, o26, o27, o28, o29, o30, o31, i32, i33, i34, i35, o36);
                    o15 = api.A2.TransitiveWarningBundle.$allocate();
                    o6 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    i7 = api.e.l.Cm;
                    o11 = new api.java.lang.Object[i4];
                    if (i7 != 0) { block = 12; continue; }
                case 11:
                    o7 = o5;
                    block = 13; continue;
                case 12:
                    o4 = api.java.util.Arrays.copyOf(o11, i4);
                    o4 = ((api.android.content.Context) o6).getString(i7, o4);
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i8);
                    block = 11; continue;
                case 13:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i5 = api.e.l.Dm;
                    o8 = ((api.android.content.Context) o4).getText(i5);
                    o11 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$o) o11).$init(o2);
                    i17 = 992;
                    i18 = 0;
                    o18 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i2 = 0;
                    o2 = null;
                    i16 = 0;
                    o16 = null;
                    o6 = o15;
                    o4 = o9;
                    o9 = o10;
                    o5 = o15;
                    i15 = i2;
                    ((api.A2.TransitiveWarningBundle) o6).$init(o7, o8, o9, o10, o11, o12, o13, i14, i15, i16, i17, o18);
                    o2 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o4, (api.A2.TransitiveWarningBundle) o3, (api.A2.TransitiveWarningBundle) o5};
                    o2 = api.f7.q.p(o2);
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o1, o2);
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) o0).transitiveWarningHandler = o3;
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
        iA3 = api.e.g.D1;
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
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).transitiveWarningHandler = o0;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).recyclerAssistant = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).ipv4InputText;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).getVm();
                    ((api.P2.LowLevelPreferencesBlockingModeViewModel) o1).n(o0);
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).ipv6InputText;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).getVm();
                    ((api.P2.LowLevelPreferencesBlockingModeViewModel) o1).o(o0);
                case 6:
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
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).O();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i0, o2, i1, o2);
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).getVm();
                    ((api.P2.LowLevelPreferencesBlockingModeViewModel) o1).i(o0);
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment) self).getVm();
        savedInstanceState = ((api.P2.LowLevelPreferencesBlockingModeViewModel) savedInstanceState).getConfigurationLiveData();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$e) o1).$init(self, view);
        view = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$f) view).$init(o1);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
        return;
    }
}
