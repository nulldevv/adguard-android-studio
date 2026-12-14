package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForString$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForString$1 INSTANCE;

    static {
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForString$1 item = new androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForString$1();
        INSTANCE = item;
    }

    public AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForString$1() {
        super(1);
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = (androidx.sqlite.db.SupportSQLiteStatement) object;
        String text = this.invoke(supportSQLiteStatement);
        return text;
    }

    public final String invoke(androidx.sqlite.db.SupportSQLiteStatement obj) {
        kotlin.jvm.internal.p.f((Object) obj, "obj");
        return obj.simpleQueryForString();
    }
}
