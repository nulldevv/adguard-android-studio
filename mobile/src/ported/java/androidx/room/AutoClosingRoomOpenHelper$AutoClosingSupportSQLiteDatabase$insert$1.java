package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$insert$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final int $conflictAlgorithm;
    final String $table;
    final android.content.ContentValues $values;

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$insert$1(String text, int value, android.content.ContentValues contentValues) {
        super(1);
        this.$table = text;
        this.$conflictAlgorithm = value;
        this.$values = contentValues;
    }

    public final Long invoke(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.g((Object) db, "db");
        String text = this.$table;
        int value = this.$conflictAlgorithm;
        android.content.ContentValues contentValues = this.$values;
        long value2 = db.insert(text, value, contentValues);
        return Long.valueOf(value2);
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        Long item = this.invoke(supportSQLiteDatabase);
        return item;
    }
}
