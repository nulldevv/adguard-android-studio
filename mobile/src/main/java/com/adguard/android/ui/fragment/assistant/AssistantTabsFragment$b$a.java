package com.adguard.android.ui.fragment.assistant;

import com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode;

/** AssistantTabsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class AssistantTabsFragment$b$a {
    private AssistantTabsFragment$b$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[AssistantTabsFragment$Mode.values().length];

        try {
            caseByOrdinal[AssistantTabsFragment$Mode.App.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[AssistantTabsFragment$Mode.Website.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
