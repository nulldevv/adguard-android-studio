package androidx.room;

/** InvalidationTracker.kt */
public final class InvalidationTracker$Companion {
    private InvalidationTracker$Companion() {}

    public InvalidationTracker$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public static void getRESET_UPDATED_TABLES_SQL$room_runtime_release$annotations() {

    }

    public static void getSELECT_UPDATED_TABLES_SQL$room_runtime_release$annotations() {

    }

    public final void beginTransactionInternal$room_runtime_release(androidx.sqlite.db.SupportSQLiteDatabase database) {
        kotlin.jvm.internal.p.f((Object) database, "database");
        boolean flag = database.isWriteAheadLoggingEnabled();
        if (!flag) {
            database.beginTransaction();
            return;
        }
        database.beginTransactionNonExclusive();
    }

    public final String getTriggerName$room_runtime_release(String tableName, String triggerType) {
        kotlin.jvm.internal.p.f((Object) tableName, "tableName");
        kotlin.jvm.internal.p.f((Object) triggerType, "triggerType");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("`room_table_modification_trigger_");
        stringBuilder.append(tableName);
        stringBuilder.append((char) 95);
        stringBuilder.append(triggerType);
        stringBuilder.append((char) 96);
        return stringBuilder.toString();
    }
}
