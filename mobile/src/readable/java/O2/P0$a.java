package o2;

import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.UpdateChannel;

/** UpdatesSettingsCatalog.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class P0$a {
    private P0$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[UpdateChannel.values().length];

        try {
            caseByOrdinal[UpdateChannel.Release.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[UpdateChannel.Beta.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[UpdateChannel.Nightly.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[AutoUpdatePeriod.values().length];

        try {
            caseByOrdinal[AutoUpdatePeriod.Hour.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[AutoUpdatePeriod.ThreeHours.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[AutoUpdatePeriod.SixHours.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[AutoUpdatePeriod.TwelveHours.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[AutoUpdatePeriod.Day.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[AutoUpdatePeriod.TwoDays.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        b = caseByOrdinal;
    }
}
