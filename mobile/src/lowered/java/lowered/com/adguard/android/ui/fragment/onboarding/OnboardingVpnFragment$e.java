package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingVpnFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$e) */
public final class OnboardingVpnFragment$e {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.k;
                        o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$e) self).e;
                        o1 = ((api.androidx.fragment.app.Fragment) o1).getContext();
                        if (o1 != null) { block = 2; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        return;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$e) self).e;
                        o2 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.P(o2);
                        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a) o0).a(o1, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = caughtError;
                    i1 = (o0 instanceof api.V4.VpnNotPreparedException ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$e) self).e;
                    api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.O(o0);
                    return;
                case 6:
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.Q();
                    o2 = "Error while creating of VPN";
                    ((api.C3.Logger) o1).error(o2, o0);
                case 7:
                    return;
            }
        }
    }
}
