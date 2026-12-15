package lowered.androidx.work.impl.model;

/** WorkProgressDao_Impl.java (androidx.work.impl.model.WorkProgressDao_Impl) */
public final class WorkProgressDao_Impl {
    /** Landroidx/room/RoomDatabase; */
    public Object __db;
    /** Landroidx/room/EntityInsertionAdapter; */
    public Object __insertionAdapterOfWorkProgress;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfDelete;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfDeleteAll;

    /** <init>(Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db = arg1;
        o0 = api.androidx.work.impl.model.WorkProgressDao_Impl$1.$allocate();
        ((api.androidx.work.impl.model.WorkProgressDao_Impl$1) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__insertionAdapterOfWorkProgress = o0;
        o0 = api.androidx.work.impl.model.WorkProgressDao_Impl$2.$allocate();
        ((api.androidx.work.impl.model.WorkProgressDao_Impl$2) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__preparedStmtOfDelete = o0;
        o0 = api.androidx.work.impl.model.WorkProgressDao_Impl$3.$allocate();
        ((api.androidx.work.impl.model.WorkProgressDao_Impl$3) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__preparedStmtOfDeleteAll = o0;
        return;
    }

    /** getRequiredConverters()Ljava/util/List; */
    public static Object getRequiredConverters() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        return o0;
    }

    /** delete(Ljava/lang/String;)V */
    public static void delete(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.WorkProgressDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__preparedStmtOfDelete;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(i2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(i2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                        ((api.androidx.room.RoomDatabase) arg1).setTransactionSuccessful();
                        if (o0 == null) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        arg1 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o0).a(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 12; continue;
                case 10:
                    arg1 = caughtError;
                    block = 18; continue;
                case 11:
                    arg1 = caughtError;
                    block = 15; continue;
                case 12:
                    arg1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    arg1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__preparedStmtOfDelete;
                    ((api.androidx.room.SharedSQLiteStatement) arg1).release(o1);
                    return;
                case 15:
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    try {
                        o2 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o2);
                        ((api.io.sentry.ISpan) o0).g(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    o2 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    o0 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__preparedStmtOfDelete;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** deleteAll()V */
    public static void deleteAll(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.WorkProgressDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__preparedStmtOfDeleteAll;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    o2 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).beginTransaction();
                case 4:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        o2 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                        ((api.androidx.room.RoomDatabase) o2).setTransactionSuccessful();
                        if (o0 == null) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o2 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o0).a(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    o2 = caughtError;
                    block = 15; continue;
                case 8:
                    o2 = caughtError;
                    block = 12; continue;
                case 9:
                    o2 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.io.sentry.ISpan) o0).j();
                case 11:
                    o0 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__preparedStmtOfDeleteAll;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    return;
                case 12:
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    try {
                        o3 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o3);
                        ((api.io.sentry.ISpan) o0).g(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    o3 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o3).endTransaction();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.io.sentry.ISpan) o0).j();
                case 17:
                    o0 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__preparedStmtOfDeleteAll;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    throw (Throwable) o2;
            }
        }
    }

    /** getProgressForWorkSpecId(Ljava/lang/String;)Landroidx/work/Data; */
    public static Object getProgressForWorkSpecId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = "db";
                    o3 = "androidx.work.impl.model.WorkProgressDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT progress FROM WorkProgress WHERE work_spec_id=?";
                    i3 = 1;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindNull(i3);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindString(i3, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).assertNotSuspendingTransaction();
                    arg1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.androidx.room.util.DBUtil.query(arg1, o2, i3, o1);
                case 7:
                    try {
                        i4 = ((api.android.database.Cursor) arg1).moveToFirst();
                        if (i4 == 0) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 8:
                    try {
                        i4 = ((api.android.database.Cursor) arg1).isNull(i3);
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 9:
                    try {
                        o3 = o1;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 10:
                    try {
                        o3 = ((api.android.database.Cursor) arg1).getBlob(i3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 11:
                    try {
                        if (o3 != null) { block = 13; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        o1 = api.androidx.work.Data.fromByteArray(o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    o1 = caughtError;
                    block = 23; continue;
                case 16:
                    o1 = caughtError;
                    block = 20; continue;
                case 17:
                    ((api.android.database.Cursor) arg1).close();
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    arg1 = api.io.sentry.SpanStatus.OK;
                    ((api.io.sentry.ISpan) o0).h(arg1);
                case 19:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    return o1;
                case 20:
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    try {
                        o3 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o3);
                        ((api.io.sentry.ISpan) o0).g(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 22:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 23:
                    ((api.android.database.Cursor) arg1).close();
                    if (o0 == null) { block = 25; continue; }
                case 24:
                    ((api.io.sentry.ISpan) o0).j();
                case 25:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    throw (Throwable) o1;
            }
        }
    }

    /** insert(Landroidx/work/impl/model/WorkProgress;)V */
    public static void insert(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.WorkProgressDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).beginTransaction();
                case 4:
                    try {
                        o1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__insertionAdapterOfWorkProgress;
                        ((api.androidx.room.EntityInsertionAdapter) o1).insert(arg1);
                        arg1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                        ((api.androidx.room.RoomDatabase) arg1).setTransactionSuccessful();
                        if (o0 == null) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg1 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o0).a(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    arg1 = caughtError;
                    block = 15; continue;
                case 8:
                    arg1 = caughtError;
                    block = 12; continue;
                case 9:
                    arg1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.io.sentry.ISpan) o0).j();
                case 11:
                    return;
                case 12:
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    try {
                        o1 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o1);
                        ((api.io.sentry.ISpan) o0).g(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    o1 = ((api.androidx.work.impl.model.WorkProgressDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.io.sentry.ISpan) o0).j();
                case 17:
                    throw (Throwable) arg1;
            }
        }
    }
}
