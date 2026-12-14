package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForLong$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForLong$1 INSTANCE;

    static {
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForLong$1 item = new androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForLong$1();
        INSTANCE = item;
    }

    public AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForLong$1() {
        super(1);
    }

    public final Long invoke(androidx.sqlite.db.SupportSQLiteStatement obj) {
        kotlin.jvm.internal.p.g((Object) obj, "obj");
        long value = obj.simpleQueryForLong();
        return Long.valueOf(value);
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = (androidx.sqlite.db.SupportSQLiteStatement) object;
        Long item = this.invoke(supportSQLiteStatement);
        return item;
    }
}
