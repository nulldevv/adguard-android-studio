package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pokeOpen$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pokeOpen$1 INSTANCE;

    static {
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pokeOpen$1 item = new androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pokeOpen$1();
        INSTANCE = item;
    }

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pokeOpen$1() {
        super(1);
    }

    public final Object invoke(androidx.sqlite.db.SupportSQLiteDatabase it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        return null;
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        return this.invoke(supportSQLiteDatabase);
    }
}
