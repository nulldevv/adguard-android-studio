package com.adguard.android.ui.fragment.preferences;

import com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d;

/** ExtensionsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class ExtensionsFragment$w$a$b$a$a {
    private ExtensionsFragment$w$a$b$a$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[ExtensionsFragment$d.values().length];

        try {
            caseByOrdinal[ExtensionsFragment$d.Import.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[ExtensionsFragment$d.Userscript.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[ExtensionsFragment$d.Userstyle.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
