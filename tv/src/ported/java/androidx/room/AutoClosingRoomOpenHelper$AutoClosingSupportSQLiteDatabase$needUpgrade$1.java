package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$needUpgrade$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final int $newVersion;

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$needUpgrade$1(int value) {
        super(1);
        this.$newVersion = value;
    }

    public final Boolean invoke(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        int value = this.$newVersion;
        boolean flag = db.needUpgrade(value);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        Boolean item = this.invoke(supportSQLiteDatabase);
        return item;
    }
}
