package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeUpdateDelete$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeUpdateDelete$1 INSTANCE;

    static {
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeUpdateDelete$1 item = new androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeUpdateDelete$1();
        INSTANCE = item;
    }

    public AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeUpdateDelete$1() {
        super(1);
    }

    public final Integer invoke(androidx.sqlite.db.SupportSQLiteStatement obj) {
        kotlin.jvm.internal.p.f((Object) obj, "obj");
        int value = obj.executeUpdateDelete();
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = (androidx.sqlite.db.SupportSQLiteStatement) object;
        Integer integer = this.invoke(supportSQLiteStatement);
        return integer;
    }
}
