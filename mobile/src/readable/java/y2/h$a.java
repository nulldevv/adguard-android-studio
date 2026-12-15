package y2;

/** MobileDeepLinkHandler.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class h$a {
    private h$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[y2.a.values().length];

        try {
            caseByOrdinal[y2.a.License.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[y2.a.Promo.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
