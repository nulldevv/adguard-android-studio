package androidx.room;

/** SharedSQLiteStatement.kt */
final class SharedSQLiteStatement$stmt$2 extends kotlin.jvm.internal.r implements B6.a {
    final androidx.room.SharedSQLiteStatement this$0;

    public SharedSQLiteStatement$stmt$2(androidx.room.SharedSQLiteStatement sharedSQLiteStatement) {
        super(0);
        this.this$0 = sharedSQLiteStatement;
    }

    public final androidx.sqlite.db.SupportSQLiteStatement invokeTyped() {
        androidx.room.SharedSQLiteStatement sharedSQLiteStatement = this.this$0;
        return androidx.room.SharedSQLiteStatement.access$createNewStatement(sharedSQLiteStatement);
    }

    public Object invoke() {
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = this.invokeTyped();
        return supportSQLiteStatement;
    }
}
