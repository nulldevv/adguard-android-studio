package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$execSQL$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final Object[] $bindArgs;
    final String $sql;

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$execSQL$2(String text, Object[] array) {
        super(1);
        this.$sql = text;
        this.$bindArgs = array;
    }

    public final Object invoke(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        String text = this.$sql;
        Object[] array = this.$bindArgs;
        db.execSQL(text, array);
        return null;
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        return this.invoke(supportSQLiteDatabase);
    }
}
