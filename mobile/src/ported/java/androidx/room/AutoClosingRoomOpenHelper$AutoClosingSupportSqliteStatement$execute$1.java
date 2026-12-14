package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1 INSTANCE;

    static {
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1 item = new androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1();
        INSTANCE = item;
    }

    public AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1() {
        super(1);
    }

    public final Object invoke(androidx.sqlite.db.SupportSQLiteStatement statement) {
        kotlin.jvm.internal.p.g((Object) statement, "statement");
        statement.execute();
        return null;
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = (androidx.sqlite.db.SupportSQLiteStatement) object;
        return this.invoke(supportSQLiteStatement);
    }
}
