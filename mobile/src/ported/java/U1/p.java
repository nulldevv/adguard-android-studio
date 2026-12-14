package U1;

/** R8$$SyntheticClass */
public final class p implements Runnable {
    public final com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment e;
    public final androidx.fragment.app.FragmentActivity i;

    public p(com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment onboardingVpnFragment, androidx.fragment.app.FragmentActivity fragmentActivity) {
        this.e = onboardingVpnFragment;
        this.i = fragmentActivity;
    }

    public final void run() {
        com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment onboardingVpnFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.M(onboardingVpnFragment, fragmentActivity);
    }
}
