package I2;

import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;

/** ConnectivityManager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$d$a {
    private e$d$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[NetworkType.values().length];

        try {
            caseByOrdinal[NetworkType.None.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[NetworkType.Cellular.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[NetworkType.Any.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[NetworkType.WiFi.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
