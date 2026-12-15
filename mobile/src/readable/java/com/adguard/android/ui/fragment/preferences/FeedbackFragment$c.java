package com.adguard.android.ui.fragment.preferences;

import com.adguard.android.management.SupportManager$FeedbackType;

/** FeedbackFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class FeedbackFragment$c {
    private FeedbackFragment$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[SupportManager$FeedbackType.values().length];

        try {
            caseByOrdinal[SupportManager$FeedbackType.FeatureRequest.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[SupportManager$FeedbackType.BugReport.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
