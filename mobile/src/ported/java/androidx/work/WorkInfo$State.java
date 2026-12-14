package androidx.work;

/** WorkInfo.kt */
public enum WorkInfo$State {
    ENQUEUED,
    RUNNING,
    SUCCEEDED,
    FAILED,
    BLOCKED,
    CANCELLED;

    public final boolean isFinished() {
        androidx.work.WorkInfo$State state = androidx.work.WorkInfo$State.SUCCEEDED;
        if (this == state) {
            return true;
        }
        androidx.work.WorkInfo$State state2 = androidx.work.WorkInfo$State.FAILED;
        if (this == state2) {
            return true;
        }
        androidx.work.WorkInfo$State state3 = androidx.work.WorkInfo$State.CANCELLED;
        if (this != state3) {
            return false;
        }
        return true;
    }
}
