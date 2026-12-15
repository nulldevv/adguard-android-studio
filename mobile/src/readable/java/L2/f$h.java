package L2;

import com.adguard.kit.integration.WorkState;

/** DnsServersViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class f$h {
    private f$h() {}

    public static final int[] a;

    static {
        int[] indices = new int[WorkState.values().length];

        try {
            indices[WorkState.CollectiveWork.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = indices;
    }
}
