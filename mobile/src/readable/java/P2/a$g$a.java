package P2;

import com.adguard.android.ui.preferences.catalog.BlockingModeType;

/** LowLevelPreferencesBlockingModeViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$g$a {
    private a$g$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[BlockingModeType.values().length];

        try {
            caseByOrdinal[BlockingModeType.AdBlockRules.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[BlockingModeType.HostsRules.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
