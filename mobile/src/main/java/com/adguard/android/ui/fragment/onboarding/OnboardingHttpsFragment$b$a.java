package com.adguard.android.ui.fragment.onboarding;

import com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy;

/** OnboardingHttpsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class OnboardingHttpsFragment$b$a {
    private OnboardingHttpsFragment$b$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[OnboardingDisplayStrategy.values().length];

        try {
            caseByOrdinal[OnboardingDisplayStrategy.Full.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = caseByOrdinal;
    }
}
