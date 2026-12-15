package C2;

import z1.p;

/** LocaleSwitchAssistant.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c$d {
    private c$d() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[p.values().length];

        try {
            caseByOrdinal[p.LanguageCode.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = caseByOrdinal;
    }
}
