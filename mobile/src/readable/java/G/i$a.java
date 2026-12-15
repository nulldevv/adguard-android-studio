package g;

import com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI;

/** NetworkTypeForUIExtensions.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class i$a {
    private i$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[NetworkTypeForUI.values().length];

        try {
            caseByOrdinal[NetworkTypeForUI.Any.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[NetworkTypeForUI.Cellular.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[NetworkTypeForUI.WiFi.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
