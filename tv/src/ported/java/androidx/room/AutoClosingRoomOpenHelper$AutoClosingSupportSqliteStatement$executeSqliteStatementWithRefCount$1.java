package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeSqliteStatementWithRefCount$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final kotlin.jvm.functions.Function1 $block;
    final androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement this$0;

    public AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeSqliteStatementWithRefCount$1(androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement autoClosingSupportSqliteStatement, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.this$0 = autoClosingSupportSqliteStatement;
        this.$block = function1;
    }

    public final Object invoke(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement autoClosingSupportSqliteStatement = this.this$0;
        String text = androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement.access$getSql$p(autoClosingSupportSqliteStatement);
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = db.compileStatement(text);
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement autoClosingSupportSqliteStatement2 = this.this$0;
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement.access$doBinds(autoClosingSupportSqliteStatement2, supportSQLiteStatement);
        kotlin.jvm.functions.Function1 function1 = this.$block;
        return function1.invoke((Object) supportSQLiteStatement);
    }

    public Object invoke(Object object) {
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = (androidx.sqlite.db.SupportSQLiteDatabase) object;
        return this.invoke(supportSQLiteDatabase);
    }
}
