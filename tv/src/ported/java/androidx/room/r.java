package androidx.room;

/** R8$$SyntheticClass */
public final class r implements Runnable {
    public final androidx.room.QueryInterceptorDatabase e;
    public final androidx.sqlite.db.SupportSQLiteQuery i;
    public final androidx.room.QueryInterceptorProgram j;

    public r(androidx.room.QueryInterceptorDatabase queryInterceptorDatabase, androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery, androidx.room.QueryInterceptorProgram queryInterceptorProgram) {
        this.e = queryInterceptorDatabase;
        this.i = supportSQLiteQuery;
        this.j = queryInterceptorProgram;
    }

    public final void run() {
        androidx.room.QueryInterceptorDatabase queryInterceptorDatabase = this.e;
        androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery = this.i;
        androidx.room.QueryInterceptorProgram queryInterceptorProgram = this.j;
        androidx.room.QueryInterceptorDatabase.g0(queryInterceptorDatabase, supportSQLiteQuery, queryInterceptorProgram);
    }
}
