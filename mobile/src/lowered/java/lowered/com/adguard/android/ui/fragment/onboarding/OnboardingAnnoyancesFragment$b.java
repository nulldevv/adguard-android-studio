package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingAnnoyancesFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b) */
public final class OnboardingAnnoyancesFragment$b {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$a;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i7 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$config";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.U1.AnimationOnboardingFragment) arg1).getSharedVm();
                    o1 = api.z.EventName.EnableAnnoyanceBlockingClick;
                    o2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) arg1).P();
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$a) arg2).b();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.U1.AnimationOnboardingFragment) arg1).getSharedVm();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).C();
                    block = 3; continue;
                case 2:
                    o1 = api.C5.WeakHolder.$allocate();
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    ((api.C5.WeakHolder) o1).$init(o0);
                    o2 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$a) arg2).b();
                    o3 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$a) arg2).a();
                    o4 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment.M(arg1);
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    o6 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$a) o6).$init(arg1);
                    o8 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$b) o8).$init(arg1);
                    i9 = 64;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = arg1;
                    o5 = arg3;
                    api.u2.RelatedToAnnoyanceFiltersConsentExtensions$g.f(o0, o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                case 3:
                    return;
            }
        }
    }

    /** b(Lcom/adguard/android/ui/viewmodel/onboarding/a$a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "config";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b) self).e;
                    o0 = ((api.U1.AnimationOnboardingFragment) o0).getPositiveButton();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b) self).e;
                    o2 = api.U1.c.$allocate();
                    ((api.U1.c) o2).$init(o1, arg1);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                case 2:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$a.class);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
