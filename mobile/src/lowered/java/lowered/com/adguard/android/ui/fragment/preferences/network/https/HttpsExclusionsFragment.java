package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) */
public final class HttpsExclusionsFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$b; */
    public static Object s;
    /** LC3/a; */
    public static Object t;
    /** Le7/g; */
    public Object m;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object searchView;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public Object httpsFilteringMode;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.s = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.t = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$t.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$t) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$u) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$v) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.S2.HttpsExclusionsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$w) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$x) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).m = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.a0(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).V(arg2);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LS2/a$a;Ljava/lang/String;ZZ)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c; */
    public static Object D(Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).W(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;Ly4/b;)V */
    public static void E(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).X(arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).httpsFilteringMode;
        return arg1;
    }

    /** G()LC3/a; */
    public static Object G() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.t;
        return o0;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)LN4/Q; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).searchView;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)LA2/b; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)LS2/a; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).getVm();
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).httpsFilteringMode = arg2;
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LN4/Q;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Landroid/widget/ImageView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void N(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).Z(arg2, arg3);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LC5/b;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LN4/Q; */
    public static Object O(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).b0(arg2, arg3, arg4);
        return arg1;
    }

    /** P(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Landroid/widget/TextView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void P(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).c0(arg2, arg3);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LN4/b0;LC5/b;)V */
    public static void Q(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).d0(arg2, arg3);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Landroid/view/View;LC5/b;)V */
    public static void R(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).e0(arg2, arg3);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroid/view/View;)V */
    public static void S(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).f0(arg2, arg3, arg4, arg5);
        return;
    }

    /** T(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lt7/o;Lkotlin/jvm/functions/Function1;)V */
    public static void T(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).g0(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;Landroid/view/View;)V */
    public static void U(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) arg1).h0(arg2, arg3);
        return;
    }

    /** a0(LL4/b;Landroid/view/View;)V */
    public static void a0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** e0(Landroid/view/View;LC5/b;)V */
    public static void e0(Object self, Object view, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o16 = null;
        int i3 = 0, i4 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) o0).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = ((api.C5.OptionalHolder) configurationHolder).a();
                    o2 = bridge.Runtime.cast(o2, api.S2.HttpsExclusionsViewModel$a.class);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    i3 = api.e.l.qe;
                    i4 = 0;
                    o4 = null;
                    o5 = new api.java.lang.Object[i4];
                    if (i3 != 0) { block = 9; continue; }
                case 7:
                    i3 = 0;
                    o3 = null;
                case 8:
                    o5 = o3;
                    block = 10; continue;
                case 9:
                    o4 = api.java.util.Arrays.copyOf(o5, i4);
                    o3 = ((api.android.content.Context) o1).getString(i3, o4);
                    i4 = 63;
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(o3, i4);
                    block = 8; continue;
                case 10:
                    if (o5 != null) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    i4 = api.e.l.pe;
                    o6 = ((api.android.content.Context) o1).getText(i4);
                    o7 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$n) o7).$init(o0, o2);
                    o8 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$o) o8).$init(o0);
                    o9 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$p.$allocate();
                    o1 = configurationHolder;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$p) o9).$init(o1);
                    i15 = 736;
                    i16 = 0;
                    o16 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 1;
                    i14 = 0;
                    o14 = null;
                    o4 = o3;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o1 = api.f7.q.e(o3);
                    o2 = api.A2.TransitiveWarningHandler.$allocate();
                    o3 = view;
                    ((api.A2.TransitiveWarningHandler) o2).$init(o3, o1);
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) o0).transitiveWarningHandler = o2;
                    return;
            }
        }
    }

    /** V(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void V(Object self, Object mode) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$f.a;
                    iA1 = ((api.java.lang.Enum) mode).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    mode = api.com.adguard.android.management.https.HttpsFilteringMode.AllExceptDomainsFromList;
                    block = 5; continue;
                case 3:
                    mode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) mode).$init();
                    throw (Throwable) mode;
                case 4:
                    mode = api.com.adguard.android.management.https.HttpsFilteringMode.OnlyDomainsFromList;
                case 5:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).httpsFilteringMode = mode;
                    return;
            }
        }
    }

    /** W(LS2/a$a;Ljava/lang/String;ZZ)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c; */
    public static Object W(Object self, Object configuration, Object rule, int enabled, int includedSubdomains) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0;
        o6 = api.C5.OptionalHolder.$allocate();
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.C5.OptionalHolder) o6).$init(o0, i1, o0);
        o14 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e.$allocate();
        o2 = api.C5.Holder.$allocate();
        o0 = api.java.lang.Boolean.valueOf(includedSubdomains);
        ((api.C5.Holder) o2).$init(o0);
        o5 = ((api.S2.HttpsExclusionsViewModel$a) configuration).getColorStrategy();
        o0 = o14;
        o1 = self;
        o3 = rule;
        o4 = o6;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) o0).$init(o1, o2, o3, o4, o5);
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c.$allocate();
        o10 = api.C5.Holder.$allocate();
        o1 = api.java.lang.Boolean.valueOf(enabled);
        ((api.C5.Holder) o10).$init(o1);
        o12 = api.C5.Holder.$allocate();
        o1 = api.java.lang.Boolean.valueOf(includedSubdomains);
        ((api.C5.Holder) o12).$init(o1);
        o13 = api.C5.Holder.$allocate();
        o1 = api.java.lang.Boolean.FALSE;
        ((api.C5.Holder) o13).$init(o1);
        o7 = o0;
        o8 = self;
        o9 = configuration;
        o11 = rule;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c) o7).$init(o8, o9, o10, o11, o12, o13, o14);
        ((api.C5.OptionalHolder) o6).e(o0);
        return o0;
    }

    /** X(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;Ly4/b;)V */
    public static void X(Object self, Object input, Object isRuleExists, Object addRule, Object includeSubdomains, Object dialog) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (input == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).getTrimmedText();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toLowerCase(o1);
                    o1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "";
                case 4:
                    i1 = api.N8.o.y(o0);
                    i2 = 1;
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    if (input == null) { block = 7; continue; }
                case 6:
                    iA2 = api.e.l.Zd;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).y(iA2, i2);
                case 7:
                    return;
                case 8:
                    isRuleExists = ((api.kotlin.jvm.functions.Function1) isRuleExists).invoke(o0);
                    isRuleExists = bridge.Runtime.cast(isRuleExists, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) isRuleExists).booleanValue();
                    if (iA2 == 0) { block = 12; continue; }
                case 9:
                    if (input == null) { block = 11; continue; }
                case 10:
                    iA2 = api.e.l.Yd;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).y(iA2, i2);
                case 11:
                    return;
                case 12:
                    isRuleExists = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).getVm();
                    iA2 = ((api.S2.HttpsExclusionsViewModel) isRuleExists).d(o0);
                    if (iA2 != 0) { block = 16; continue; }
                case 13:
                    if (input == null) { block = 15; continue; }
                case 14:
                    iA2 = api.e.l.ae;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).y(iA2, i2);
                case 15:
                    return;
                case 16:
                    if (includeSubdomains == null) { block = 18; continue; }
                case 17:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) includeSubdomains).isChecked();
                    block = 19; continue;
                case 18:
                    iA1 = 0;
                    input = null;
                case 19:
                    input = api.java.lang.Boolean.valueOf(iA1);
                    ((api.kotlin.jvm.functions.Function2) addRule).invoke(o0, input);
                    ((api.y4.DialogInterface) dialog).dismiss();
                    return;
            }
        }
    }

    /** Y()LS2/a; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.S2.HttpsExclusionsViewModel.class);
        return o0;
    }

    /** Z(Landroid/widget/ImageView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void Z(Object self, Object option, Object mode) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.j;
        o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$j) o1).$init(option, self, mode);
        mode = api.L4.PopupPackager$f.a(option, i0, o1);
        o0 = api.Z1.a.$allocate();
        ((api.Z1.a) o0).$init(mode);
        ((api.android.view.View) option).setOnClickListener(o0);
        return;
    }

    /** b0(LC5/b;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LN4/Q; */
    public static Object b0(Object self, Object configurationHolder, Object recyclerView, Object searchView) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA3 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k) o0).$init(searchView, self, configurationHolder);
        iA1 = 2;
        iA3 = 0;
        searchView = null;
        configurationHolder = api.N4.LinearRecyclerPackager$K.d(recyclerView, searchView, o0, iA1, searchView);
        return configurationHolder;
    }

    /** c0(Landroid/widget/TextView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void c0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$f.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 1;
                    if (iA2 == i0) { block = 7; continue; }
                case 1:
                    i0 = 2;
                    if (iA2 == i0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg2 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = api.e.l.oe;
                    i1 = 0;
                    o1 = null;
                    o2 = new api.java.lang.Object[i1];
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    iA2 = 0;
                    arg2 = null;
                    block = 6; continue;
                case 5:
                    o1 = api.java.util.Arrays.copyOf(o2, i1);
                    arg2 = ((api.android.content.Context) arg2).getString(i0, o1);
                    i0 = 63;
                    arg2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, i0);
                case 6:
                    ((api.android.widget.TextView) arg1).setText(arg2);
                    block = 8; continue;
                case 7:
                    arg2 = ((api.android.view.View) arg1).getContext();
                    i0 = api.e.l.ne;
                    arg2 = ((api.android.content.Context) arg2).getString(i0);
                    ((api.android.widget.TextView) arg1).setText(arg2);
                case 8:
                    return;
            }
        }
    }

    /** d0(LN4/b0;LC5/b;)V */
    public static void d0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.N4.SwipeHandlers$Z.Right;
        o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l) o1).$init(arg2, self);
        ((api.N4.SwipeHandlerGroups$b0) arg1).a(o0, o1);
        o0 = api.N4.SwipeHandlers$Z.Left;
        o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m) o1).$init(arg2, self);
        ((api.N4.SwipeHandlerGroups$b0) arg1).c(o0, o1);
        return;
    }

    /** f0(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroid/view/View;)V */
    public static void f0(Object self, Object arg1, Object isRuleExists, Object addRule, Object sourceView) throws Throwable {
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
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Add a new Https exclusion, https mode: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q) o4).$init(arg1, self, isRuleExists, addRule);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** g0(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lt7/o;Lkotlin/jvm/functions/Function1;)V */
    public static void g0(Object self, Object mode, Object rule, int allSubdomains, Object isRuleExists, Object editRule, Object removeRule) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o9 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r.$allocate();
                    o1 = o9;
                    o2 = mode;
                    o3 = rule;
                    i4 = allSubdomains;
                    o5 = isRuleExists;
                    o6 = self;
                    o7 = editRule;
                    o8 = removeRule;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) o1).$init(o2, o3, i4, o5, o6, o7, o8);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Edit Https exclusion dialog";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o4 = o9;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** h0(Lcom/adguard/android/management/https/HttpsFilteringMode;Landroid/view/View;)V */
    public static void h0(Object self, Object mode, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s) o4).$init(self, mode);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "HTTPS Exclusions reset to defaults dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** i0(Z)Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public static Object i0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.com.adguard.android.management.https.HttpsFilteringMode.AllExceptDomainsFromList;
                    block = 3; continue;
                case 2:
                    oA1 = api.com.adguard.android.management.https.HttpsFilteringMode.OnlyDomainsFromList;
                case 3:
                    return oA1;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.y1;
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
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).transitiveWarningHandler = o0;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).recyclerAssistant = o0;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).searchView = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).httpsFilteringMode;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).getVm();
                    ((api.S2.HttpsExclusionsViewModel) o1).l(o0);
                case 2:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i3 = 0, i10 = 0, i11 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o5 = view;
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) o9).softInputModeAssistant;
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) o5).findViewById(i1);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) o0).A(o1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o2 = "show_allowlist";
                    i3 = ((api.android.os.BaseBundle) o0).containsKey(o2);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.android.os.BaseBundle) o0).getBoolean(o2, i1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) o9).i0(i0);
                case 6:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) o9).httpsFilteringMode = o1;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) o5).findViewById(i0);
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.androidx.recyclerview.widget.RecyclerView.class);
                    i0 = api.e.f.u7;
                    o0 = ((api.android.view.View) o5).findViewById(i0);
                    o7 = o0;
                    o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i0 = api.e.f.m2;
                    o0 = ((api.android.view.View) o5).findViewById(i0);
                    o8 = o0;
                    o8 = bridge.Runtime.cast(o8, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i0 = api.e.f.x2;
                    o0 = ((api.android.view.View) o8).findViewById(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.widget.ImageView.class);
                    i0 = api.e.f.m9;
                    o0 = ((api.android.view.View) o8).findViewById(i0);
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.android.widget.TextView.class);
                    i0 = api.e.f.W1;
                    o0 = ((api.android.view.View) o8).findViewById(i0);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.TextView.class);
                    i0 = api.e.f.z8;
                    o0 = ((api.android.view.View) o8).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) o9).searchView = o0;
                    i0 = api.e.f.k2;
                    o0 = ((api.android.view.View) o8).findViewById(i0);
                    o13 = o0;
                    o13 = bridge.Runtime.cast(o13, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    o10 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) o9).searchView;
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.z9;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i11 = api.e.f.m9;
                    o11 = api.java.lang.Integer.valueOf(i11);
                    i14 = api.e.f.W1;
                    o14 = api.java.lang.Integer.valueOf(i14);
                    i15 = api.e.f.z8;
                    o15 = api.java.lang.Integer.valueOf(i15);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o11, (api.java.lang.Integer) o14, (api.java.lang.Integer) o15};
                    o1 = api.f7.q.p(o1);
                    o1 = api.e7.Tuples$t.a(o0, o1);
                    o14 = api.f7.L.e(o1);
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i11 = api.e.f.k2;
                    o11 = api.java.lang.Integer.valueOf(i11);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o11};
                    o1 = api.f7.q.p(o1);
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    o15 = api.f7.L.e(o0);
                    o11 = o8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o10).a(o11, o12, o13, o14, o15);
                    o0 = api.N4.RVFastScroller.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    o1 = ((api.android.view.View) view).getContext();
                    o10 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o10);
                    i11 = api.e.b.z;
                    i1 = api.y3.ColorExtensions.a(o1, i11);
                    o11 = ((api.android.view.View) view).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o10);
                    i10 = api.e.b.A;
                    i10 = api.y3.ColorExtensions.a(o11, i10);
                    o11 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$g) o11).$init(o8);
                    ((api.N4.RVFastScroller) o0).$init(o6, i1, i10, o11);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment) self).getVm();
                    o10 = ((api.S2.HttpsExclusionsViewModel) o0).getConfigurationLiveData();
                    o11 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o0);
                    o12 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$h.$allocate();
                    o0 = o12;
                    o1 = self;
                    o5 = view;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$h) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$i) o0).$init(o12);
                    ((api.g5.RealTimeLiveData) o10).observe(o11, o0);
                    return;
            }
        }
    }
}
