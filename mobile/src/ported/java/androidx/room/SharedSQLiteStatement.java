package androidx.room;

/** SharedSQLiteStatement.kt */
public abstract class SharedSQLiteStatement {
    private final androidx.room.RoomDatabase database;
    private final java.util.concurrent.atomic.AtomicBoolean lock;
    private final e7.g stmt$delegate;

    public SharedSQLiteStatement(androidx.room.RoomDatabase database) {
        kotlin.jvm.internal.p.g((Object) database, "database");
        this.database = database;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.lock = atomicBoolean;
        androidx.room.SharedSQLiteStatement$stmt$2 item = new androidx.room.SharedSQLiteStatement$stmt$2(this);
        e7.g item2 = e7.h.b((t7.a) item);
        this.stmt$delegate = item2;
    }

    public static final androidx.sqlite.db.SupportSQLiteStatement access$createNewStatement(androidx.room.SharedSQLiteStatement sharedSQLiteStatement) {
        return sharedSQLiteStatement.createNewStatement();
    }

    private final androidx.sqlite.db.SupportSQLiteStatement createNewStatement() {
        String text = this.createQuery();
        androidx.room.RoomDatabase roomDatabase = this.database;
        return roomDatabase.compileStatement(text);
    }

    private final androidx.sqlite.db.SupportSQLiteStatement getStmt() {
        e7.g item = this.stmt$delegate;
        Object object = item.getValue();
        return (androidx.sqlite.db.SupportSQLiteStatement) object;
    }

    private final androidx.sqlite.db.SupportSQLiteStatement getStmt(boolean flag) {
        if (!flag) {
            return this.createNewStatement();
        }
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = this.getStmt();
        return supportSQLiteStatement;
    }

    public androidx.sqlite.db.SupportSQLiteStatement acquire() {
        this.assertNotMainThread();
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.lock;
        boolean flag = atomicBoolean.compareAndSet(false, true);
        return this.getStmt(flag);
    }

    public void assertNotMainThread() {
        androidx.room.RoomDatabase roomDatabase = this.database;
        roomDatabase.assertNotMainThread();
    }

    public abstract String createQuery();

    public void release(androidx.sqlite.db.SupportSQLiteStatement statement) {
        kotlin.jvm.internal.p.g((Object) statement, "statement");
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = this.getStmt();
        if (statement != supportSQLiteStatement) {
            return;
        }
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.lock;
        atomicBoolean.set(false);
    }
}
