package com.adguard.android.ui.fragment.onboarding;

import com.adguard.android.ui.viewmodel.onboarding.a$c;

/** OnboardingPrivacyFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class OnboardingPrivacyFragment$b {
    private OnboardingPrivacyFragment$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[a$c.values().length];

        try {
            caseByOrdinal[a$c.None.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[a$c.Standard.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[a$c.High.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
