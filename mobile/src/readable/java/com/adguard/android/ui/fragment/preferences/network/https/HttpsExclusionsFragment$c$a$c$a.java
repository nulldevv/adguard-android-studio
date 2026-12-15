package com.adguard.android.ui.fragment.preferences.network.https;

import com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c;

/** HttpsExclusionsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class HttpsExclusionsFragment$c$a$c$a {
    private HttpsExclusionsFragment$c$a$c$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[ConstructHybridCheckBox$c.values().length];

        try {
            caseByOrdinal[ConstructHybridCheckBox$c.Unchecked.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[ConstructHybridCheckBox$c.Indeterminate.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[ConstructHybridCheckBox$c.Checked.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
