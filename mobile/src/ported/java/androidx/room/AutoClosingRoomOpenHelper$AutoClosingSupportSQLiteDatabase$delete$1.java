package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$delete$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final String $table;
    final Object[] $whereArgs;
    final String $whereClause;

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$delete$1(String text, String text2, Object[] array) {
        super(1);
        this.$table = text;
        this.$whereClause = text2;
        this.$whereArgs = array;
    }

    public final Integer invoke(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.g((Object) db, "db");
        String text = this.$table;
        String text2 = this.$whereClause;
        Object[] array = this.$whereArgs;
        int value = db.delete(text, text2, array);
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        Integer integer = this.invoke(supportSQLiteDatabase);
        return integer;
    }
}
