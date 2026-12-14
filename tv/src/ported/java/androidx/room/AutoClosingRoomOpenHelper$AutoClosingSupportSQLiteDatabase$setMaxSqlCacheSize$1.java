package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaxSqlCacheSize$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final int $cacheSize;

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaxSqlCacheSize$1(int value) {
        super(1);
        this.$cacheSize = value;
    }

    public final Object invoke(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        int value = this.$cacheSize;
        db.setMaxSqlCacheSize(value);
        return null;
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        return this.invoke(supportSQLiteDatabase);
    }
}
