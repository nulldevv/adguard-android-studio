package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final int $version;

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$2(int value) {
        super(1);
        this.$version = value;
    }

    public final Object invoke(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.g((Object) db, "db");
        int value = this.$version;
        db.setVersion(value);
        return null;
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        return this.invoke(supportSQLiteDatabase);
    }
}
