package L2;

import com.adguard.kit.integration.WorkState;

/** AutomaticDnsViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$k$a {
    private a$k$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[WorkState.values().length];

        try {
            caseByOrdinal[WorkState.CollectiveWork.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = caseByOrdinal;
    }
}
