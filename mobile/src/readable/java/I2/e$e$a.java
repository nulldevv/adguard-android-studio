package I2;

import com.adguard.kit.integration.WorkState;

/** AdGuardVPNIntegrationViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$e$a {
    private e$e$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[WorkState.values().length];

        try {
            caseByOrdinal[WorkState.CollectiveWork.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[WorkState.OnlyAdGuardVpnWork.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
