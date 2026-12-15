package n;

import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;

/** BatteryManager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$d {
    private a$d() {}

    public static final int[] a;

    static {
        int[] indices = new int[NetworkType.values().length];

        try {
            indices[NetworkType.WiFi.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = indices;
    }
}
