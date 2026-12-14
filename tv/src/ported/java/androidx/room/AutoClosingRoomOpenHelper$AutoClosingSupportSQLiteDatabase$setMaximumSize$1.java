package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaximumSize$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final long $numBytes;

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaximumSize$1(long value) {
        super(1);
        this.$numBytes = value;
    }

    public final Long invoke(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        long value = this.$numBytes;
        long value2 = db.setMaximumSize(value);
        return Long.valueOf(value2);
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        Long item = this.invoke(supportSQLiteDatabase);
        return item;
    }
}
