package lowered.androidx.work.impl.model;

/** PreferenceDao_Impl.java (androidx.work.impl.model.PreferenceDao_Impl) */
public final class PreferenceDao_Impl {
    /** Landroidx/room/RoomDatabase; */
    public Object __db;
    /** Landroidx/room/EntityInsertionAdapter; */
    public Object __insertionAdapterOfPreference;

    /** <init>(Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.model.PreferenceDao_Impl) self).__db = arg1;
        o0 = api.androidx.work.impl.model.PreferenceDao_Impl$1.$allocate();
        ((api.androidx.work.impl.model.PreferenceDao_Impl$1) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.PreferenceDao_Impl) self).__insertionAdapterOfPreference = o0;
        return;
    }

    /** access$000(Landroidx/work/impl/model/PreferenceDao_Impl;)Landroidx/room/RoomDatabase; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.work.impl.model.PreferenceDao_Impl) arg1).__db;
        return arg1;
    }

    /** getRequiredConverters()Ljava/util/List; */
    public static Object getRequiredConverters() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        return o0;
    }

    /** getLongValue(Ljava/lang/String;)Ljava/lang/Long; */
    public static Object getLongValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        long l3 = 0L;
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
                    o3 = "androidx.work.impl.model.PreferenceDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT long_value FROM Preference where `key`=?";
                    i3 = 1;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindNull(i3);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindString(i3, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.PreferenceDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).assertNotSuspendingTransaction();
                    arg1 = ((api.androidx.work.impl.model.PreferenceDao_Impl) self).__db;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.androidx.room.util.DBUtil.query(arg1, o2, i3, o1);
                case 7:
                    try {
                        i4 = ((api.android.database.Cursor) arg1).moveToFirst();
                        if (i4 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        i4 = ((api.android.database.Cursor) arg1).isNull(i3);
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        l3 = ((api.android.database.Cursor) arg1).getLong(i3);
                        o1 = api.java.lang.Long.valueOf(l3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 14; continue;
                case 12:
                    o1 = caughtError;
                    block = 20; continue;
                case 13:
                    o1 = caughtError;
                    block = 17; continue;
                case 14:
                    ((api.android.database.Cursor) arg1).close();
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    arg1 = api.io.sentry.SpanStatus.OK;
                    ((api.io.sentry.ISpan) o0).h(arg1);
                case 16:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    return o1;
                case 17:
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    try {
                        o3 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o3);
                        ((api.io.sentry.ISpan) o0).g(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 20:
                    ((api.android.database.Cursor) arg1).close();
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    ((api.io.sentry.ISpan) o0).j();
                case 22:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    throw (Throwable) o1;
            }
        }
    }

    /** getObservableLongValue(Ljava/lang/String;)Landroidx/lifecycle/LiveData; */
    public static Object getObservableLongValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SELECT long_value FROM Preference where `key`=?";
                    i1 = 1;
                    o0 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindNull(i1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindString(i1, arg1);
                case 3:
                    arg1 = ((api.androidx.work.impl.model.PreferenceDao_Impl) self).__db;
                    arg1 = ((api.androidx.room.RoomDatabase) arg1).getInvalidationTracker();
                    o1 = "Preference";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    o2 = api.androidx.work.impl.model.PreferenceDao_Impl$2.$allocate();
                    ((api.androidx.work.impl.model.PreferenceDao_Impl$2) o2).$init(self, o0);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.androidx.room.InvalidationTracker) arg1).createLiveData(o1, i0, o2);
                    return arg1;
            }
        }
    }

    /** insertPreference(Landroidx/work/impl/model/Preference;)V */
    public static void insertPreference(Object self, Object arg1) throws Throwable {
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
                    o2 = "androidx.work.impl.model.PreferenceDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.PreferenceDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.PreferenceDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).beginTransaction();
                case 4:
                    try {
                        o1 = ((api.androidx.work.impl.model.PreferenceDao_Impl) self).__insertionAdapterOfPreference;
                        ((api.androidx.room.EntityInsertionAdapter) o1).insert(arg1);
                        arg1 = ((api.androidx.work.impl.model.PreferenceDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.PreferenceDao_Impl) self).__db;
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
                    o1 = ((api.androidx.work.impl.model.PreferenceDao_Impl) self).__db;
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
