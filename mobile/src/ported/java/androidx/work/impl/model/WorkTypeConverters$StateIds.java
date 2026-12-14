package androidx.work.impl.model;

/** WorkTypeConverters.kt */
public final class WorkTypeConverters$StateIds {
    public static final int BLOCKED = 4;
    public static final int CANCELLED = 5;
    public static final String COMPLETED_STATES = "(2, 3, 5)";
    public static final int ENQUEUED = 0;
    public static final int FAILED = 3;
    public static final androidx.work.impl.model.WorkTypeConverters$StateIds INSTANCE;
    public static final int RUNNING = 1;
    public static final int SUCCEEDED = 2;

    static {
        androidx.work.impl.model.WorkTypeConverters$StateIds stateIds = new androidx.work.impl.model.WorkTypeConverters$StateIds();
        INSTANCE = stateIds;
    }

    private WorkTypeConverters$StateIds() {}
}
