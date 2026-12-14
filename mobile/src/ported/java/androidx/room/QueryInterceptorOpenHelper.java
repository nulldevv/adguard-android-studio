package androidx.room;

/** QueryInterceptorOpenHelper.kt */
public final class QueryInterceptorOpenHelper implements androidx.sqlite.db.SupportSQLiteOpenHelper, androidx.room.DelegatingOpenHelper {
    private final androidx.sqlite.db.SupportSQLiteOpenHelper delegate;
    private final androidx.room.RoomDatabase$QueryCallback queryCallback;
    private final java.util.concurrent.Executor queryCallbackExecutor;

    public QueryInterceptorOpenHelper(androidx.sqlite.db.SupportSQLiteOpenHelper delegate, java.util.concurrent.Executor queryCallbackExecutor, androidx.room.RoomDatabase$QueryCallback queryCallback) {
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        kotlin.jvm.internal.p.g((Object) queryCallbackExecutor, "queryCallbackExecutor");
        kotlin.jvm.internal.p.g((Object) queryCallback, "queryCallback");
        this.delegate = delegate;
        this.queryCallbackExecutor = queryCallbackExecutor;
        this.queryCallback = queryCallback;
    }

    public void close() {
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.delegate;
        supportSQLiteOpenHelper.close();
    }

    public String getDatabaseName() {
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.delegate;
        return supportSQLiteOpenHelper.getDatabaseName();
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper getDelegate() {
        return this.delegate;
    }

    public androidx.sqlite.db.SupportSQLiteDatabase getReadableDatabase() {
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.getDelegate();
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = supportSQLiteOpenHelper.getReadableDatabase();
        java.util.concurrent.Executor executor = this.queryCallbackExecutor;
        androidx.room.RoomDatabase$QueryCallback queryCallback2 = this.queryCallback;
        androidx.room.QueryInterceptorDatabase queryInterceptorDatabase = new androidx.room.QueryInterceptorDatabase(supportSQLiteDatabase, executor, queryCallback2);
        return queryInterceptorDatabase;
    }

    public androidx.sqlite.db.SupportSQLiteDatabase getWritableDatabase() {
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.getDelegate();
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = supportSQLiteOpenHelper.getWritableDatabase();
        java.util.concurrent.Executor executor = this.queryCallbackExecutor;
        androidx.room.RoomDatabase$QueryCallback queryCallback2 = this.queryCallback;
        androidx.room.QueryInterceptorDatabase queryInterceptorDatabase = new androidx.room.QueryInterceptorDatabase(supportSQLiteDatabase, executor, queryCallback2);
        return queryInterceptorDatabase;
    }

    public void setWriteAheadLoggingEnabled(boolean flag) {
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.delegate;
        supportSQLiteOpenHelper.setWriteAheadLoggingEnabled(flag);
    }
}
