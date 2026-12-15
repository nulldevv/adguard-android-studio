package I2;

import com.adguard.android.storage.UpdateChannel;

/** UpdateChannelViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c0$b {
    private c0$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[UpdateChannel.values().length];

        try {
            caseByOrdinal[UpdateChannel.Nightly.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[UpdateChannel.Beta.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[UpdateChannel.Release.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
