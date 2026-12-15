package lowered.U1;

/** AnimationOnboardingFragment.kt (U1.a) */
public final class AnimationOnboardingFragment {
    public int fragmentLayoutId;
    /** Le7/g; */
    public Object sharedVm;
    /** Landroid/widget/Button; */
    public Object negativeButton;
    /** Landroid/widget/Button; */
    public Object positiveButton;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object positiveButtonPreloader;
    /** Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView; */
    public Object animationView;

    /** <init>(I)V */
    public static void initialize(Object self, int fragmentLayoutId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        ((api.U1.AnimationOnboardingFragment) self).fragmentLayoutId = fragmentLayoutId;
        oA1 = api.U1.FragmentExtensions$c.$allocate();
        i0 = 0;
        o0 = null;
        ((api.U1.FragmentExtensions$c) oA1).$init(o0);
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = api.U1.FragmentViewModelLazy$d.$allocate();
        ((api.U1.FragmentViewModelLazy$d) o2).$init(self);
        o3 = api.U1.FragmentViewModelLazy$e.$allocate();
        ((api.U1.FragmentViewModelLazy$e) o3).$init(o0, self);
        oA1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o1, o2, o3, oA1);
        ((api.U1.AnimationOnboardingFragment) self).sharedVm = oA1;
        return;
    }

    /** B(LU1/a;)Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.U1.AnimationOnboardingFragment) arg1).animationView;
        return arg1;
    }

    /** C(LU1/a;Z)V */
    public static void C(Object arg1, int arg2) throws Throwable {
        ((api.U1.AnimationOnboardingFragment) arg1).K(arg2);
        return;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o1).A(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o1).I();
                    o2 = api.g5.Navigation.a;
                    o3 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    o5 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o5).$init();
                    o1 = "start_protection";
                    ((api.android.os.BaseBundle) o5).putBoolean(o1, i0);
                    o0 = api.e7.Unit.a;
                    i9 = 56;
                    i10 = 0;
                    o10 = null;
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    api.g5.Navigation.x(o2, o3, o4, o5, o6, o7, i8, i9, o10);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.app.Activity) o0).finish();
                case 5:
                    return;
            }
        }
    }

    /** E()Landroid/widget/Button; */
    public static Object getNegativeButton(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U1.AnimationOnboardingFragment) self).negativeButton;
        return o0;
    }

    /** F()Landroid/widget/Button; */
    public static Object getPositiveButton(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U1.AnimationOnboardingFragment) self).positiveButton;
        return o0;
    }

    /** G()Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object getPositiveButtonPreloader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U1.AnimationOnboardingFragment) self).positiveButtonPreloader;
        return o0;
    }

    /** H()Lcom/adguard/android/ui/viewmodel/onboarding/a; */
    public static Object getSharedVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U1.AnimationOnboardingFragment) self).sharedVm;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel.class);
        return o0;
    }

    /** I(Lt7/a;)V */
    public static void I(Object self, Object payload) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "payload";
                    api.kotlin.jvm.internal.Intrinsics.g(payload, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.U1.AnimationOnboardingFragment) self).K(i0);
                    o0 = api.U1.AnimationOnboardingFragment$b.$allocate();
                    ((api.U1.AnimationOnboardingFragment$b) o0).$init(self, payload);
                    payload = ((api.U1.AnimationOnboardingFragment) self).animationView;
                    if (payload == null) { block = 7; continue; }
                case 1:
                    if (payload == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) payload).getAnimationCase();
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    i1 = (o1 instanceof api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a ? 1 : 0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.t7.Functions$a) o0).invoke();
                    block = 8; continue;
                case 6:
                    o1 = api.U1.AnimationOnboardingFragment$a.$allocate();
                    ((api.U1.AnimationOnboardingFragment$a) o1).$init(self, o0);
                    ((api.com.airbnb.lottie.LottieAnimationView) payload).g(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) payload).O();
                    block = 8; continue;
                case 7:
                    ((api.t7.Functions$a) o0).invoke();
                case 8:
                    return;
            }
        }
    }

    /** J(I)V */
    public static void J(Object self, int animationId) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U1.AnimationOnboardingFragment) self).animationView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o0).setAnimation(animationId);
                case 4:
                    oA1 = ((api.U1.AnimationOnboardingFragment) self).animationView;
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) oA1).H();
                case 6:
                    return;
            }
        }
    }

    /** K(Z)V */
    public static void K(Object self, int clickable) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U1.AnimationOnboardingFragment) self).positiveButton;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setClickable(clickable);
                case 3:
                    o0 = ((api.U1.AnimationOnboardingFragment) self).negativeButton;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.android.view.View) o0).setClickable(clickable);
                case 6:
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
        iA3 = ((api.U1.AnimationOnboardingFragment) self).fragmentLayoutId;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.F1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
        ((api.U1.AnimationOnboardingFragment) self).positiveButton = savedInstanceState;
        iA2 = api.e.f.D1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
        ((api.U1.AnimationOnboardingFragment) self).negativeButton = savedInstanceState;
        iA2 = api.e.f.v7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.U1.AnimationOnboardingFragment) self).positiveButtonPreloader = savedInstanceState;
        iA2 = api.e.f.b7;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.class);
        ((api.U1.AnimationOnboardingFragment) self).animationView = view;
        return;
    }
}
