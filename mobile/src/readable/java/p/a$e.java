package p;

import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;

/** BatteryManager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$e {
    private a$e() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[NetworkType.values().length];

        try {
            caseByOrdinal[NetworkType.WiFi.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = caseByOrdinal;
    }
}
