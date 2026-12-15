package M;

import Q.d;

/** TimelinePointIdentificationAssistantImpl.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class h$b {
    private h$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[d.values().length];

        try {
            caseByOrdinal[d.Json.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[d.Zip.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
