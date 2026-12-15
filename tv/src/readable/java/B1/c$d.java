package b1;

import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;

/** SimplifiedConnectionsStatisticsReducer.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c$d {
    private c$d() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[NetworkType.values().length];

        try {
            caseByOrdinal[NetworkType.Cellular.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[NetworkType.WiFi.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[NetworkType.Any.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[NetworkType.None.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
