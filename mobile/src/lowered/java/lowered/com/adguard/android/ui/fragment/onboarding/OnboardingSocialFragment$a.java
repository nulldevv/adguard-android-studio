package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingSocialFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingSocialFragment$a) */
public final class OnboardingSocialFragment$a {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingSocialFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSocialFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSocialFragment$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSocialFragment$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSocialFragment$a) self).e;
        i1 = api.e.f.a0;
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSocialFragment$a) self).e;
        o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSocialFragment) o3).O();
        o2 = api.x3.BundleExtensions.i(o2, o3);
        api.com.adguard.android.ui.fragment.onboarding.OnboardingSocialFragment.N(o0, i1, o2);
        return;
    }
}
