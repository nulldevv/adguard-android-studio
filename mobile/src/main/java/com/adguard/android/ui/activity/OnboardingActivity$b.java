package com.adguard.android.ui.activity;

import com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy;

/** OnboardingActivity.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class OnboardingActivity$b {
    private OnboardingActivity$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[OnboardingDisplayStrategy.values().length];

        try {
            caseByOrdinal[OnboardingDisplayStrategy.Base.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[OnboardingDisplayStrategy.Additional.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[OnboardingDisplayStrategy.Full.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
