package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$update$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final int $conflictAlgorithm;
    final String $table;
    final android.content.ContentValues $values;
    final Object[] $whereArgs;
    final String $whereClause;

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$update$1(String text, int value, android.content.ContentValues contentValues, String text2, Object[] array) {
        super(1);
        this.$table = text;
        this.$conflictAlgorithm = value;
        this.$values = contentValues;
        this.$whereClause = text2;
        this.$whereArgs = array;
    }

    public final Integer invoke(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.g((Object) db, "db");
        String text = this.$table;
        int value = this.$conflictAlgorithm;
        android.content.ContentValues contentValues = this.$values;
        String text2 = this.$whereClause;
        Object[] array = this.$whereArgs;
        int value2 = db.update(text, value, contentValues, text2, array);
        return Integer.valueOf(value2);
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        Integer integer = this.invoke(supportSQLiteDatabase);
        return integer;
    }
}
