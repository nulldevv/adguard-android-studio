package androidx.work.impl.model;

import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;

/** WorkTypeConverters.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 8, 0},
    xi = 48
)
public final class WorkTypeConverters$WhenMappings {
    private WorkTypeConverters$WhenMappings() {}

    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;
    public static final int[] $EnumSwitchMapping$3;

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
            caseByOrdinal[WorkInfo$State.FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[WorkInfo$State.BLOCKED.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[WorkInfo$State.CANCELLED.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        $EnumSwitchMapping$0 = caseByOrdinal;
        caseByOrdinal = new int[BackoffPolicy.values().length];

        try {
            caseByOrdinal[BackoffPolicy.EXPONENTIAL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[BackoffPolicy.LINEAR.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        $EnumSwitchMapping$1 = caseByOrdinal;
        caseByOrdinal = new int[NetworkType.values().length];

        try {
            caseByOrdinal[NetworkType.NOT_REQUIRED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[NetworkType.CONNECTED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[NetworkType.UNMETERED.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[NetworkType.NOT_ROAMING.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            caseByOrdinal[NetworkType.METERED.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        $EnumSwitchMapping$2 = caseByOrdinal;
        caseByOrdinal = new int[OutOfQuotaPolicy.values().length];

        try {
            caseByOrdinal[OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        try {
            caseByOrdinal[OutOfQuotaPolicy.DROP_WORK_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError15) {
        }

        $EnumSwitchMapping$3 = caseByOrdinal;
    }
}
