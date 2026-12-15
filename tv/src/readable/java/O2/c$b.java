package O2;

import androidx.work.WorkInfo$State;

/** PeriodicJobManager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c$b {
    private c$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[WorkInfo$State.values().length];

        try {
            caseByOrdinal[WorkInfo$State.ENQUEUED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[WorkInfo$State.RUNNING.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[WorkInfo$State.SUCCEEDED.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[WorkInfo$State.BLOCKED.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[WorkInfo$State.FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[WorkInfo$State.CANCELLED.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        a = caseByOrdinal;
    }
}
