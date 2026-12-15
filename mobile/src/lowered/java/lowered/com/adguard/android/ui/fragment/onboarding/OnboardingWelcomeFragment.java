package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingWelcomeFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) */
public final class OnboardingWelcomeFragment {
    /** Le7/g; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object progress;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$i) o0).$init(o1);
        o2 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$j) o3).$init(self);
        o4 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$k) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).k = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) arg1).progress;
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;)Lcom/adguard/android/ui/viewmodel/onboarding/a; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) arg1).getVm();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;ILandroid/os/Bundle;)V */
    public static void C(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;Landroid/view/View;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) arg1).O(arg2);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) arg1).P(arg2);
        return;
    }

    /** G()Lcom/adguard/android/ui/viewmodel/onboarding/a; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel.class);
        return o0;
    }

    /** I(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;Landroid/view/View;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    i8 = 28;
                    i9 = 0;
                    o9 = null;
                    i2 = 1;
                    l3 = 0L;
                    l5 = 0L;
                    i7 = 0;
                    o7 = null;
                    o1 = arg2;
                    api.h5.Animation.k(o1, i2, l3, l5, o7, i8, o9);
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) arg1).progress;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "progress";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = o0;
                    o7 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$c) o7).$init(arg1);
                    i8 = 14;
                    i9 = 0;
                    o9 = null;
                    i2 = 0;
                    o2 = null;
                    l3 = 0L;
                    l5 = 0L;
                    api.h5.Animation.g(o1, i2, l3, l5, o7, i8, o9);
                    arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) arg1).getVm();
                    arg2 = ((api.android.view.View) arg2).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).E(arg2);
                    return;
            }
        }
    }

    /** K(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;Landroid/widget/CompoundButton;Z)V */
    public static void K(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) arg1).getVm();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).setCrashReporting(arg3);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;Landroid/widget/CompoundButton;Z)V */
    public static void N(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) arg1).getVm();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).setTechnicalAndInteractionData(arg3);
        return;
    }

    /** x(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;Landroid/widget/CompoundButton;Z)V */
    public static void x(Object arg1, Object arg2, int arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.K(arg1, arg2, arg3);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;Landroid/widget/CompoundButton;Z)V */
    public static void y(Object arg1, Object arg2, int arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.N(arg1, arg2, arg3);
        return;
    }

    /** z(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;Landroid/view/View;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.I(arg1, arg2);
        return;
    }

    /** F()Lz/e; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.EulaScreen;
        return o0;
    }

    /** H(Landroid/view/View;)Landroid/widget/Button; */
    public static Object H(Object self, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.e.f.F1;
        view = ((api.android.view.View) view).findViewById(i0);
        view = bridge.Runtime.cast(view, api.android.widget.Button.class);
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).getVm();
        i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getPrivacyPolicy();
        ((api.android.view.View) view).setEnabled(i0);
        o0 = api.U1.u.$allocate();
        ((api.U1.u) o0).$init(self);
        ((api.android.view.View) view).setOnClickListener(o0);
        return view;
    }

    /** J(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI; */
    public static Object J(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.C2;
                    view = ((api.android.view.View) view).findViewById(i0);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
                    o0 = ((api.android.view.View) view).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = api.e.l.Bg;
                    o2 = "showDialog";
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i4 = 1;
                    o3 = api.java.util.Arrays.copyOf(o3, i4);
                    o0 = ((api.android.content.Context) o0).getString(i1, o3);
                    i1 = 63;
                    o0 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i1);
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setMiddleTitle2(o0);
                    o0 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(view);
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$d) o1).$init(self, view);
                    o1 = api.e7.Tuples$t.a(o2, o1);
                    o1 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o1};
                    ((api.j5.CustomizableLinkMovementMethod) o0).$init(view, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setMiddleTitleMovementMethod(o0);
                    i0 = api.e.l.Cg;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setCompoundButtonTalkback(i0);
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).getVm();
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getCrashReporting();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setChecked(i0);
                    o0 = api.U1.t.$allocate();
                    ((api.U1.t) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setOnCheckedChangeListener(o0);
                    return view;
            }
        }
    }

    /** L(Landroid/view/View;Landroid/widget/Button;Z)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI; */
    public static Object L(Object self, Object view, Object continueButton, int navigatedFromGeneralSettings) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.y3;
                    view = ((api.android.view.View) view).findViewById(i0);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).getVm();
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getPrivacyPolicy();
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$e) o1).$init(continueButton, self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).t(i0, o1);
                    if (navigatedFromGeneralSettings == 0) { block = 2; continue; }
                case 1:
                    continueButton = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).getVm();
                    iA2 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) continueButton).getPrivacyPolicy();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setChecked(iA2);
                case 2:
                    continueButton = ((api.android.view.View) view).getContext();
                    oA3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(continueButton, oA3);
                    navigatedFromGeneralSettings = api.e.l.Dg;
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).getVm();
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getEulaLink();
                    o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).getVm();
                    o1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o1).getPrivacyPolicyLink();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    if (navigatedFromGeneralSettings != 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    continueButton = null;
                    block = 5; continue;
                case 4:
                    i1 = 2;
                    o0 = api.java.util.Arrays.copyOf(o0, i1);
                    continueButton = ((api.android.content.Context) continueButton).getString(navigatedFromGeneralSettings, o0);
                    navigatedFromGeneralSettings = 63;
                    continueButton = api.androidx.core.text.HtmlCompat.fromHtml(continueButton, navigatedFromGeneralSettings);
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setMiddleTitle2(continueButton);
                    continueButton = api.j5.CustomizableLinkMovementMethod.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(view);
                    navigatedFromGeneralSettings = 0;
                    oA3 = null;
                    oA3 = new api.e7.Tuples$n[navigatedFromGeneralSettings];
                    ((api.j5.CustomizableLinkMovementMethod) continueButton).$init(view, oA3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setMiddleTitleMovementMethod(continueButton);
                    iA2 = api.e.l.Eg;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setCompoundButtonTalkback(iA2);
                    return view;
            }
        }
    }

    /** M(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI; */
    public static Object M(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.r9;
                    view = ((api.android.view.View) view).findViewById(i0);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
                    o0 = ((api.android.view.View) view).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = api.e.l.Fg;
                    o2 = "showDialog";
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i4 = 1;
                    o3 = api.java.util.Arrays.copyOf(o3, i4);
                    o0 = ((api.android.content.Context) o0).getString(i1, o3);
                    i1 = 63;
                    o0 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i1);
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setMiddleTitle2(o0);
                    o0 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(view);
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$f) o1).$init(self, view);
                    o1 = api.e7.Tuples$t.a(o2, o1);
                    o1 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o1};
                    ((api.j5.CustomizableLinkMovementMethod) o0).$init(view, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setMiddleTitleMovementMethod(o0);
                    i0 = api.e.l.Gg;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setCompoundButtonTalkback(i0);
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).getVm();
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getTechnicalAndInteractionData();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setChecked(i0);
                    o0 = api.U1.s.$allocate();
                    ((api.U1.s) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view).setOnCheckedChangeListener(o0);
                    return view;
            }
        }
    }

    /** O(Landroid/view/View;)V */
    public static void O(Object self, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$g) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Crash reports";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** P(Landroid/view/View;)V */
    public static void P(Object self, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$h) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Technical and interaction data";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).F();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.k1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).H(view);
        api.kotlin.jvm.internal.Intrinsics.d(savedInstanceState);
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).getVm();
        i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getNavigatedFromGeneralSettings();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).L(view, savedInstanceState, i0);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).J(view);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).M(view);
        iA2 = api.e.f.u7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).progress = savedInstanceState;
        iA2 = api.e.f.w2;
        view = ((api.android.view.View) view).findViewById(iA2);
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        iA2 = 0;
        savedInstanceState = null;
        savedInstanceState = new api.android.view.View[iA2];
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.W4.ShadowExtensions$o.f(view, savedInstanceState, o0, i1, o0);
        view = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) self).getVm();
        view = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) view).getWelcomeLiveData();
        savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) o0).$init(self);
        o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$b) o1).$init(o0);
        ((api.g5.RealTimeLiveData) view).observe(savedInstanceState, o1);
        return;
    }
}
