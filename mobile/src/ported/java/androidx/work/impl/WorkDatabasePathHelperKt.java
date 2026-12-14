package androidx.work.impl;

/** WorkDatabasePathHelper.kt */
public final class WorkDatabasePathHelperKt {
    private static final String[] DATABASE_EXTRA_FILES;
    private static final String TAG;
    public static final String WORK_DATABASE_NAME = "androidx.work.workdb";

    private WorkDatabasePathHelperKt() {}

    static {
        String text = androidx.work.Logger.tagWithPrefix("WrkDbPathHelper");
        kotlin.jvm.internal.p.f((Object) text, "tagWithPrefix(\"WrkDbPathHelper\")");
        TAG = text;
        String[] array = new String[] {"-journal", "-shm", "-wal"};
        DATABASE_EXTRA_FILES = array;
    }

    public static final String[] access$getDATABASE_EXTRA_FILES$p() {
        return androidx.work.impl.WorkDatabasePathHelperKt.DATABASE_EXTRA_FILES;
    }

    public static final String access$getTAG$p() {
        return androidx.work.impl.WorkDatabasePathHelperKt.TAG;
    }
}
