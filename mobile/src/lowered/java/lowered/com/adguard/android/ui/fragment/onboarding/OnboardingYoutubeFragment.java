package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingYoutubeFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingYoutubeFragment) */
public final class OnboardingYoutubeFragment {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.g.l1;
        ((api.U1.AnimationOnboardingFragment) self).$init(i0);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingYoutubeFragment.O(arg1, arg2);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;ILandroid/os/Bundle;)V */
    public static void M(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;Landroid/view/View;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingYoutubeFragment) arg1).P();
        return;
    }

    /** N()Lz/e; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.TuneAppYoutubeAdBlockingScreen;
        return o0;
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingYoutubeFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingYoutubeFragment$a) o0).$init(self);
        ((api.U1.AnimationOnboardingFragment) self).I(o0);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingYoutubeFragment) self).N();
        return o0;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.k.q;
        ((api.U1.AnimationOnboardingFragment) self).J(i0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.U1.AnimationOnboardingFragment) self).onViewCreated(view, savedInstanceState);
                    view = ((api.U1.AnimationOnboardingFragment) self).getPositiveButton();
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = api.U1.x.$allocate();
                    ((api.U1.x) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 2:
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
