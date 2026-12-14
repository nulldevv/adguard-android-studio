package androidx.work.impl.model;

/** WorkTypeConverters.kt */
final class WorkTypeConverters$NetworkTypeIds {
    public static final int CONNECTED = 1;
    public static final androidx.work.impl.model.WorkTypeConverters$NetworkTypeIds INSTANCE;
    public static final int METERED = 4;
    public static final int NOT_REQUIRED = 0;
    public static final int NOT_ROAMING = 3;
    public static final int TEMPORARILY_UNMETERED = 5;
    public static final int UNMETERED = 2;

    static {
        androidx.work.impl.model.WorkTypeConverters$NetworkTypeIds networkTypeIds = new androidx.work.impl.model.WorkTypeConverters$NetworkTypeIds();
        INSTANCE = networkTypeIds;
    }

    private WorkTypeConverters$NetworkTypeIds() {}
}
