package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingHttpsFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment) */
public final class OnboardingHttpsFragment {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment$a; */
    public static Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.g.e1;
        ((api.U1.AnimationOnboardingFragment) self).$init(i0);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment.O(arg1, arg2);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;Landroid/view/View;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment.P(arg1, arg2);
        return;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$b) o0).$init(self);
        ((api.U1.AnimationOnboardingFragment) self).I(o0);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;Landroid/view/View;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = api.g5.Navigation.a;
        o0 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.class;
        i1 = 148;
        ((api.g5.Navigation) arg2).y(arg1, o0, i1);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;Landroid/view/View;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment) arg1).N();
        return;
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(requestCode, resultCode, data);
                    resultCode = 148;
                    if (requestCode != resultCode) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment) self).N();
                case 2:
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.k.b;
        ((api.U1.AnimationOnboardingFragment) self).J(i0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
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
                    savedInstanceState = api.U1.d.$allocate();
                    ((api.U1.d) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 2:
                    view = ((api.U1.AnimationOnboardingFragment) self).getNegativeButton();
                    if (view == null) { block = 4; continue; }
                case 3:
                    savedInstanceState = api.U1.e.$allocate();
                    ((api.U1.e) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 4:
                    return;
            }
        }
    }
}
