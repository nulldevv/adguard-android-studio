package lowered.androidx.room;

/** InvalidationTracker.kt (androidx.room.InvalidationTracker$refreshRunnable$1) */
public final class InvalidationTracker$refreshRunnable$1 {
    /** Landroidx/room/InvalidationTracker; */
    public Object this$0;

    /** <init>(Landroidx/room/InvalidationTracker;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** checkUpdatedTable()Ljava/util/Set; */
    public static Object checkUpdatedTable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o1 = api.f7.V.b();
                    o0 = ((api.androidx.room.InvalidationTracker) o0).getDatabase();
                    o2 = api.androidx.sqlite.db.SimpleSQLiteQuery.$allocate();
                    o3 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;";
                    ((api.androidx.sqlite.db.SimpleSQLiteQuery) o2).$init(o3);
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o0 = api.androidx.room.RoomDatabase.query$default(o0, o2, o4, i3, o4);
                case 1:
                    try {
                        i2 = ((api.android.database.Cursor) o0).moveToNext();
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i2 = 0;
                        o2 = null;
                        i2 = ((api.android.database.Cursor) o0).getInt(i2);
                        o2 = api.java.lang.Integer.valueOf(i2);
                        ((api.java.util.Set) o1).add(o2);
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    api.q7.Closeable.a(o0, o4);
                    o0 = api.f7.V.a(o1);
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 11; continue; }
                case 6:
                    o1 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o1 = ((api.androidx.room.InvalidationTracker) o1).getCleanupStatement();
                    o2 = "Required value was null.";
                    if (o1 == null) { block = 10; continue; }
                case 7:
                    o1 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o1 = ((api.androidx.room.InvalidationTracker) o1).getCleanupStatement();
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                    block = 11; continue;
                case 9:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 10:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 11:
                    return o0;
                case 12:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    o2 = caughtError;
                    api.q7.Closeable.a(o0, o1);
                    throw (Throwable) o2;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o0 = ((api.androidx.room.InvalidationTracker) o0).getDatabase();
                    o0 = ((api.androidx.room.RoomDatabase) o0).getCloseLock();
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                    i1 = 1;
                case 1:
                    try {
                        o2 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                        i2 = ((api.androidx.room.InvalidationTracker) o2).ensureInitialization();
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 23; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 2:
                    if (i2 != 0) { block = 6; continue; }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    o0 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o0 = api.androidx.room.InvalidationTracker.access$getAutoCloser$p(o0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.AutoCloser) o0).decrementCountAndScheduleClose();
                case 5:
                    return;
                case 6:
                    try {
                        o2 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                        o2 = ((api.androidx.room.InvalidationTracker) o2).getPendingRefresh();
                        i3 = 0;
                        o3 = null;
                        i2 = ((api.java.util.concurrent.atomic.AtomicBoolean) o2).compareAndSet(i1, i3);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 23; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 7:
                    if (i2 != 0) { block = 11; continue; }
                case 8:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    o0 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o0 = api.androidx.room.InvalidationTracker.access$getAutoCloser$p(o0);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.room.AutoCloser) o0).decrementCountAndScheduleClose();
                case 10:
                    return;
                case 11:
                    try {
                        o2 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                        o2 = ((api.androidx.room.InvalidationTracker) o2).getDatabase();
                        i2 = ((api.androidx.room.RoomDatabase) o2).inTransaction();
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 23; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 12:
                    if (i2 == 0) { block = 16; continue; }
                case 13:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    o0 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o0 = api.androidx.room.InvalidationTracker.access$getAutoCloser$p(o0);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.androidx.room.AutoCloser) o0).decrementCountAndScheduleClose();
                case 15:
                    return;
                case 16:
                    try {
                        o2 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                        o2 = ((api.androidx.room.InvalidationTracker) o2).getDatabase();
                        o2 = ((api.androidx.room.RoomDatabase) o2).getOpenHelper();
                        o2 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o2).getWritableDatabase();
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).beginTransactionNonExclusive();
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 23; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 17:
                    try {
                        o3 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).checkUpdatedTable();
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 18:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).endTransaction();
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 23; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 19:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    o0 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o0 = api.androidx.room.InvalidationTracker.access$getAutoCloser$p(o0);
                    if (o0 == null) { block = 32; continue; }
                case 20:
                    ((api.androidx.room.AutoCloser) o0).decrementCountAndScheduleClose();
                    block = 32; continue;
                case 21:
                    o1 = caughtError;
                    block = 42; continue;
                case 22:
                    o2 = caughtError;
                    block = 26; continue;
                case 23:
                    o2 = caughtError;
                    block = 29; continue;
                case 24:
                    o3 = caughtError;
                case 25:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).endTransaction();
                        throw (Throwable) o3;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 23; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 26:
                    try {
                        o3 = "ROOM";
                        o4 = "Cannot run invalidation tracker. Is the db closed?";
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o4, o2);
                        o3 = api.f7.V.d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 27:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    o0 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o0 = api.androidx.room.InvalidationTracker.access$getAutoCloser$p(o0);
                    if (o0 == null) { block = 32; continue; }
                case 28:
                    block = 20; continue;
                case 29:
                    try {
                        o3 = "ROOM";
                        o4 = "Cannot run invalidation tracker. Is the db closed?";
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o4, o2);
                        o3 = api.f7.V.d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 30:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    o0 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o0 = api.androidx.room.InvalidationTracker.access$getAutoCloser$p(o0);
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    block = 20; continue;
                case 32:
                    i0 = ((api.java.util.Collection) o3).isEmpty();
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 41; continue; }
                case 33:
                    o0 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o0 = ((api.androidx.room.InvalidationTracker) o0).getObserverMap();
                    o1 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    bridge.Runtime.lock(o0);
                case 34:
                    try {
                        o1 = ((api.androidx.room.InvalidationTracker) o1).getObserverMap();
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 35:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 38; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 36:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                        o2 = ((api.java.util.Map$Entry) o2).getValue();
                        o2 = bridge.Runtime.cast(o2, api.androidx.room.InvalidationTracker$ObserverWrapper.class);
                        ((api.androidx.room.InvalidationTracker$ObserverWrapper) o2).notifyByTableInvalidStatus(o3);
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 37:
                    try {
                        o1 = caughtError;
                        block = 40; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 38:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 39:
                    bridge.Runtime.unlock(o0);
                    block = 41; continue;
                case 40:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
                case 41:
                    return;
                case 42:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    o0 = ((api.androidx.room.InvalidationTracker$refreshRunnable$1) self).this$0;
                    o0 = api.androidx.room.InvalidationTracker.access$getAutoCloser$p(o0);
                    if (o0 == null) { block = 44; continue; }
                case 43:
                    ((api.androidx.room.AutoCloser) o0).decrementCountAndScheduleClose();
                case 44:
                    throw (Throwable) o1;
            }
        }
    }
}
