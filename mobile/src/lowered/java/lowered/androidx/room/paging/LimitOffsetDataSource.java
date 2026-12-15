package lowered.androidx.room.paging;

/** LimitOffsetDataSource.java (androidx.room.paging.LimitOffsetDataSource) */
public abstract class LimitOffsetDataSource {
    public String mCountQuery;
    /** Landroidx/room/RoomDatabase; */
    public Object mDb;
    public boolean mInTransaction;
    public String mLimitOffsetQuery;
    /** Landroidx/room/InvalidationTracker$Observer; */
    public Object mObserver;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object mRegisteredObserver;
    /** Landroidx/room/RoomSQLiteQuery; */
    public Object mSourceQuery;

    /** convertRows(Landroid/database/Cursor;)Ljava/util/List; */
    public abstract Object convertRows(Object arg1);

    /** <init>(Landroidx/room/RoomDatabase;Landroidx/room/RoomSQLiteQuery;ZZ[Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.paging.PositionalDataSource) self).$init();
                    o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
                    ((api.androidx.room.paging.LimitOffsetDataSource) self).mRegisteredObserver = o0;
                    ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb = arg1;
                    ((api.androidx.room.paging.LimitOffsetDataSource) self).mSourceQuery = arg2;
                    ((api.androidx.room.paging.LimitOffsetDataSource) self).mInTransaction = arg3;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA3 = "SELECT COUNT(*) FROM ( ";
                    ((api.java.lang.StringBuilder) arg1).append(oA3);
                    oA3 = ((api.androidx.room.RoomSQLiteQuery) arg2).getSql();
                    ((api.java.lang.StringBuilder) arg1).append(oA3);
                    oA3 = " )";
                    ((api.java.lang.StringBuilder) arg1).append(oA3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.androidx.room.paging.LimitOffsetDataSource) self).mCountQuery = arg1;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA3 = "SELECT * FROM ( ";
                    ((api.java.lang.StringBuilder) arg1).append(oA3);
                    arg2 = ((api.androidx.room.RoomSQLiteQuery) arg2).getSql();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = " ) LIMIT ? OFFSET ?";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.androidx.room.paging.LimitOffsetDataSource) self).mLimitOffsetQuery = arg1;
                    arg1 = api.androidx.room.paging.LimitOffsetDataSource$1.$allocate();
                    ((api.androidx.room.paging.LimitOffsetDataSource$1) arg1).$init(self, arg5);
                    ((api.androidx.room.paging.LimitOffsetDataSource) self).mObserver = arg1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.paging.LimitOffsetDataSource) self).registerObserverIfNecessary();
                case 2:
                    return;
            }
        }
    }

    /** <init>(Landroidx/room/RoomDatabase;Landroidx/room/RoomSQLiteQuery;Z[Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        i4 = 1;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        o5 = arg4;
        ((api.androidx.room.paging.LimitOffsetDataSource) o0).$init(o1, o2, i3, i4, o5);
        return;
    }

    /** <init>(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;ZZ[Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o2 = api.androidx.room.RoomSQLiteQuery.copyFrom(arg2);
        o0 = self;
        o1 = arg1;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        ((api.androidx.room.paging.LimitOffsetDataSource) o0).$init(o1, o2, i3, i4, o5);
        return;
    }

    /** <init>(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;Z[Ljava/lang/String;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        arg2 = api.androidx.room.RoomSQLiteQuery.copyFrom(arg2);
        ((api.androidx.room.paging.LimitOffsetDataSource) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** getSQLiteQuery(II)Landroidx/room/RoomSQLiteQuery; */
    public static Object getSQLiteQuery(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L, l2 = 0L;
        o0 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mLimitOffsetQuery;
        o1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mSourceQuery;
        i1 = ((api.androidx.room.RoomSQLiteQuery) o1).getArgCount();
        i1 = i1 + 2;
        o0 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i1);
        o1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mSourceQuery;
        ((api.androidx.room.RoomSQLiteQuery) o0).copyArgumentsFrom(o1);
        i1 = ((api.androidx.room.RoomSQLiteQuery) o0).getArgCount();
        i1 = i1 + -1;
        l2 = (long) arg2;
        ((api.androidx.room.RoomSQLiteQuery) o0).bindLong(i1, l2);
        arg2 = ((api.androidx.room.RoomSQLiteQuery) o0).getArgCount();
        l1 = (long) arg1;
        ((api.androidx.room.RoomSQLiteQuery) o0).bindLong(arg2, l1);
        return o0;
    }

    /** registerObserverIfNecessary()V */
    public static void registerObserverIfNecessary(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mRegisteredObserver;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i1, i2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                    o0 = ((api.androidx.room.RoomDatabase) o0).getInvalidationTracker();
                    o1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mObserver;
                    ((api.androidx.room.InvalidationTracker) o0).addWeakObserver(o1);
                case 2:
                    return;
            }
        }
    }

    /** countItems()I */
    public static int countItems(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.room.paging.LimitOffsetDataSource) self).registerObserverIfNecessary();
                    o0 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mCountQuery;
                    o1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mSourceQuery;
                    i1 = ((api.androidx.room.RoomSQLiteQuery) o1).getArgCount();
                    o0 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i1);
                    o1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mSourceQuery;
                    ((api.androidx.room.RoomSQLiteQuery) o0).copyArgumentsFrom(o1);
                    o1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                    o1 = ((api.androidx.room.RoomDatabase) o1).query(o0);
                case 1:
                    try {
                        i2 = ((api.android.database.Cursor) o1).moveToFirst();
                        i3 = 0;
                        o3 = null;
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.android.database.Cursor) o1).getInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.android.database.Cursor) o1).close();
                    ((api.androidx.room.RoomSQLiteQuery) o0).release();
                    return i2;
                case 4:
                    o2 = caughtError;
                    block = 6; continue;
                case 5:
                    ((api.android.database.Cursor) o1).close();
                    ((api.androidx.room.RoomSQLiteQuery) o0).release();
                    return i3;
                case 6:
                    ((api.android.database.Cursor) o1).close();
                    ((api.androidx.room.RoomSQLiteQuery) o0).release();
                    throw (Throwable) o2;
            }
        }
    }

    /** isInvalid()Z */
    public static int isInvalid(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.room.paging.LimitOffsetDataSource) self).registerObserverIfNecessary();
        o0 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
        o0 = ((api.androidx.room.RoomDatabase) o0).getInvalidationTracker();
        ((api.androidx.room.InvalidationTracker) o0).refreshVersionsSync();
        i0 = ((api.androidx.paging.PositionalDataSource) self).$parent$isInvalid();
        return i0;
    }

    /** loadInitial(Landroidx/paging/PositionalDataSource$LoadInitialParams;Landroidx/paging/PositionalDataSource$LoadInitialCallback;)V */
    public static void loadInitial(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.room.paging.LimitOffsetDataSource) self).registerObserverIfNecessary();
                    o0 = api.java.util.Collections.emptyList();
                    o1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                    ((api.androidx.room.RoomDatabase) o1).beginTransaction();
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        i2 = ((api.androidx.room.paging.LimitOffsetDataSource) self).countItems();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i0 = api.androidx.room.paging.LimitOffsetDataSource.computeInitialLoadPosition(arg1, i2);
                        iA1 = api.androidx.room.paging.LimitOffsetDataSource.computeInitialLoadSize(arg1, i0, i2);
                        arg1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).getSQLiteQuery(i0, iA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                        o1 = ((api.androidx.room.RoomDatabase) o3).query(arg1);
                        o3 = ((api.androidx.room.paging.LimitOffsetDataSource) self).convertRows(o1);
                        o4 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                        ((api.androidx.room.RoomDatabase) o4).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o5 = o3;
                    o3 = arg1;
                    iA1 = i0;
                    o0 = o5;
                    block = 8; continue;
                case 5:
                    arg2 = caughtError;
                    block = 13; continue;
                case 6:
                    arg2 = caughtError;
                    arg1 = o1;
                    block = 13; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    o3 = o1;
                case 8:
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    ((api.android.database.Cursor) o1).close();
                case 10:
                    o1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    ((api.androidx.room.RoomSQLiteQuery) o3).release();
                case 12:
                    ((api.androidx.paging.PositionalDataSource$LoadInitialCallback) arg2).onResult(o0, iA1, i2);
                    return;
                case 13:
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    ((api.android.database.Cursor) o1).close();
                case 15:
                    o0 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    ((api.androidx.room.RoomSQLiteQuery) arg1).release();
                case 17:
                    throw (Throwable) arg2;
            }
        }
    }

    /** loadRange(II)Ljava/util/List; */
    public static Object loadRange(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).getSQLiteQuery(arg1, arg2);
                    arg2 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mInTransaction;
                    if (arg2 == 0) { block = 9; continue; }
                case 1:
                    oA2 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                    ((api.androidx.room.RoomDatabase) oA2).beginTransaction();
                    arg2 = 0;
                    oA2 = null;
                case 2:
                    try {
                        o0 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                        oA2 = ((api.androidx.room.RoomDatabase) o0).query(oA1);
                        o0 = ((api.androidx.room.paging.LimitOffsetDataSource) self).convertRows(oA2);
                        o1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                        ((api.androidx.room.RoomDatabase) o1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    if (oA2 == null) { block = 5; continue; }
                case 4:
                    ((api.android.database.Cursor) oA2).close();
                case 5:
                    oA2 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                    ((api.androidx.room.RoomDatabase) oA2).endTransaction();
                    ((api.androidx.room.RoomSQLiteQuery) oA1).release();
                    return o0;
                case 6:
                    o0 = caughtError;
                    if (oA2 == null) { block = 8; continue; }
                case 7:
                    ((api.android.database.Cursor) oA2).close();
                case 8:
                    oA2 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                    ((api.androidx.room.RoomDatabase) oA2).endTransaction();
                    ((api.androidx.room.RoomSQLiteQuery) oA1).release();
                    throw (Throwable) o0;
                case 9:
                    oA2 = ((api.androidx.room.paging.LimitOffsetDataSource) self).mDb;
                    oA2 = ((api.androidx.room.RoomDatabase) oA2).query(oA1);
                case 10:
                    try {
                        o0 = ((api.androidx.room.paging.LimitOffsetDataSource) self).convertRows(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    ((api.android.database.Cursor) oA2).close();
                    ((api.androidx.room.RoomSQLiteQuery) oA1).release();
                    return o0;
                case 12:
                    o0 = caughtError;
                    ((api.android.database.Cursor) oA2).close();
                    ((api.androidx.room.RoomSQLiteQuery) oA1).release();
                    throw (Throwable) o0;
            }
        }
    }

    /** loadRange(Landroidx/paging/PositionalDataSource$LoadRangeParams;Landroidx/paging/PositionalDataSource$LoadRangeCallback;)V */
    public static void loadRange$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.paging.PositionalDataSource$LoadRangeParams) arg1).startPosition;
        iA1 = ((api.androidx.paging.PositionalDataSource$LoadRangeParams) arg1).loadSize;
        arg1 = ((api.androidx.room.paging.LimitOffsetDataSource) self).loadRange(i0, iA1);
        ((api.androidx.paging.PositionalDataSource$LoadRangeCallback) arg2).onResult(arg1);
        return;
    }
}
