package D2;

import com.adguard.android.storage.Theme;

/** MobileThemeResolver.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$a {
    private e$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[Theme.values().length];

        try {
            caseByOrdinal[Theme.System.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Theme.SystemDynamic.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Theme.Light.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Theme.Dark.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
