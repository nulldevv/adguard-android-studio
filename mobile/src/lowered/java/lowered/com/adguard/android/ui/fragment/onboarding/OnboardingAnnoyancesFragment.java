package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingAnnoyancesFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) */
public final class OnboardingAnnoyancesFragment {
    /** Le7/g; */
    public Object localizationManager;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.e.g.d1;
        ((api.U1.AnimationOnboardingFragment) self).$init(i0);
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) self).localizationManager = o0;
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment.R(arg1, arg2);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)Lp0/a; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) arg1).getLocalizationManager();
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;ILandroid/os/Bundle;)V */
    public static void N(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Z)V */
    public static void O(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) arg1).S(arg2);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.U1.AnimationOnboardingFragment) arg1).getSharedVm();
        o0 = api.z.EventName.SkipAnnoyanceBlockingClick;
        o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) arg1).P();
        ((api.M5.TelemetryViewModel) arg2).a(o0, o1);
        iA1 = 0;
        arg2 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) arg1).S(iA1);
        return;
    }

    /** P()Lz/e; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.TuneAppAnnoyanceBlockingScreen;
        return o0;
    }

    /** Q()Lp0/a; */
    public static Object getLocalizationManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) self).localizationManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p0.LocalizationManager.class);
        return o0;
    }

    /** S(Z)V */
    public static void S(Object self, int blockAnnoyances) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).setBlockAnnoyances(blockAnnoyances);
        oA1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$d) oA1).$init(self);
        ((api.U1.AnimationOnboardingFragment) self).I(oA1);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) self).P();
        return o0;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.k.a;
        ((api.U1.AnimationOnboardingFragment) self).J(i0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.U1.AnimationOnboardingFragment) self).onViewCreated(view, savedInstanceState);
                    view = ((api.U1.AnimationOnboardingFragment) self).getNegativeButton();
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = api.U1.b.$allocate();
                    ((api.U1.b) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 2:
                    view = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) view).B();
                    view = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    view = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) view).getFunctionalityAvailableLiveData();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$a) o1).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$c) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) view).observe(savedInstanceState, o2);
                    view = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    view = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) view).getAnnoyancesLiveData();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b) o0).$init(self);
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$c) o1).$init(o0);
                    ((api.g5.RealTimeLiveData) view).observe(savedInstanceState, o1);
                    view = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, o0, iA2, o0);
                    return;
            }
        }
    }
}
