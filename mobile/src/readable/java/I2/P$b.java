package I2;

import com.adguard.android.model.filter.FilterGroup;

/** PreferencesViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class P$b {
    private P$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[FilterGroup.values().length];

        try {
            caseByOrdinal[FilterGroup.Custom.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = caseByOrdinal;
    }
}
