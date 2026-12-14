package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final long $numBytes;

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$2(long value) {
        super(1);
        this.$numBytes = value;
    }

    public final Object invoke(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.g((Object) db, "db");
        long value = this.$numBytes;
        db.setPageSize(value);
        return null;
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        return this.invoke(supportSQLiteDatabase);
    }
}
