package T0;

import com.adguard.android.storage.FilterSecureDnsType;

/** ProtectionManager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class g$s0$a {
    private g$s0$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[FilterSecureDnsType.values().length];

        try {
            caseByOrdinal[FilterSecureDnsType.FilterOnTheFly.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[FilterSecureDnsType.RedirectToDnsProxy.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
