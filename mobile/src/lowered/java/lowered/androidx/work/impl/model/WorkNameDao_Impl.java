package lowered.androidx.work.impl.model;

/** WorkNameDao_Impl.java (androidx.work.impl.model.WorkNameDao_Impl) */
public final class WorkNameDao_Impl {
    /** Landroidx/room/RoomDatabase; */
    public Object __db;
    /** Landroidx/room/EntityInsertionAdapter; */
    public Object __insertionAdapterOfWorkName;

    /** <init>(Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__db = arg1;
        o0 = api.androidx.work.impl.model.WorkNameDao_Impl$1.$allocate();
        ((api.androidx.work.impl.model.WorkNameDao_Impl$1) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__insertionAdapterOfWorkName = o0;
        return;
    }

    /** getRequiredConverters()Ljava/util/List; */
    public static Object getRequiredConverters() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        return o0;
    }

    /** getNamesForWorkSpecId(Ljava/lang/String;)Ljava/util/List; */
    public static Object getNamesForWorkSpecId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i5 = 0;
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
                    o3 = "androidx.work.impl.model.WorkNameDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT name FROM workname WHERE work_spec_id=?";
                    i3 = 1;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindNull(i3);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindString(i3, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).assertNotSuspendingTransaction();
                    arg1 = ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__db;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.androidx.room.util.DBUtil.query(arg1, o2, i3, o1);
                case 7:
                    try {
                        o4 = api.java.util.ArrayList.$allocate();
                        i5 = ((api.android.database.Cursor) arg1).getCount();
                        ((api.java.util.ArrayList) o4).$init(i5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 8:
                    try {
                        i5 = ((api.android.database.Cursor) arg1).moveToNext();
                        if (i5 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 9:
                    try {
                        i5 = ((api.android.database.Cursor) arg1).isNull(i3);
                        if (i5 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    try {
                        o5 = o1;
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 11:
                    try {
                        o5 = ((api.android.database.Cursor) arg1).getString(i3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        ((api.java.util.List) o4).add(o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 8; continue;
                case 14:
                    o1 = caughtError;
                    block = 22; continue;
                case 15:
                    o1 = caughtError;
                    block = 19; continue;
                case 16:
                    ((api.android.database.Cursor) arg1).close();
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    arg1 = api.io.sentry.SpanStatus.OK;
                    ((api.io.sentry.ISpan) o0).h(arg1);
                case 18:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    return o4;
                case 19:
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    try {
                        o3 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o3);
                        ((api.io.sentry.ISpan) o0).g(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 21:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 22:
                    ((api.android.database.Cursor) arg1).close();
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    ((api.io.sentry.ISpan) o0).j();
                case 24:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    throw (Throwable) o1;
            }
        }
    }

    /** getWorkSpecIdsWithName(Ljava/lang/String;)Ljava/util/List; */
    public static Object getWorkSpecIdsWithName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i5 = 0;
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
                    o3 = "androidx.work.impl.model.WorkNameDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT work_spec_id FROM workname WHERE name=?";
                    i3 = 1;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindNull(i3);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindString(i3, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).assertNotSuspendingTransaction();
                    arg1 = ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__db;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.androidx.room.util.DBUtil.query(arg1, o2, i3, o1);
                case 7:
                    try {
                        o4 = api.java.util.ArrayList.$allocate();
                        i5 = ((api.android.database.Cursor) arg1).getCount();
                        ((api.java.util.ArrayList) o4).$init(i5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 8:
                    try {
                        i5 = ((api.android.database.Cursor) arg1).moveToNext();
                        if (i5 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 9:
                    try {
                        i5 = ((api.android.database.Cursor) arg1).isNull(i3);
                        if (i5 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    try {
                        o5 = o1;
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 11:
                    try {
                        o5 = ((api.android.database.Cursor) arg1).getString(i3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        ((api.java.util.List) o4).add(o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 8; continue;
                case 14:
                    o1 = caughtError;
                    block = 22; continue;
                case 15:
                    o1 = caughtError;
                    block = 19; continue;
                case 16:
                    ((api.android.database.Cursor) arg1).close();
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    arg1 = api.io.sentry.SpanStatus.OK;
                    ((api.io.sentry.ISpan) o0).h(arg1);
                case 18:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    return o4;
                case 19:
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    try {
                        o3 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o3);
                        ((api.io.sentry.ISpan) o0).g(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 21:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 22:
                    ((api.android.database.Cursor) arg1).close();
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    ((api.io.sentry.ISpan) o0).j();
                case 24:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    throw (Throwable) o1;
            }
        }
    }

    /** insert(Landroidx/work/impl/model/WorkName;)V */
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
                    o2 = "androidx.work.impl.model.WorkNameDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).beginTransaction();
                case 4:
                    try {
                        o1 = ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__insertionAdapterOfWorkName;
                        ((api.androidx.room.EntityInsertionAdapter) o1).insert(arg1);
                        arg1 = ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__db;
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
                    o1 = ((api.androidx.work.impl.model.WorkNameDao_Impl) self).__db;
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
