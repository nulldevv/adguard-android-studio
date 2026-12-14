package androidx.room;

/** QueryInterceptorOpenHelperFactory.kt */
public final class QueryInterceptorOpenHelperFactory implements androidx.sqlite.db.SupportSQLiteOpenHelper$Factory {
    private final androidx.sqlite.db.SupportSQLiteOpenHelper$Factory delegate;
    private final androidx.room.RoomDatabase$QueryCallback queryCallback;
    private final java.util.concurrent.Executor queryCallbackExecutor;

    public QueryInterceptorOpenHelperFactory(androidx.sqlite.db.SupportSQLiteOpenHelper$Factory delegate, java.util.concurrent.Executor queryCallbackExecutor, androidx.room.RoomDatabase$QueryCallback queryCallback) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        kotlin.jvm.internal.p.f((Object) queryCallbackExecutor, "queryCallbackExecutor");
        kotlin.jvm.internal.p.f((Object) queryCallback, "queryCallback");
        this.delegate = delegate;
        this.queryCallbackExecutor = queryCallbackExecutor;
        this.queryCallback = queryCallback;
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration configuration) {
        kotlin.jvm.internal.p.f((Object) configuration, "configuration");
        androidx.sqlite.db.SupportSQLiteOpenHelper$Factory factory = this.delegate;
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = factory.create(configuration);
        java.util.concurrent.Executor executor = this.queryCallbackExecutor;
        androidx.room.RoomDatabase$QueryCallback queryCallback2 = this.queryCallback;
        androidx.room.QueryInterceptorOpenHelper queryInterceptorOpenHelper = new androidx.room.QueryInterceptorOpenHelper(supportSQLiteOpenHelper, executor, queryCallback2);
        return queryInterceptorOpenHelper;
    }
}
