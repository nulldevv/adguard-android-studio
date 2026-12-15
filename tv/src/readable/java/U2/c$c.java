package U2;

import T2.j;

/** LegacyHttpRequestExecutor.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c$c {
    private c$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[j.values().length];

        try {
            caseByOrdinal[j.GET.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[j.POST.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
