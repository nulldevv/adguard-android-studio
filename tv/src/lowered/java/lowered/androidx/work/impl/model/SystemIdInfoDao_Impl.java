package lowered.androidx.work.impl.model;

/** SystemIdInfoDao_Impl.java (androidx.work.impl.model.SystemIdInfoDao_Impl) */
public final class SystemIdInfoDao_Impl {
    /** Landroidx/room/RoomDatabase; */
    public Object __db;
    /** Landroidx/room/EntityInsertionAdapter; */
    public Object __insertionAdapterOfSystemIdInfo;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfRemoveSystemIdInfo;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfRemoveSystemIdInfo_1;

    /** <init>(Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db = arg1;
        o0 = api.androidx.work.impl.model.SystemIdInfoDao_Impl$1.$allocate();
        ((api.androidx.work.impl.model.SystemIdInfoDao_Impl$1) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__insertionAdapterOfSystemIdInfo = o0;
        o0 = api.androidx.work.impl.model.SystemIdInfoDao_Impl$2.$allocate();
        ((api.androidx.work.impl.model.SystemIdInfoDao_Impl$2) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__preparedStmtOfRemoveSystemIdInfo = o0;
        o0 = api.androidx.work.impl.model.SystemIdInfoDao_Impl$3.$allocate();
        ((api.androidx.work.impl.model.SystemIdInfoDao_Impl$3) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__preparedStmtOfRemoveSystemIdInfo_1 = o0;
        return;
    }

    /** getRequiredConverters()Ljava/util/List; */
    public static Object getRequiredConverters() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        return o0;
    }

    /** getSystemIdInfo(Landroidx/work/impl/model/WorkGenerationalId;)Landroidx/work/impl/model/SystemIdInfo; */
    public static Object getSystemIdInfo(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.work.impl.model.SystemIdInfoDao$DefaultImpls.getSystemIdInfo(self, arg1);
        return arg1;
    }

    /** getSystemIdInfo(Ljava/lang/String;I)Landroidx/work/impl/model/SystemIdInfo; */
    public static Object getSystemIdInfo$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        long lA1 = 0L;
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
                    o3 = "androidx.work.impl.model.SystemIdInfoDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?";
                    i3 = 2;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    i4 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindNull(i4);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindString(i4, arg1);
                case 6:
                    lA1 = (long) arg2;
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindLong(i3, lA1);
                    arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).assertNotSuspendingTransaction();
                    arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    arg2 = 0;
                    oA2 = null;
                    arg1 = api.androidx.room.util.DBUtil.query(arg1, o2, arg2, o1);
                case 7:
                    try {
                        oA2 = "work_spec_id";
                        arg2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(arg1, oA2);
                        o3 = "generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(arg1, o3);
                        o4 = "system_id";
                        i4 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(arg1, o4);
                        i5 = ((api.android.database.Cursor) arg1).moveToFirst();
                        if (i5 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 8:
                    try {
                        i5 = ((api.android.database.Cursor) arg1).isNull(arg2);
                        if (i5 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    try {
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.android.database.Cursor) arg1).getString(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        arg2 = ((api.android.database.Cursor) arg1).getInt(i3);
                        i3 = ((api.android.database.Cursor) arg1).getInt(i4);
                        o4 = api.androidx.work.impl.model.SystemIdInfo.$allocate();
                        ((api.androidx.work.impl.model.SystemIdInfo) o4).$init(o1, arg2, i3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    o1 = o4;
                    block = 15; continue;
                case 13:
                    oA2 = caughtError;
                    block = 21; continue;
                case 14:
                    oA2 = caughtError;
                    block = 18; continue;
                case 15:
                    ((api.android.database.Cursor) arg1).close();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    arg1 = api.io.sentry.SpanStatus.OK;
                    ((api.io.sentry.ISpan) o0).h(arg1);
                case 17:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    return o1;
                case 18:
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    try {
                        o1 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o1);
                        ((api.io.sentry.ISpan) o0).g(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 20:
                    try {
                        throw (Throwable) oA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 21:
                    ((api.android.database.Cursor) arg1).close();
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    ((api.io.sentry.ISpan) o0).j();
                case 23:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    throw (Throwable) oA2;
            }
        }
    }

    /** getWorkSpecIds()Ljava/util/List; */
    public static Object getWorkSpecIds(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i6 = 0;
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
                    o3 = "androidx.work.impl.model.SystemIdInfoDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT DISTINCT work_spec_id FROM SystemIdInfo";
                    i3 = 0;
                    o3 = null;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    o4 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o4).assertNotSuspendingTransaction();
                    o4 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    o4 = api.androidx.room.util.DBUtil.query(o4, o2, i3, o1);
                case 4:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        i6 = ((api.android.database.Cursor) o4).getCount();
                        ((api.java.util.ArrayList) o5).$init(i6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        i6 = ((api.android.database.Cursor) o4).moveToNext();
                        if (i6 == 0) { block = 13; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        i6 = ((api.android.database.Cursor) o4).isNull(i3);
                        if (i6 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        o6 = o1;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        o6 = ((api.android.database.Cursor) o4).getString(i3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        ((api.java.util.List) o5).add(o6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 5; continue;
                case 11:
                    o1 = caughtError;
                    block = 19; continue;
                case 12:
                    o1 = caughtError;
                    block = 16; continue;
                case 13:
                    ((api.android.database.Cursor) o4).close();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o1 = api.io.sentry.SpanStatus.OK;
                    ((api.io.sentry.ISpan) o0).h(o1);
                case 15:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    return o5;
                case 16:
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    try {
                        o3 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o3);
                        ((api.io.sentry.ISpan) o0).g(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 19:
                    ((api.android.database.Cursor) o4).close();
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    ((api.io.sentry.ISpan) o0).j();
                case 21:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    throw (Throwable) o1;
            }
        }
    }

    /** insertSystemIdInfo(Landroidx/work/impl/model/SystemIdInfo;)V */
    public static void insertSystemIdInfo(Object self, Object arg1) throws Throwable {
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
                    o2 = "androidx.work.impl.model.SystemIdInfoDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).beginTransaction();
                case 4:
                    try {
                        o1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__insertionAdapterOfSystemIdInfo;
                        ((api.androidx.room.EntityInsertionAdapter) o1).insert(arg1);
                        arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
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
                    o1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.io.sentry.ISpan) o0).j();
                case 17:
                    throw (Throwable) arg1;
            }
        }
    }

    /** removeSystemIdInfo(Landroidx/work/impl/model/WorkGenerationalId;)V */
    public static void removeSystemIdInfo(Object self, Object arg1) throws Throwable {
        api.androidx.work.impl.model.SystemIdInfoDao$DefaultImpls.removeSystemIdInfo(self, arg1);
        return;
    }

    /** removeSystemIdInfo(Ljava/lang/String;)V */
    public static void removeSystemIdInfo$2(Object self, Object arg1) throws Throwable {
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
                    o2 = "androidx.work.impl.model.SystemIdInfoDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__preparedStmtOfRemoveSystemIdInfo_1;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(i2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(i2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__preparedStmtOfRemoveSystemIdInfo_1;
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
                    o2 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    o0 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__preparedStmtOfRemoveSystemIdInfo_1;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** removeSystemIdInfo(Ljava/lang/String;I)V */
    public static void removeSystemIdInfo$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.SystemIdInfoDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__preparedStmtOfRemoveSystemIdInfo;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(i2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(i2, arg1);
                case 6:
                    iA1 = 2;
                    l2 = (long) arg2;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindLong(iA1, l2);
                    arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__preparedStmtOfRemoveSystemIdInfo;
                    ((api.androidx.room.SharedSQLiteStatement) arg1).release(o1);
                    return;
                case 15:
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    try {
                        oA2 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(oA2);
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
                    oA2 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) oA2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    oA2 = ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) self).__preparedStmtOfRemoveSystemIdInfo;
                    ((api.androidx.room.SharedSQLiteStatement) oA2).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }
}
