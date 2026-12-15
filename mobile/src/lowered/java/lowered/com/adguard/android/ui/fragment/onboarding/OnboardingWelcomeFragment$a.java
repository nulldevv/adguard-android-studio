package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingWelcomeFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) */
public final class OnboardingWelcomeFragment$a {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.B(o0);
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getTechnicalAndInteractionData();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.B(o0);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(o0, o1, o3, i2, o3);
                case 4:
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$b) arg1).c();
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$b) arg1).b();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    i0 = api.e.f.f0;
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) o2).F();
                    o1 = api.x3.BundleExtensions.i(o1, o2);
                    api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.C(arg1, i0, o1);
                    block = 14; continue;
                case 7:
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$b) arg1).a();
                    if (i0 != 0) { block = 10; continue; }
                case 8:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidROrNewer();
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    i0 = api.e.f.d0;
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) o2).F();
                    o1 = api.x3.BundleExtensions.i(o1, o2);
                    api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.C(arg1, i0, o1);
                    block = 14; continue;
                case 10:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.B(o0);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getStrategy();
                    o1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Base;
                    if (o0 != o1) { block = 13; continue; }
                case 11:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.B(o0);
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).I();
                    o1 = api.g5.Navigation.a;
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    o2 = ((api.androidx.fragment.app.Fragment) o0).getActivity();
                    o4 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o4).$init();
                    o0 = "start_protection";
                    iA1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$b) arg1).c();
                    ((api.android.os.BaseBundle) o4).putBoolean(o0, iA1);
                    arg1 = api.e7.Unit.a;
                    i8 = 56;
                    i9 = 0;
                    o9 = null;
                    o3 = api.com.adguard.android.ui.activity.MainActivity.class;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.g5.Navigation.x(o1, o2, o3, o4, o5, o6, i7, i8, o9);
                    arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg1 == null) { block = 14; continue; }
                case 12:
                    ((api.android.app.Activity) arg1).finish();
                    block = 14; continue;
                case 13:
                    arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    i0 = api.e.f.e0;
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment) o2).F();
                    o1 = api.x3.BundleExtensions.i(o1, o2);
                    api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.C(arg1, i0, o1);
                case 14:
                    arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.B(arg1);
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).G();
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$b.class);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
