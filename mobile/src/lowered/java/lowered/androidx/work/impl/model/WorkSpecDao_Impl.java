package lowered.androidx.work.impl.model;

/** WorkSpecDao_Impl.java (androidx.work.impl.model.WorkSpecDao_Impl) */
public final class WorkSpecDao_Impl {
    /** Landroidx/room/RoomDatabase; */
    public Object __db;
    /** Landroidx/room/EntityInsertionAdapter; */
    public Object __insertionAdapterOfWorkSpec;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfDelete;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfIncrementGeneration;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfIncrementPeriodCount;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfIncrementWorkSpecRunAttemptCount;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfMarkWorkSpecScheduled;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfResetScheduledState;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfResetWorkSpecNextScheduleTimeOverride;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfResetWorkSpecRunAttemptCount;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfSetCancelledState;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfSetLastEnqueueTime;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfSetNextScheduleTimeOverride;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfSetOutput;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfSetState;
    /** Landroidx/room/SharedSQLiteStatement; */
    public Object __preparedStmtOfSetStopReason;
    /** Landroidx/room/EntityDeletionOrUpdateAdapter; */
    public Object __updateAdapterOfWorkSpec;

    /** <init>(Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db = arg1;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$1.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$1) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__insertionAdapterOfWorkSpec = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$2.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$2) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__updateAdapterOfWorkSpec = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$3.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$3) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfDelete = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$4.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$4) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetState = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$5.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$5) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetCancelledState = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$6.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$6) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementPeriodCount = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$7.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$7) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetOutput = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$8.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$8) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetLastEnqueueTime = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$9.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$9) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementWorkSpecRunAttemptCount = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$10.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$10) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetWorkSpecRunAttemptCount = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$11.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$11) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetNextScheduleTimeOverride = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$12.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$12) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetWorkSpecNextScheduleTimeOverride = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$13.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$13) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfMarkWorkSpecScheduled = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$14.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$14) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetScheduledState = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$15.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$15) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$16.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$16) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementGeneration = o0;
        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl$17.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$17) o0).$init(self, arg1);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetStopReason = o0;
        return;
    }

    /** __fetchRelationshipWorkProgressAsandroidxWorkData(Ljava/util/HashMap;)V */
    public static void __fetchRelationshipWorkProgressAsandroidxWorkData(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.HashMap) arg1).keySet();
                    i1 = ((api.java.util.Set) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.java.util.HashMap) arg1).size();
                    i2 = 999;
                    i3 = 0;
                    o3 = null;
                    if (i1 <= i2) { block = 11; continue; }
                case 3:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(i2);
                    o0 = ((api.java.util.Set) o0).iterator();
                case 4:
                    i4 = i3;
                case 5:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 8; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = ((api.java.util.HashMap) arg1).get(o5);
                    o6 = bridge.Runtime.cast(o6, api.java.util.ArrayList.class);
                    ((api.java.util.HashMap) o1).put(o5, o6);
                    i4 = i4 + 1;
                    if (i4 != i2) { block = 5; continue; }
                case 7:
                    ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__fetchRelationshipWorkProgressAsandroidxWorkData(o1);
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(i2);
                    block = 4; continue;
                case 8:
                    if (i4 <= 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__fetchRelationshipWorkProgressAsandroidxWorkData(o1);
                case 10:
                    return;
                case 11:
                    o1 = api.androidx.room.util.StringUtil.newStringBuilder();
                    o2 = "SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.util.Set) o0).size();
                    api.androidx.room.util.StringUtil.appendPlaceholders(o1, i2);
                    o4 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.androidx.room.RoomSQLiteQuery.acquire(o1, i2);
                    o0 = ((api.java.util.Set) o0).iterator();
                    i2 = 1;
                case 12:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 17; continue; }
                case 13:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (o4 != null) { block = 15; continue; }
                case 14:
                    ((api.androidx.room.RoomSQLiteQuery) o1).bindNull(i2);
                    block = 16; continue;
                case 15:
                    ((api.androidx.room.RoomSQLiteQuery) o1).bindString(i2, o4);
                case 16:
                    i2 = i2 + 1;
                    block = 12; continue;
                case 17:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    i2 = 0;
                    o2 = null;
                    o0 = api.androidx.room.util.DBUtil.query(o0, o1, i3, o2);
                case 18:
                    try {
                        o1 = "work_spec_id";
                        i1 = api.androidx.room.util.CursorUtil.getColumnIndex(o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 19:
                    i4 = -1;
                    if (i1 != i4) { block = 21; continue; }
                case 20:
                    ((api.android.database.Cursor) o0).close();
                    return;
                case 21:
                    try {
                        i4 = ((api.android.database.Cursor) o0).moveToNext();
                        if (i4 == 0) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 22:
                    try {
                        o4 = ((api.android.database.Cursor) o0).getString(i1);
                        o4 = ((api.java.util.HashMap) arg1).get(o4);
                        o4 = bridge.Runtime.cast(o4, api.java.util.ArrayList.class);
                        if (o4 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 23:
                    try {
                        i5 = ((api.android.database.Cursor) o0).isNull(i3);
                        if (i5 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 24:
                    try {
                        o5 = o2;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 25:
                    try {
                        o5 = ((api.android.database.Cursor) o0).getBlob(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 26:
                    try {
                        o5 = api.androidx.work.Data.fromByteArray(o5);
                        ((api.java.util.ArrayList) o4).add(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 27:
                    block = 21; continue;
                case 28:
                    arg1 = caughtError;
                    block = 30; continue;
                case 29:
                    ((api.android.database.Cursor) o0).close();
                    return;
                case 30:
                    ((api.android.database.Cursor) o0).close();
                    throw (Throwable) arg1;
            }
        }
    }

    /** __fetchRelationshipWorkTagAsjavaLangString(Ljava/util/HashMap;)V */
    public static void __fetchRelationshipWorkTagAsjavaLangString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.HashMap) arg1).keySet();
                    i1 = ((api.java.util.Set) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.java.util.HashMap) arg1).size();
                    i2 = 999;
                    i3 = 0;
                    o3 = null;
                    if (i1 <= i2) { block = 11; continue; }
                case 3:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(i2);
                    o0 = ((api.java.util.Set) o0).iterator();
                case 4:
                    i4 = i3;
                case 5:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 8; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = ((api.java.util.HashMap) arg1).get(o5);
                    o6 = bridge.Runtime.cast(o6, api.java.util.ArrayList.class);
                    ((api.java.util.HashMap) o1).put(o5, o6);
                    i4 = i4 + 1;
                    if (i4 != i2) { block = 5; continue; }
                case 7:
                    ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__fetchRelationshipWorkTagAsjavaLangString(o1);
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(i2);
                    block = 4; continue;
                case 8:
                    if (i4 <= 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__fetchRelationshipWorkTagAsjavaLangString(o1);
                case 10:
                    return;
                case 11:
                    o1 = api.androidx.room.util.StringUtil.newStringBuilder();
                    o2 = "SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.util.Set) o0).size();
                    api.androidx.room.util.StringUtil.appendPlaceholders(o1, i2);
                    o4 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.androidx.room.RoomSQLiteQuery.acquire(o1, i2);
                    o0 = ((api.java.util.Set) o0).iterator();
                    i2 = 1;
                case 12:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 17; continue; }
                case 13:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (o4 != null) { block = 15; continue; }
                case 14:
                    ((api.androidx.room.RoomSQLiteQuery) o1).bindNull(i2);
                    block = 16; continue;
                case 15:
                    ((api.androidx.room.RoomSQLiteQuery) o1).bindString(i2, o4);
                case 16:
                    i2 = i2 + 1;
                    block = 12; continue;
                case 17:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    i2 = 0;
                    o2 = null;
                    o0 = api.androidx.room.util.DBUtil.query(o0, o1, i3, o2);
                case 18:
                    try {
                        o1 = "work_spec_id";
                        i1 = api.androidx.room.util.CursorUtil.getColumnIndex(o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 19:
                    i4 = -1;
                    if (i1 != i4) { block = 21; continue; }
                case 20:
                    ((api.android.database.Cursor) o0).close();
                    return;
                case 21:
                    try {
                        i4 = ((api.android.database.Cursor) o0).moveToNext();
                        if (i4 == 0) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 22:
                    try {
                        o4 = ((api.android.database.Cursor) o0).getString(i1);
                        o4 = ((api.java.util.HashMap) arg1).get(o4);
                        o4 = bridge.Runtime.cast(o4, api.java.util.ArrayList.class);
                        if (o4 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 23:
                    try {
                        i5 = ((api.android.database.Cursor) o0).isNull(i3);
                        if (i5 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 24:
                    try {
                        o5 = o2;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 25:
                    try {
                        o5 = ((api.android.database.Cursor) o0).getString(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 26:
                    try {
                        ((api.java.util.ArrayList) o4).add(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 27:
                    block = 21; continue;
                case 28:
                    arg1 = caughtError;
                    block = 30; continue;
                case 29:
                    ((api.android.database.Cursor) o0).close();
                    return;
                case 30:
                    ((api.android.database.Cursor) o0).close();
                    throw (Throwable) arg1;
            }
        }
    }

    /** access$000(Landroidx/work/impl/model/WorkSpecDao_Impl;)Landroidx/room/RoomDatabase; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) arg1).__db;
        return arg1;
    }

    /** access$100(Landroidx/work/impl/model/WorkSpecDao_Impl;Ljava/util/HashMap;)V */
    public static void access$100(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) arg1).__fetchRelationshipWorkTagAsjavaLangString(arg2);
        return;
    }

    /** access$200(Landroidx/work/impl/model/WorkSpecDao_Impl;Ljava/util/HashMap;)V */
    public static void access$200(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpecDao_Impl) arg1).__fetchRelationshipWorkProgressAsandroidxWorkData(arg2);
        return;
    }

    /** getRequiredConverters()Ljava/util/List; */
    public static Object getRequiredConverters() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        return o0;
    }

    /** countNonFinishedContentUriTriggerWorkers()I */
    public static int countNonFinishedContentUriTriggerWorkers(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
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
                    o3 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)";
                    i3 = 0;
                    o3 = null;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    o4 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o4).assertNotSuspendingTransaction();
                    o4 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    o1 = api.androidx.room.util.DBUtil.query(o4, o2, i3, o1);
                case 4:
                    try {
                        i4 = ((api.android.database.Cursor) o1).moveToFirst();
                        if (i4 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i3 = ((api.android.database.Cursor) o1).getInt(i3);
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
                    o3 = caughtError;
                    block = 15; continue;
                case 8:
                    o3 = caughtError;
                    block = 12; continue;
                case 9:
                    ((api.android.database.Cursor) o1).close();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o1 = api.io.sentry.SpanStatus.OK;
                    ((api.io.sentry.ISpan) o0).h(o1);
                case 11:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    return i3;
                case 12:
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    try {
                        o4 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o4);
                        ((api.io.sentry.ISpan) o0).g(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    ((api.android.database.Cursor) o1).close();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.io.sentry.ISpan) o0).j();
                case 17:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    throw (Throwable) o3;
            }
        }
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
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfDelete;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(i2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(i2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfDelete;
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfDelete;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getAllEligibleWorkSpecsForScheduling(I)Ljava/util/List; */
    public static Object getAllEligibleWorkSpecsForScheduling(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o33 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o48 = null, o50 = null, o59 = null, o60 = null, o67 = null, o68 = null, o69 = null, o70 = null, o71 = null, o72 = null, o77 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i36 = 0, i38 = 0, i39 = 0, i49 = 0, i59 = 0, i61 = 0, i62 = 0, i65 = 0, i66 = 0, i69 = 0, i70 = 0, i71 = 0, i72 = 0;
        long l6 = 0L, l42 = 0L, l44 = 0L, l46 = 0L, l51 = 0L, l53 = 0L, l55 = 0L, l57 = 0L, l63 = 0L, l73 = 0L, l75 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = api.io.sentry.Sentry.q();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o3 = "db";
                    o4 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o3, o4);
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = o2;
                case 3:
                    o0 = "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?";
                    i4 = 1;
                    o5 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i4);
                    i0 = arg1;
                    l6 = (long) i0;
                    ((api.androidx.room.RoomSQLiteQuery) o5).bindLong(i4, l6);
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    i6 = 0;
                    o6 = null;
                    o7 = api.androidx.room.util.DBUtil.query(o0, o5, i6, o2);
                case 4:
                    try {
                        o0 = "id";
                        i0 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o0);
                        o8 = "state";
                        i8 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o8);
                        o9 = "worker_class_name";
                        i9 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o9);
                        o10 = "input_merger_class_name";
                        i10 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o10);
                        o11 = "input";
                        i11 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o11);
                        o12 = "output";
                        i12 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o12);
                        o13 = "initial_delay";
                        i13 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o13);
                        o14 = "interval_duration";
                        i14 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o14);
                        o15 = "flex_duration";
                        i15 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o15);
                        o2 = "run_attempt_count";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        o4 = "backoff_policy";
                        i4 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o4);
                        o6 = "backoff_delay_duration";
                        i6 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o6);
                        o1 = "last_enqueue_time";
                        i1 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 53; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 5:
                    o16 = o5;
                case 6:
                    try {
                        o5 = "minimum_retention_duration";
                        i5 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 51; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 7:
                    o17 = o3;
                case 8:
                    try {
                        o3 = "schedule_requested_at";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i18 = i3;
                        o3 = "run_in_foreground";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i19 = i3;
                        o3 = "out_of_quota_policy";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i20 = i3;
                        o3 = "period_count";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i21 = i3;
                        o3 = "generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i22 = i3;
                        o3 = "next_schedule_time_override";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i23 = i3;
                        o3 = "next_schedule_time_override_generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i24 = i3;
                        o3 = "stop_reason";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i25 = i3;
                        o3 = "required_network_type";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i26 = i3;
                        o3 = "requires_charging";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i27 = i3;
                        o3 = "requires_device_idle";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i28 = i3;
                        o3 = "requires_battery_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i29 = i3;
                        o3 = "requires_storage_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i30 = i3;
                        o3 = "trigger_content_update_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i31 = i3;
                        o3 = "trigger_max_content_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i32 = i3;
                        o3 = "content_uri_triggers";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i33 = i3;
                        o3 = api.java.util.ArrayList.$allocate();
                        i34 = i5;
                        i5 = ((api.android.database.Cursor) o7).getCount();
                        ((api.java.util.ArrayList) o3).$init(i5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 9:
                    try {
                        i5 = ((api.android.database.Cursor) o7).moveToNext();
                        if (i5 == 0) { block = 47; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 10:
                    try {
                        i5 = ((api.android.database.Cursor) o7).isNull(i0);
                        if (i5 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 11:
                    try {
                        i36 = 0;
                        o36 = null;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 12:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getString(i0);
                        o36 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 13:
                    try {
                        i5 = ((api.android.database.Cursor) o7).getInt(i8);
                        o37 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i5);
                        i5 = ((api.android.database.Cursor) o7).isNull(i9);
                        if (i5 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 14:
                    try {
                        i38 = 0;
                        o38 = null;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 15:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getString(i9);
                        o38 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 16:
                    try {
                        i5 = ((api.android.database.Cursor) o7).isNull(i10);
                        if (i5 == 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 17:
                    try {
                        i39 = 0;
                        o39 = null;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 18:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getString(i10);
                        o39 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 19:
                    try {
                        i5 = ((api.android.database.Cursor) o7).isNull(i11);
                        if (i5 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 20:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 21:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getBlob(i11);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 22:
                    try {
                        o40 = api.androidx.work.Data.fromByteArray(o5);
                        i5 = ((api.android.database.Cursor) o7).isNull(i12);
                        if (i5 == 0) { block = 24; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 23:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 24:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getBlob(i12);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 25:
                    try {
                        o41 = api.androidx.work.Data.fromByteArray(o5);
                        l42 = ((api.android.database.Cursor) o7).getLong(i13);
                        l44 = ((api.android.database.Cursor) o7).getLong(i14);
                        l46 = ((api.android.database.Cursor) o7).getLong(i15);
                        i49 = ((api.android.database.Cursor) o7).getInt(i2);
                        i5 = ((api.android.database.Cursor) o7).getInt(i4);
                        o50 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i5);
                        l51 = ((api.android.database.Cursor) o7).getLong(i6);
                        l53 = ((api.android.database.Cursor) o7).getLong(i1);
                        i5 = i34;
                        l55 = ((api.android.database.Cursor) o7).getLong(i5);
                        i34 = i0;
                        i0 = i18;
                        l57 = ((api.android.database.Cursor) o7).getLong(i0);
                        i18 = i0;
                        i0 = i19;
                        i19 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i19 == 0) { block = 27; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 26:
                    try {
                        i19 = i0;
                        i0 = i20;
                        i59 = 1;
                        block = 28; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 27:
                    try {
                        i19 = i0;
                        i0 = i20;
                        i59 = 0;
                        o59 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 28:
                    try {
                        i20 = ((api.android.database.Cursor) o7).getInt(i0);
                        o60 = api.androidx.work.impl.model.WorkTypeConverters.intToOutOfQuotaPolicy(i20);
                        i20 = i0;
                        i0 = i21;
                        i61 = ((api.android.database.Cursor) o7).getInt(i0);
                        i21 = i0;
                        i0 = i22;
                        i62 = ((api.android.database.Cursor) o7).getInt(i0);
                        i22 = i0;
                        i0 = i23;
                        l63 = ((api.android.database.Cursor) o7).getLong(i0);
                        i23 = i0;
                        i0 = i24;
                        i65 = ((api.android.database.Cursor) o7).getInt(i0);
                        i24 = i0;
                        i0 = i25;
                        i66 = ((api.android.database.Cursor) o7).getInt(i0);
                        i25 = i0;
                        i0 = i26;
                        i26 = ((api.android.database.Cursor) o7).getInt(i0);
                        o68 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i26);
                        i26 = i0;
                        i0 = i27;
                        i27 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i27 == 0) { block = 30; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 29:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = 1;
                        block = 31; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 30:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = 0;
                        o69 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 31:
                    try {
                        i28 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i28 == 0) { block = 33; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 32:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = 1;
                        block = 34; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 33:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = 0;
                        o70 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 34:
                    try {
                        i29 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i29 == 0) { block = 36; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 35:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = 1;
                        block = 37; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 36:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = 0;
                        o71 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 37:
                    try {
                        i30 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i30 == 0) { block = 39; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 38:
                    try {
                        i30 = i0;
                        i0 = i31;
                        i72 = 1;
                        block = 40; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 39:
                    try {
                        i30 = i0;
                        i0 = i31;
                        i72 = 0;
                        o72 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 40:
                    try {
                        l73 = ((api.android.database.Cursor) o7).getLong(i0);
                        i31 = i0;
                        i0 = i32;
                        l75 = ((api.android.database.Cursor) o7).getLong(i0);
                        i32 = i0;
                        i0 = i33;
                        i33 = ((api.android.database.Cursor) o7).isNull(i0);
                        if (i33 == 0) { block = 42; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 41:
                    try {
                        i33 = 0;
                        o33 = null;
                        block = 43; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 42:
                    try {
                        o33 = ((api.android.database.Cursor) o7).getBlob(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 43:
                    try {
                        o77 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o33);
                        o48 = api.androidx.work.Constraints.$allocate();
                        o67 = o48;
                        ((api.androidx.work.Constraints) o67).$init(o68, i69, i70, i71, i72, l73, l75, o77);
                        i33 = i0;
                        o0 = api.androidx.work.impl.model.WorkSpec.$allocate();
                        o35 = o0;
                        ((api.androidx.work.impl.model.WorkSpec) o35).$init(o36, o37, o38, o39, o40, o41, l42, l44, l46, o48, i49, o50, l51, l53, l55, l57, i59, o60, i61, i62, l63, i65, i66);
                        ((api.java.util.List) o3).add(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 44:
                    i0 = i34;
                    i34 = i5;
                    block = 9; continue;
                case 45:
                    o0 = caughtError;
                    o2 = o17;
                    block = 58; continue;
                case 46:
                    o0 = caughtError;
                    o2 = o17;
                    block = 54; continue;
                case 47:
                    ((api.android.database.Cursor) o7).close();
                    if (o17 == null) { block = 49; continue; }
                case 48:
                    o0 = api.io.sentry.SpanStatus.OK;
                    o2 = o17;
                    ((api.io.sentry.ISpan) o2).h(o0);
                case 49:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    return o3;
                case 50:
                    o0 = caughtError;
                    o2 = o3;
                    block = 58; continue;
                case 51:
                    o0 = caughtError;
                    o2 = o3;
                    block = 54; continue;
                case 52:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                    block = 58; continue;
                case 53:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                case 54:
                    if (o2 == null) { block = 57; continue; }
                case 55:
                    try {
                        o1 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o2).a(o1);
                        ((api.io.sentry.ISpan) o2).g(o0);
                        block = 57; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 56:
                    try {
                        o0 = caughtError;
                        block = 58; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 57:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 58:
                    ((api.android.database.Cursor) o7).close();
                    if (o2 == null) { block = 60; continue; }
                case 59:
                    ((api.io.sentry.ISpan) o2).j();
                case 60:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    throw (Throwable) o0;
            }
        }
    }

    /** getAllUnfinishedWork()Ljava/util/List; */
    public static Object getAllUnfinishedWork(Object self) throws Throwable {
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
                    o3 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)";
                    i3 = 0;
                    o3 = null;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    o4 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o4).assertNotSuspendingTransaction();
                    o4 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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

    /** getAllWorkSpecIds()Ljava/util/List; */
    public static Object getAllWorkSpecIds(Object self) throws Throwable {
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
                    o3 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT id FROM workspec";
                    i3 = 0;
                    o3 = null;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    o4 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o4).assertNotSuspendingTransaction();
                    o4 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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

    /** getAllWorkSpecIdsLiveData()Landroidx/lifecycle/LiveData; */
    public static Object getAllWorkSpecIdsLiveData(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        o0 = "SELECT id FROM workspec";
        i1 = 0;
        o1 = null;
        o0 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i1);
        o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
        o1 = ((api.androidx.room.RoomDatabase) o1).getInvalidationTracker();
        o2 = "workspec";
        o2 = new api.java.lang.String[] {(api.java.lang.String) o2};
        o3 = api.androidx.work.impl.model.WorkSpecDao_Impl$18.$allocate();
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$18) o3).$init(self, o0);
        i0 = 1;
        o0 = ((api.androidx.room.InvalidationTracker) o1).createLiveData(o2, i0, o3);
        return o0;
    }

    /** getEligibleWorkForScheduling(I)Ljava/util/List; */
    public static Object getEligibleWorkForScheduling(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o33 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o48 = null, o50 = null, o59 = null, o60 = null, o67 = null, o68 = null, o69 = null, o70 = null, o71 = null, o72 = null, o77 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i36 = 0, i38 = 0, i39 = 0, i49 = 0, i59 = 0, i61 = 0, i62 = 0, i65 = 0, i66 = 0, i69 = 0, i70 = 0, i71 = 0, i72 = 0;
        long l6 = 0L, l42 = 0L, l44 = 0L, l46 = 0L, l51 = 0L, l53 = 0L, l55 = 0L, l57 = 0L, l63 = 0L, l73 = 0L, l75 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = api.io.sentry.Sentry.q();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o3 = "db";
                    o4 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o3, o4);
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = o2;
                case 3:
                    o0 = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))";
                    i4 = 1;
                    o5 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i4);
                    i0 = arg1;
                    l6 = (long) i0;
                    ((api.androidx.room.RoomSQLiteQuery) o5).bindLong(i4, l6);
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    i6 = 0;
                    o6 = null;
                    o7 = api.androidx.room.util.DBUtil.query(o0, o5, i6, o2);
                case 4:
                    try {
                        o0 = "id";
                        i0 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o0);
                        o8 = "state";
                        i8 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o8);
                        o9 = "worker_class_name";
                        i9 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o9);
                        o10 = "input_merger_class_name";
                        i10 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o10);
                        o11 = "input";
                        i11 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o11);
                        o12 = "output";
                        i12 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o12);
                        o13 = "initial_delay";
                        i13 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o13);
                        o14 = "interval_duration";
                        i14 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o14);
                        o15 = "flex_duration";
                        i15 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o15);
                        o2 = "run_attempt_count";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        o4 = "backoff_policy";
                        i4 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o4);
                        o6 = "backoff_delay_duration";
                        i6 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o6);
                        o1 = "last_enqueue_time";
                        i1 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 53; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 5:
                    o16 = o5;
                case 6:
                    try {
                        o5 = "minimum_retention_duration";
                        i5 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 51; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 7:
                    o17 = o3;
                case 8:
                    try {
                        o3 = "schedule_requested_at";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i18 = i3;
                        o3 = "run_in_foreground";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i19 = i3;
                        o3 = "out_of_quota_policy";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i20 = i3;
                        o3 = "period_count";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i21 = i3;
                        o3 = "generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i22 = i3;
                        o3 = "next_schedule_time_override";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i23 = i3;
                        o3 = "next_schedule_time_override_generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i24 = i3;
                        o3 = "stop_reason";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i25 = i3;
                        o3 = "required_network_type";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i26 = i3;
                        o3 = "requires_charging";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i27 = i3;
                        o3 = "requires_device_idle";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i28 = i3;
                        o3 = "requires_battery_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i29 = i3;
                        o3 = "requires_storage_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i30 = i3;
                        o3 = "trigger_content_update_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i31 = i3;
                        o3 = "trigger_max_content_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i32 = i3;
                        o3 = "content_uri_triggers";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i33 = i3;
                        o3 = api.java.util.ArrayList.$allocate();
                        i34 = i5;
                        i5 = ((api.android.database.Cursor) o7).getCount();
                        ((api.java.util.ArrayList) o3).$init(i5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 9:
                    try {
                        i5 = ((api.android.database.Cursor) o7).moveToNext();
                        if (i5 == 0) { block = 47; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 10:
                    try {
                        i5 = ((api.android.database.Cursor) o7).isNull(i0);
                        if (i5 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 11:
                    try {
                        i36 = 0;
                        o36 = null;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 12:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getString(i0);
                        o36 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 13:
                    try {
                        i5 = ((api.android.database.Cursor) o7).getInt(i8);
                        o37 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i5);
                        i5 = ((api.android.database.Cursor) o7).isNull(i9);
                        if (i5 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 14:
                    try {
                        i38 = 0;
                        o38 = null;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 15:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getString(i9);
                        o38 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 16:
                    try {
                        i5 = ((api.android.database.Cursor) o7).isNull(i10);
                        if (i5 == 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 17:
                    try {
                        i39 = 0;
                        o39 = null;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 18:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getString(i10);
                        o39 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 19:
                    try {
                        i5 = ((api.android.database.Cursor) o7).isNull(i11);
                        if (i5 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 20:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 21:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getBlob(i11);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 22:
                    try {
                        o40 = api.androidx.work.Data.fromByteArray(o5);
                        i5 = ((api.android.database.Cursor) o7).isNull(i12);
                        if (i5 == 0) { block = 24; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 23:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 24:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getBlob(i12);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 25:
                    try {
                        o41 = api.androidx.work.Data.fromByteArray(o5);
                        l42 = ((api.android.database.Cursor) o7).getLong(i13);
                        l44 = ((api.android.database.Cursor) o7).getLong(i14);
                        l46 = ((api.android.database.Cursor) o7).getLong(i15);
                        i49 = ((api.android.database.Cursor) o7).getInt(i2);
                        i5 = ((api.android.database.Cursor) o7).getInt(i4);
                        o50 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i5);
                        l51 = ((api.android.database.Cursor) o7).getLong(i6);
                        l53 = ((api.android.database.Cursor) o7).getLong(i1);
                        i5 = i34;
                        l55 = ((api.android.database.Cursor) o7).getLong(i5);
                        i34 = i0;
                        i0 = i18;
                        l57 = ((api.android.database.Cursor) o7).getLong(i0);
                        i18 = i0;
                        i0 = i19;
                        i19 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i19 == 0) { block = 27; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 26:
                    try {
                        i19 = i0;
                        i0 = i20;
                        i59 = 1;
                        block = 28; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 27:
                    try {
                        i19 = i0;
                        i0 = i20;
                        i59 = 0;
                        o59 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 28:
                    try {
                        i20 = ((api.android.database.Cursor) o7).getInt(i0);
                        o60 = api.androidx.work.impl.model.WorkTypeConverters.intToOutOfQuotaPolicy(i20);
                        i20 = i0;
                        i0 = i21;
                        i61 = ((api.android.database.Cursor) o7).getInt(i0);
                        i21 = i0;
                        i0 = i22;
                        i62 = ((api.android.database.Cursor) o7).getInt(i0);
                        i22 = i0;
                        i0 = i23;
                        l63 = ((api.android.database.Cursor) o7).getLong(i0);
                        i23 = i0;
                        i0 = i24;
                        i65 = ((api.android.database.Cursor) o7).getInt(i0);
                        i24 = i0;
                        i0 = i25;
                        i66 = ((api.android.database.Cursor) o7).getInt(i0);
                        i25 = i0;
                        i0 = i26;
                        i26 = ((api.android.database.Cursor) o7).getInt(i0);
                        o68 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i26);
                        i26 = i0;
                        i0 = i27;
                        i27 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i27 == 0) { block = 30; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 29:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = 1;
                        block = 31; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 30:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = 0;
                        o69 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 31:
                    try {
                        i28 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i28 == 0) { block = 33; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 32:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = 1;
                        block = 34; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 33:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = 0;
                        o70 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 34:
                    try {
                        i29 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i29 == 0) { block = 36; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 35:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = 1;
                        block = 37; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 36:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = 0;
                        o71 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 37:
                    try {
                        i30 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i30 == 0) { block = 39; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 38:
                    try {
                        i30 = i0;
                        i0 = i31;
                        i72 = 1;
                        block = 40; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 39:
                    try {
                        i30 = i0;
                        i0 = i31;
                        i72 = 0;
                        o72 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 40:
                    try {
                        l73 = ((api.android.database.Cursor) o7).getLong(i0);
                        i31 = i0;
                        i0 = i32;
                        l75 = ((api.android.database.Cursor) o7).getLong(i0);
                        i32 = i0;
                        i0 = i33;
                        i33 = ((api.android.database.Cursor) o7).isNull(i0);
                        if (i33 == 0) { block = 42; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 41:
                    try {
                        i33 = 0;
                        o33 = null;
                        block = 43; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 42:
                    try {
                        o33 = ((api.android.database.Cursor) o7).getBlob(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 43:
                    try {
                        o77 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o33);
                        o48 = api.androidx.work.Constraints.$allocate();
                        o67 = o48;
                        ((api.androidx.work.Constraints) o67).$init(o68, i69, i70, i71, i72, l73, l75, o77);
                        i33 = i0;
                        o0 = api.androidx.work.impl.model.WorkSpec.$allocate();
                        o35 = o0;
                        ((api.androidx.work.impl.model.WorkSpec) o35).$init(o36, o37, o38, o39, o40, o41, l42, l44, l46, o48, i49, o50, l51, l53, l55, l57, i59, o60, i61, i62, l63, i65, i66);
                        ((api.java.util.List) o3).add(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 44:
                    i0 = i34;
                    i34 = i5;
                    block = 9; continue;
                case 45:
                    o0 = caughtError;
                    o2 = o17;
                    block = 58; continue;
                case 46:
                    o0 = caughtError;
                    o2 = o17;
                    block = 54; continue;
                case 47:
                    ((api.android.database.Cursor) o7).close();
                    if (o17 == null) { block = 49; continue; }
                case 48:
                    o0 = api.io.sentry.SpanStatus.OK;
                    o2 = o17;
                    ((api.io.sentry.ISpan) o2).h(o0);
                case 49:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    return o3;
                case 50:
                    o0 = caughtError;
                    o2 = o3;
                    block = 58; continue;
                case 51:
                    o0 = caughtError;
                    o2 = o3;
                    block = 54; continue;
                case 52:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                    block = 58; continue;
                case 53:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                case 54:
                    if (o2 == null) { block = 57; continue; }
                case 55:
                    try {
                        o1 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o2).a(o1);
                        ((api.io.sentry.ISpan) o2).g(o0);
                        block = 57; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 56:
                    try {
                        o0 = caughtError;
                        block = 58; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 57:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 58:
                    ((api.android.database.Cursor) o7).close();
                    if (o2 == null) { block = 60; continue; }
                case 59:
                    ((api.io.sentry.ISpan) o2).j();
                case 60:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    throw (Throwable) o0;
            }
        }
    }

    /** getEligibleWorkForSchedulingWithContentUris()Ljava/util/List; */
    public static Object getEligibleWorkForSchedulingWithContentUris(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o33 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o48 = null, o50 = null, o59 = null, o60 = null, o67 = null, o68 = null, o69 = null, o70 = null, o71 = null, o72 = null, o77 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i38 = 0, i39 = 0, i49 = 0, i59 = 0, i61 = 0, i62 = 0, i65 = 0, i66 = 0, i69 = 0, i70 = 0, i71 = 0, i72 = 0;
        long l42 = 0L, l44 = 0L, l46 = 0L, l51 = 0L, l53 = 0L, l55 = 0L, l57 = 0L, l63 = 0L, l73 = 0L, l75 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = api.io.sentry.Sentry.q();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o3 = "db";
                    o4 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o3, o4);
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = o2;
                case 3:
                    o0 = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time";
                    i4 = 0;
                    o4 = null;
                    o5 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i4);
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    o6 = api.androidx.room.util.DBUtil.query(o0, o5, i4, o2);
                case 4:
                    try {
                        o0 = "id";
                        i0 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o0);
                        o7 = "state";
                        i7 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o7);
                        o8 = "worker_class_name";
                        i8 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o8);
                        o9 = "input_merger_class_name";
                        i9 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o9);
                        o10 = "input";
                        i10 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o10);
                        o11 = "output";
                        i11 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o11);
                        o12 = "initial_delay";
                        i12 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o12);
                        o13 = "interval_duration";
                        i13 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o13);
                        o14 = "flex_duration";
                        i14 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o14);
                        o15 = "run_attempt_count";
                        i15 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o15);
                        o2 = "backoff_policy";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o2);
                        o4 = "backoff_delay_duration";
                        i4 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o4);
                        o1 = "last_enqueue_time";
                        i1 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 53; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 5:
                    o16 = o5;
                case 6:
                    try {
                        o5 = "minimum_retention_duration";
                        i5 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 51; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 7:
                    o17 = o3;
                case 8:
                    try {
                        o3 = "schedule_requested_at";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i18 = i3;
                        o3 = "run_in_foreground";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i19 = i3;
                        o3 = "out_of_quota_policy";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i20 = i3;
                        o3 = "period_count";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i21 = i3;
                        o3 = "generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i22 = i3;
                        o3 = "next_schedule_time_override";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i23 = i3;
                        o3 = "next_schedule_time_override_generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i24 = i3;
                        o3 = "stop_reason";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i25 = i3;
                        o3 = "required_network_type";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i26 = i3;
                        o3 = "requires_charging";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i27 = i3;
                        o3 = "requires_device_idle";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i28 = i3;
                        o3 = "requires_battery_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i29 = i3;
                        o3 = "requires_storage_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i30 = i3;
                        o3 = "trigger_content_update_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i31 = i3;
                        o3 = "trigger_max_content_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i32 = i3;
                        o3 = "content_uri_triggers";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i33 = i3;
                        o3 = api.java.util.ArrayList.$allocate();
                        i34 = i5;
                        i5 = ((api.android.database.Cursor) o6).getCount();
                        ((api.java.util.ArrayList) o3).$init(i5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 9:
                    try {
                        i5 = ((api.android.database.Cursor) o6).moveToNext();
                        if (i5 == 0) { block = 47; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 10:
                    try {
                        i5 = ((api.android.database.Cursor) o6).isNull(i0);
                        if (i5 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 11:
                    try {
                        i36 = 0;
                        o36 = null;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 12:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getString(i0);
                        o36 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 13:
                    try {
                        i5 = ((api.android.database.Cursor) o6).getInt(i7);
                        o37 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i5);
                        i5 = ((api.android.database.Cursor) o6).isNull(i8);
                        if (i5 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 14:
                    try {
                        i38 = 0;
                        o38 = null;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 15:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getString(i8);
                        o38 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 16:
                    try {
                        i5 = ((api.android.database.Cursor) o6).isNull(i9);
                        if (i5 == 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 17:
                    try {
                        i39 = 0;
                        o39 = null;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 18:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getString(i9);
                        o39 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 19:
                    try {
                        i5 = ((api.android.database.Cursor) o6).isNull(i10);
                        if (i5 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 20:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 21:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getBlob(i10);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 22:
                    try {
                        o40 = api.androidx.work.Data.fromByteArray(o5);
                        i5 = ((api.android.database.Cursor) o6).isNull(i11);
                        if (i5 == 0) { block = 24; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 23:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 24:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getBlob(i11);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 25:
                    try {
                        o41 = api.androidx.work.Data.fromByteArray(o5);
                        l42 = ((api.android.database.Cursor) o6).getLong(i12);
                        l44 = ((api.android.database.Cursor) o6).getLong(i13);
                        l46 = ((api.android.database.Cursor) o6).getLong(i14);
                        i49 = ((api.android.database.Cursor) o6).getInt(i15);
                        i5 = ((api.android.database.Cursor) o6).getInt(i2);
                        o50 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i5);
                        l51 = ((api.android.database.Cursor) o6).getLong(i4);
                        l53 = ((api.android.database.Cursor) o6).getLong(i1);
                        i5 = i34;
                        l55 = ((api.android.database.Cursor) o6).getLong(i5);
                        i34 = i0;
                        i0 = i18;
                        l57 = ((api.android.database.Cursor) o6).getLong(i0);
                        i18 = i0;
                        i0 = i19;
                        i19 = ((api.android.database.Cursor) o6).getInt(i0);
                        i35 = 1;
                        if (i19 == 0) { block = 27; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 26:
                    try {
                        i19 = i0;
                        i0 = i20;
                        i59 = i35;
                        block = 28; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 27:
                    try {
                        i19 = i0;
                        i0 = i20;
                        i59 = 0;
                        o59 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 28:
                    try {
                        i20 = ((api.android.database.Cursor) o6).getInt(i0);
                        o60 = api.androidx.work.impl.model.WorkTypeConverters.intToOutOfQuotaPolicy(i20);
                        i20 = i0;
                        i0 = i21;
                        i61 = ((api.android.database.Cursor) o6).getInt(i0);
                        i21 = i0;
                        i0 = i22;
                        i62 = ((api.android.database.Cursor) o6).getInt(i0);
                        i22 = i0;
                        i0 = i23;
                        l63 = ((api.android.database.Cursor) o6).getLong(i0);
                        i23 = i0;
                        i0 = i24;
                        i65 = ((api.android.database.Cursor) o6).getInt(i0);
                        i24 = i0;
                        i0 = i25;
                        i66 = ((api.android.database.Cursor) o6).getInt(i0);
                        i25 = i0;
                        i0 = i26;
                        i26 = ((api.android.database.Cursor) o6).getInt(i0);
                        o68 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i26);
                        i26 = i0;
                        i0 = i27;
                        i27 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i27 == 0) { block = 30; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 29:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = i35;
                        block = 31; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 30:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = 0;
                        o69 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 31:
                    try {
                        i28 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i28 == 0) { block = 33; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 32:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = i35;
                        block = 34; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 33:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = 0;
                        o70 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 34:
                    try {
                        i29 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i29 == 0) { block = 36; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 35:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = i35;
                        block = 37; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 36:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = 0;
                        o71 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 37:
                    try {
                        i30 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i30 == 0) { block = 39; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 38:
                    try {
                        i30 = i0;
                        i0 = i31;
                        i72 = i35;
                        block = 40; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 39:
                    try {
                        i30 = i0;
                        i0 = i31;
                        i72 = 0;
                        o72 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 40:
                    try {
                        l73 = ((api.android.database.Cursor) o6).getLong(i0);
                        i31 = i0;
                        i0 = i32;
                        l75 = ((api.android.database.Cursor) o6).getLong(i0);
                        i32 = i0;
                        i0 = i33;
                        i33 = ((api.android.database.Cursor) o6).isNull(i0);
                        if (i33 == 0) { block = 42; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 41:
                    try {
                        i33 = 0;
                        o33 = null;
                        block = 43; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 42:
                    try {
                        o33 = ((api.android.database.Cursor) o6).getBlob(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 43:
                    try {
                        o77 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o33);
                        o48 = api.androidx.work.Constraints.$allocate();
                        o67 = o48;
                        ((api.androidx.work.Constraints) o67).$init(o68, i69, i70, i71, i72, l73, l75, o77);
                        i33 = i0;
                        o0 = api.androidx.work.impl.model.WorkSpec.$allocate();
                        o35 = o0;
                        ((api.androidx.work.impl.model.WorkSpec) o35).$init(o36, o37, o38, o39, o40, o41, l42, l44, l46, o48, i49, o50, l51, l53, l55, l57, i59, o60, i61, i62, l63, i65, i66);
                        ((api.java.util.List) o3).add(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 44:
                    i0 = i34;
                    i34 = i5;
                    block = 9; continue;
                case 45:
                    o0 = caughtError;
                    o2 = o17;
                    block = 58; continue;
                case 46:
                    o0 = caughtError;
                    o2 = o17;
                    block = 54; continue;
                case 47:
                    ((api.android.database.Cursor) o6).close();
                    if (o17 == null) { block = 49; continue; }
                case 48:
                    o0 = api.io.sentry.SpanStatus.OK;
                    o2 = o17;
                    ((api.io.sentry.ISpan) o2).h(o0);
                case 49:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    return o3;
                case 50:
                    o0 = caughtError;
                    o2 = o3;
                    block = 58; continue;
                case 51:
                    o0 = caughtError;
                    o2 = o3;
                    block = 54; continue;
                case 52:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                    block = 58; continue;
                case 53:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                case 54:
                    if (o2 == null) { block = 57; continue; }
                case 55:
                    try {
                        o1 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o2).a(o1);
                        ((api.io.sentry.ISpan) o2).g(o0);
                        block = 57; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 56:
                    try {
                        o0 = caughtError;
                        block = 58; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 57:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 58:
                    ((api.android.database.Cursor) o6).close();
                    if (o2 == null) { block = 60; continue; }
                case 59:
                    ((api.io.sentry.ISpan) o2).j();
                case 60:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    throw (Throwable) o0;
            }
        }
    }

    /** getInputsFromPrerequisites(Ljava/lang/String;)Ljava/util/List; */
    public static Object getInputsFromPrerequisites(Object self, Object arg1) throws Throwable {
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
                    o3 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)";
                    i3 = 1;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindNull(i3);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindString(i3, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).assertNotSuspendingTransaction();
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                        o5 = ((api.android.database.Cursor) arg1).getBlob(i3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        o5 = api.androidx.work.Data.fromByteArray(o5);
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

    /** getRecentlyCompletedWork(J)Ljava/util/List; */
    public static Object getRecentlyCompletedWork(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o32 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o47 = null, o49 = null, o58 = null, o59 = null, o66 = null, o67 = null, o68 = null, o69 = null, o70 = null, o71 = null, o76 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i35 = 0, i37 = 0, i38 = 0, i48 = 0, i58 = 0, i60 = 0, i61 = 0, i64 = 0, i65 = 0, i68 = 0, i69 = 0, i70 = 0, i71 = 0, iA2 = 0;
        long l6 = 0L, l41 = 0L, l43 = 0L, l45 = 0L, l50 = 0L, l52 = 0L, l54 = 0L, l56 = 0L, l62 = 0L, l72 = 0L, l74 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = api.io.sentry.Sentry.q();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o3 = "db";
                    o4 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o3, o4);
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = o2;
                case 3:
                    o0 = "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC";
                    i4 = 1;
                    o5 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i4);
                    l6 = arg1;
                    ((api.androidx.room.RoomSQLiteQuery) o5).bindLong(i4, l6);
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    i6 = 0;
                    o6 = null;
                    o7 = api.androidx.room.util.DBUtil.query(o0, o5, i6, o2);
                case 4:
                    try {
                        o0 = "id";
                        i0 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o0);
                        o8 = "state";
                        i8 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o8);
                        o9 = "worker_class_name";
                        i9 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o9);
                        o10 = "input_merger_class_name";
                        i10 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o10);
                        o11 = "input";
                        i11 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o11);
                        o12 = "output";
                        i12 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o12);
                        o13 = "initial_delay";
                        i13 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o13);
                        o14 = "interval_duration";
                        i14 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o14);
                        o15 = "flex_duration";
                        i15 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o15);
                        o2 = "run_attempt_count";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        o4 = "backoff_policy";
                        i4 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o4);
                        o6 = "backoff_delay_duration";
                        i6 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o6);
                        o1 = "last_enqueue_time";
                        i1 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 53; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 5:
                    o16 = o5;
                case 6:
                    try {
                        o5 = "minimum_retention_duration";
                        i5 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 51; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 7:
                    o17 = o3;
                case 8:
                    try {
                        o3 = "schedule_requested_at";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        iA2 = i3;
                        o3 = "run_in_foreground";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i18 = i3;
                        o3 = "out_of_quota_policy";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i19 = i3;
                        o3 = "period_count";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i20 = i3;
                        o3 = "generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i21 = i3;
                        o3 = "next_schedule_time_override";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i22 = i3;
                        o3 = "next_schedule_time_override_generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i23 = i3;
                        o3 = "stop_reason";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i24 = i3;
                        o3 = "required_network_type";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i25 = i3;
                        o3 = "requires_charging";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i26 = i3;
                        o3 = "requires_device_idle";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i27 = i3;
                        o3 = "requires_battery_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i28 = i3;
                        o3 = "requires_storage_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i29 = i3;
                        o3 = "trigger_content_update_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i30 = i3;
                        o3 = "trigger_max_content_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i31 = i3;
                        o3 = "content_uri_triggers";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        i32 = i3;
                        o3 = api.java.util.ArrayList.$allocate();
                        i33 = i5;
                        i5 = ((api.android.database.Cursor) o7).getCount();
                        ((api.java.util.ArrayList) o3).$init(i5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 9:
                    try {
                        i5 = ((api.android.database.Cursor) o7).moveToNext();
                        if (i5 == 0) { block = 47; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 10:
                    try {
                        i5 = ((api.android.database.Cursor) o7).isNull(i0);
                        if (i5 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 11:
                    try {
                        i35 = 0;
                        o35 = null;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 12:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getString(i0);
                        o35 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 13:
                    try {
                        i5 = ((api.android.database.Cursor) o7).getInt(i8);
                        o36 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i5);
                        i5 = ((api.android.database.Cursor) o7).isNull(i9);
                        if (i5 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 14:
                    try {
                        i37 = 0;
                        o37 = null;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 15:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getString(i9);
                        o37 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 16:
                    try {
                        i5 = ((api.android.database.Cursor) o7).isNull(i10);
                        if (i5 == 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 17:
                    try {
                        i38 = 0;
                        o38 = null;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 18:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getString(i10);
                        o38 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 19:
                    try {
                        i5 = ((api.android.database.Cursor) o7).isNull(i11);
                        if (i5 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 20:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 21:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getBlob(i11);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 22:
                    try {
                        o39 = api.androidx.work.Data.fromByteArray(o5);
                        i5 = ((api.android.database.Cursor) o7).isNull(i12);
                        if (i5 == 0) { block = 24; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 23:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 24:
                    try {
                        o5 = ((api.android.database.Cursor) o7).getBlob(i12);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 25:
                    try {
                        o40 = api.androidx.work.Data.fromByteArray(o5);
                        l41 = ((api.android.database.Cursor) o7).getLong(i13);
                        l43 = ((api.android.database.Cursor) o7).getLong(i14);
                        l45 = ((api.android.database.Cursor) o7).getLong(i15);
                        i48 = ((api.android.database.Cursor) o7).getInt(i2);
                        i5 = ((api.android.database.Cursor) o7).getInt(i4);
                        o49 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i5);
                        l50 = ((api.android.database.Cursor) o7).getLong(i6);
                        l52 = ((api.android.database.Cursor) o7).getLong(i1);
                        i5 = i33;
                        l54 = ((api.android.database.Cursor) o7).getLong(i5);
                        i33 = i0;
                        i0 = iA2;
                        l56 = ((api.android.database.Cursor) o7).getLong(i0);
                        iA2 = i0;
                        i0 = i18;
                        i18 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i18 == 0) { block = 27; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 26:
                    try {
                        i18 = i0;
                        i0 = i19;
                        i58 = 1;
                        block = 28; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 27:
                    try {
                        i18 = i0;
                        i0 = i19;
                        i58 = 0;
                        o58 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 28:
                    try {
                        i19 = ((api.android.database.Cursor) o7).getInt(i0);
                        o59 = api.androidx.work.impl.model.WorkTypeConverters.intToOutOfQuotaPolicy(i19);
                        i19 = i0;
                        i0 = i20;
                        i60 = ((api.android.database.Cursor) o7).getInt(i0);
                        i20 = i0;
                        i0 = i21;
                        i61 = ((api.android.database.Cursor) o7).getInt(i0);
                        i21 = i0;
                        i0 = i22;
                        l62 = ((api.android.database.Cursor) o7).getLong(i0);
                        i22 = i0;
                        i0 = i23;
                        i64 = ((api.android.database.Cursor) o7).getInt(i0);
                        i23 = i0;
                        i0 = i24;
                        i65 = ((api.android.database.Cursor) o7).getInt(i0);
                        i24 = i0;
                        i0 = i25;
                        i25 = ((api.android.database.Cursor) o7).getInt(i0);
                        o67 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i25);
                        i25 = i0;
                        i0 = i26;
                        i26 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i26 == 0) { block = 30; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 29:
                    try {
                        i26 = i0;
                        i0 = i27;
                        i68 = 1;
                        block = 31; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 30:
                    try {
                        i26 = i0;
                        i0 = i27;
                        i68 = 0;
                        o68 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 31:
                    try {
                        i27 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i27 == 0) { block = 33; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 32:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = 1;
                        block = 34; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 33:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = 0;
                        o69 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 34:
                    try {
                        i28 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i28 == 0) { block = 36; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 35:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = 1;
                        block = 37; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 36:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = 0;
                        o70 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 37:
                    try {
                        i29 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i29 == 0) { block = 39; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 38:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = 1;
                        block = 40; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 39:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = 0;
                        o71 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 40:
                    try {
                        l72 = ((api.android.database.Cursor) o7).getLong(i0);
                        i30 = i0;
                        i0 = i31;
                        l74 = ((api.android.database.Cursor) o7).getLong(i0);
                        i31 = i0;
                        i0 = i32;
                        i32 = ((api.android.database.Cursor) o7).isNull(i0);
                        if (i32 == 0) { block = 42; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 41:
                    try {
                        i32 = 0;
                        o32 = null;
                        block = 43; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 42:
                    try {
                        o32 = ((api.android.database.Cursor) o7).getBlob(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 43:
                    try {
                        o76 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o32);
                        o47 = api.androidx.work.Constraints.$allocate();
                        o66 = o47;
                        ((api.androidx.work.Constraints) o66).$init(o67, i68, i69, i70, i71, l72, l74, o76);
                        i32 = i0;
                        o0 = api.androidx.work.impl.model.WorkSpec.$allocate();
                        o34 = o0;
                        ((api.androidx.work.impl.model.WorkSpec) o34).$init(o35, o36, o37, o38, o39, o40, l41, l43, l45, o47, i48, o49, l50, l52, l54, l56, i58, o59, i60, i61, l62, i64, i65);
                        ((api.java.util.List) o3).add(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 44:
                    i0 = i33;
                    i33 = i5;
                    block = 9; continue;
                case 45:
                    o0 = caughtError;
                    o2 = o17;
                    block = 58; continue;
                case 46:
                    o0 = caughtError;
                    o2 = o17;
                    block = 54; continue;
                case 47:
                    ((api.android.database.Cursor) o7).close();
                    if (o17 == null) { block = 49; continue; }
                case 48:
                    o0 = api.io.sentry.SpanStatus.OK;
                    o2 = o17;
                    ((api.io.sentry.ISpan) o2).h(o0);
                case 49:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    return o3;
                case 50:
                    o0 = caughtError;
                    o2 = o3;
                    block = 58; continue;
                case 51:
                    o0 = caughtError;
                    o2 = o3;
                    block = 54; continue;
                case 52:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                    block = 58; continue;
                case 53:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                case 54:
                    if (o2 == null) { block = 57; continue; }
                case 55:
                    try {
                        o1 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o2).a(o1);
                        ((api.io.sentry.ISpan) o2).g(o0);
                        block = 57; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 56:
                    try {
                        o0 = caughtError;
                        block = 58; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 57:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 58:
                    ((api.android.database.Cursor) o7).close();
                    if (o2 == null) { block = 60; continue; }
                case 59:
                    ((api.io.sentry.ISpan) o2).j();
                case 60:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    throw (Throwable) o0;
            }
        }
    }

    /** getRunningWork()Ljava/util/List; */
    public static Object getRunningWork(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o33 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o48 = null, o50 = null, o59 = null, o60 = null, o67 = null, o68 = null, o69 = null, o70 = null, o71 = null, o72 = null, o77 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i38 = 0, i39 = 0, i49 = 0, i59 = 0, i61 = 0, i62 = 0, i65 = 0, i66 = 0, i69 = 0, i70 = 0, i71 = 0, i72 = 0;
        long l42 = 0L, l44 = 0L, l46 = 0L, l51 = 0L, l53 = 0L, l55 = 0L, l57 = 0L, l63 = 0L, l73 = 0L, l75 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = api.io.sentry.Sentry.q();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o3 = "db";
                    o4 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o3, o4);
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = o2;
                case 3:
                    o0 = "SELECT * FROM workspec WHERE state=1";
                    i4 = 0;
                    o4 = null;
                    o5 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i4);
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    o6 = api.androidx.room.util.DBUtil.query(o0, o5, i4, o2);
                case 4:
                    try {
                        o0 = "id";
                        i0 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o0);
                        o7 = "state";
                        i7 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o7);
                        o8 = "worker_class_name";
                        i8 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o8);
                        o9 = "input_merger_class_name";
                        i9 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o9);
                        o10 = "input";
                        i10 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o10);
                        o11 = "output";
                        i11 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o11);
                        o12 = "initial_delay";
                        i12 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o12);
                        o13 = "interval_duration";
                        i13 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o13);
                        o14 = "flex_duration";
                        i14 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o14);
                        o15 = "run_attempt_count";
                        i15 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o15);
                        o2 = "backoff_policy";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o2);
                        o4 = "backoff_delay_duration";
                        i4 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o4);
                        o1 = "last_enqueue_time";
                        i1 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 53; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 5:
                    o16 = o5;
                case 6:
                    try {
                        o5 = "minimum_retention_duration";
                        i5 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 51; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 7:
                    o17 = o3;
                case 8:
                    try {
                        o3 = "schedule_requested_at";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i18 = i3;
                        o3 = "run_in_foreground";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i19 = i3;
                        o3 = "out_of_quota_policy";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i20 = i3;
                        o3 = "period_count";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i21 = i3;
                        o3 = "generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i22 = i3;
                        o3 = "next_schedule_time_override";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i23 = i3;
                        o3 = "next_schedule_time_override_generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i24 = i3;
                        o3 = "stop_reason";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i25 = i3;
                        o3 = "required_network_type";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i26 = i3;
                        o3 = "requires_charging";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i27 = i3;
                        o3 = "requires_device_idle";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i28 = i3;
                        o3 = "requires_battery_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i29 = i3;
                        o3 = "requires_storage_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i30 = i3;
                        o3 = "trigger_content_update_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i31 = i3;
                        o3 = "trigger_max_content_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i32 = i3;
                        o3 = "content_uri_triggers";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i33 = i3;
                        o3 = api.java.util.ArrayList.$allocate();
                        i34 = i5;
                        i5 = ((api.android.database.Cursor) o6).getCount();
                        ((api.java.util.ArrayList) o3).$init(i5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 9:
                    try {
                        i5 = ((api.android.database.Cursor) o6).moveToNext();
                        if (i5 == 0) { block = 47; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 10:
                    try {
                        i5 = ((api.android.database.Cursor) o6).isNull(i0);
                        if (i5 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 11:
                    try {
                        i36 = 0;
                        o36 = null;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 12:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getString(i0);
                        o36 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 13:
                    try {
                        i5 = ((api.android.database.Cursor) o6).getInt(i7);
                        o37 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i5);
                        i5 = ((api.android.database.Cursor) o6).isNull(i8);
                        if (i5 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 14:
                    try {
                        i38 = 0;
                        o38 = null;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 15:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getString(i8);
                        o38 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 16:
                    try {
                        i5 = ((api.android.database.Cursor) o6).isNull(i9);
                        if (i5 == 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 17:
                    try {
                        i39 = 0;
                        o39 = null;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 18:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getString(i9);
                        o39 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 19:
                    try {
                        i5 = ((api.android.database.Cursor) o6).isNull(i10);
                        if (i5 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 20:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 21:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getBlob(i10);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 22:
                    try {
                        o40 = api.androidx.work.Data.fromByteArray(o5);
                        i5 = ((api.android.database.Cursor) o6).isNull(i11);
                        if (i5 == 0) { block = 24; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 23:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 24:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getBlob(i11);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 25:
                    try {
                        o41 = api.androidx.work.Data.fromByteArray(o5);
                        l42 = ((api.android.database.Cursor) o6).getLong(i12);
                        l44 = ((api.android.database.Cursor) o6).getLong(i13);
                        l46 = ((api.android.database.Cursor) o6).getLong(i14);
                        i49 = ((api.android.database.Cursor) o6).getInt(i15);
                        i5 = ((api.android.database.Cursor) o6).getInt(i2);
                        o50 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i5);
                        l51 = ((api.android.database.Cursor) o6).getLong(i4);
                        l53 = ((api.android.database.Cursor) o6).getLong(i1);
                        i5 = i34;
                        l55 = ((api.android.database.Cursor) o6).getLong(i5);
                        i34 = i0;
                        i0 = i18;
                        l57 = ((api.android.database.Cursor) o6).getLong(i0);
                        i18 = i0;
                        i0 = i19;
                        i19 = ((api.android.database.Cursor) o6).getInt(i0);
                        i35 = 1;
                        if (i19 == 0) { block = 27; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 26:
                    try {
                        i19 = i0;
                        i0 = i20;
                        i59 = i35;
                        block = 28; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 27:
                    try {
                        i19 = i0;
                        i0 = i20;
                        i59 = 0;
                        o59 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 28:
                    try {
                        i20 = ((api.android.database.Cursor) o6).getInt(i0);
                        o60 = api.androidx.work.impl.model.WorkTypeConverters.intToOutOfQuotaPolicy(i20);
                        i20 = i0;
                        i0 = i21;
                        i61 = ((api.android.database.Cursor) o6).getInt(i0);
                        i21 = i0;
                        i0 = i22;
                        i62 = ((api.android.database.Cursor) o6).getInt(i0);
                        i22 = i0;
                        i0 = i23;
                        l63 = ((api.android.database.Cursor) o6).getLong(i0);
                        i23 = i0;
                        i0 = i24;
                        i65 = ((api.android.database.Cursor) o6).getInt(i0);
                        i24 = i0;
                        i0 = i25;
                        i66 = ((api.android.database.Cursor) o6).getInt(i0);
                        i25 = i0;
                        i0 = i26;
                        i26 = ((api.android.database.Cursor) o6).getInt(i0);
                        o68 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i26);
                        i26 = i0;
                        i0 = i27;
                        i27 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i27 == 0) { block = 30; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 29:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = i35;
                        block = 31; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 30:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = 0;
                        o69 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 31:
                    try {
                        i28 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i28 == 0) { block = 33; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 32:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = i35;
                        block = 34; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 33:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = 0;
                        o70 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 34:
                    try {
                        i29 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i29 == 0) { block = 36; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 35:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = i35;
                        block = 37; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 36:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = 0;
                        o71 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 37:
                    try {
                        i30 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i30 == 0) { block = 39; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 38:
                    try {
                        i30 = i0;
                        i0 = i31;
                        i72 = i35;
                        block = 40; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 39:
                    try {
                        i30 = i0;
                        i0 = i31;
                        i72 = 0;
                        o72 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 40:
                    try {
                        l73 = ((api.android.database.Cursor) o6).getLong(i0);
                        i31 = i0;
                        i0 = i32;
                        l75 = ((api.android.database.Cursor) o6).getLong(i0);
                        i32 = i0;
                        i0 = i33;
                        i33 = ((api.android.database.Cursor) o6).isNull(i0);
                        if (i33 == 0) { block = 42; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 41:
                    try {
                        i33 = 0;
                        o33 = null;
                        block = 43; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 42:
                    try {
                        o33 = ((api.android.database.Cursor) o6).getBlob(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 43:
                    try {
                        o77 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o33);
                        o48 = api.androidx.work.Constraints.$allocate();
                        o67 = o48;
                        ((api.androidx.work.Constraints) o67).$init(o68, i69, i70, i71, i72, l73, l75, o77);
                        i33 = i0;
                        o0 = api.androidx.work.impl.model.WorkSpec.$allocate();
                        o35 = o0;
                        ((api.androidx.work.impl.model.WorkSpec) o35).$init(o36, o37, o38, o39, o40, o41, l42, l44, l46, o48, i49, o50, l51, l53, l55, l57, i59, o60, i61, i62, l63, i65, i66);
                        ((api.java.util.List) o3).add(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 44:
                    i0 = i34;
                    i34 = i5;
                    block = 9; continue;
                case 45:
                    o0 = caughtError;
                    o2 = o17;
                    block = 58; continue;
                case 46:
                    o0 = caughtError;
                    o2 = o17;
                    block = 54; continue;
                case 47:
                    ((api.android.database.Cursor) o6).close();
                    if (o17 == null) { block = 49; continue; }
                case 48:
                    o0 = api.io.sentry.SpanStatus.OK;
                    o2 = o17;
                    ((api.io.sentry.ISpan) o2).h(o0);
                case 49:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    return o3;
                case 50:
                    o0 = caughtError;
                    o2 = o3;
                    block = 58; continue;
                case 51:
                    o0 = caughtError;
                    o2 = o3;
                    block = 54; continue;
                case 52:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                    block = 58; continue;
                case 53:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                case 54:
                    if (o2 == null) { block = 57; continue; }
                case 55:
                    try {
                        o1 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o2).a(o1);
                        ((api.io.sentry.ISpan) o2).g(o0);
                        block = 57; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 56:
                    try {
                        o0 = caughtError;
                        block = 58; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 57:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 58:
                    ((api.android.database.Cursor) o6).close();
                    if (o2 == null) { block = 60; continue; }
                case 59:
                    ((api.io.sentry.ISpan) o2).j();
                case 60:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    throw (Throwable) o0;
            }
        }
    }

    /** getScheduleRequestedAtLiveData(Ljava/lang/String;)Landroidx/lifecycle/LiveData; */
    public static Object getScheduleRequestedAtLiveData(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SELECT schedule_requested_at FROM workspec WHERE id=?";
                    i1 = 1;
                    o0 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindNull(i1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindString(i1, arg1);
                case 3:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    arg1 = ((api.androidx.room.RoomDatabase) arg1).getInvalidationTracker();
                    o1 = "workspec";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    o2 = api.androidx.work.impl.model.WorkSpecDao_Impl$25.$allocate();
                    ((api.androidx.work.impl.model.WorkSpecDao_Impl$25) o2).$init(self, o0);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.androidx.room.InvalidationTracker) arg1).createLiveData(o1, i0, o2);
                    return arg1;
            }
        }
    }

    /** getScheduledWork()Ljava/util/List; */
    public static Object getScheduledWork(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o33 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o48 = null, o50 = null, o59 = null, o60 = null, o67 = null, o68 = null, o69 = null, o70 = null, o71 = null, o72 = null, o77 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i38 = 0, i39 = 0, i49 = 0, i59 = 0, i61 = 0, i62 = 0, i65 = 0, i66 = 0, i69 = 0, i70 = 0, i71 = 0, i72 = 0;
        long l42 = 0L, l44 = 0L, l46 = 0L, l51 = 0L, l53 = 0L, l55 = 0L, l57 = 0L, l63 = 0L, l73 = 0L, l75 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = api.io.sentry.Sentry.q();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o3 = "db";
                    o4 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o3, o4);
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = o2;
                case 3:
                    o0 = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1";
                    i4 = 0;
                    o4 = null;
                    o5 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i4);
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    o6 = api.androidx.room.util.DBUtil.query(o0, o5, i4, o2);
                case 4:
                    try {
                        o0 = "id";
                        i0 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o0);
                        o7 = "state";
                        i7 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o7);
                        o8 = "worker_class_name";
                        i8 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o8);
                        o9 = "input_merger_class_name";
                        i9 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o9);
                        o10 = "input";
                        i10 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o10);
                        o11 = "output";
                        i11 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o11);
                        o12 = "initial_delay";
                        i12 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o12);
                        o13 = "interval_duration";
                        i13 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o13);
                        o14 = "flex_duration";
                        i14 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o14);
                        o15 = "run_attempt_count";
                        i15 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o15);
                        o2 = "backoff_policy";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o2);
                        o4 = "backoff_delay_duration";
                        i4 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o4);
                        o1 = "last_enqueue_time";
                        i1 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 53; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 5:
                    o16 = o5;
                case 6:
                    try {
                        o5 = "minimum_retention_duration";
                        i5 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 51; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 7:
                    o17 = o3;
                case 8:
                    try {
                        o3 = "schedule_requested_at";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i18 = i3;
                        o3 = "run_in_foreground";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i19 = i3;
                        o3 = "out_of_quota_policy";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i20 = i3;
                        o3 = "period_count";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i21 = i3;
                        o3 = "generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i22 = i3;
                        o3 = "next_schedule_time_override";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i23 = i3;
                        o3 = "next_schedule_time_override_generation";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i24 = i3;
                        o3 = "stop_reason";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i25 = i3;
                        o3 = "required_network_type";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i26 = i3;
                        o3 = "requires_charging";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i27 = i3;
                        o3 = "requires_device_idle";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i28 = i3;
                        o3 = "requires_battery_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i29 = i3;
                        o3 = "requires_storage_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i30 = i3;
                        o3 = "trigger_content_update_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i31 = i3;
                        o3 = "trigger_max_content_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i32 = i3;
                        o3 = "content_uri_triggers";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o6, o3);
                        i33 = i3;
                        o3 = api.java.util.ArrayList.$allocate();
                        i34 = i5;
                        i5 = ((api.android.database.Cursor) o6).getCount();
                        ((api.java.util.ArrayList) o3).$init(i5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 9:
                    try {
                        i5 = ((api.android.database.Cursor) o6).moveToNext();
                        if (i5 == 0) { block = 47; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 10:
                    try {
                        i5 = ((api.android.database.Cursor) o6).isNull(i0);
                        if (i5 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 11:
                    try {
                        i36 = 0;
                        o36 = null;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 12:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getString(i0);
                        o36 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 13:
                    try {
                        i5 = ((api.android.database.Cursor) o6).getInt(i7);
                        o37 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i5);
                        i5 = ((api.android.database.Cursor) o6).isNull(i8);
                        if (i5 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 14:
                    try {
                        i38 = 0;
                        o38 = null;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 15:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getString(i8);
                        o38 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 16:
                    try {
                        i5 = ((api.android.database.Cursor) o6).isNull(i9);
                        if (i5 == 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 17:
                    try {
                        i39 = 0;
                        o39 = null;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 18:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getString(i9);
                        o39 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 19:
                    try {
                        i5 = ((api.android.database.Cursor) o6).isNull(i10);
                        if (i5 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 20:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 21:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getBlob(i10);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 22:
                    try {
                        o40 = api.androidx.work.Data.fromByteArray(o5);
                        i5 = ((api.android.database.Cursor) o6).isNull(i11);
                        if (i5 == 0) { block = 24; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 23:
                    try {
                        i5 = 0;
                        o5 = null;
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 24:
                    try {
                        o5 = ((api.android.database.Cursor) o6).getBlob(i11);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 25:
                    try {
                        o41 = api.androidx.work.Data.fromByteArray(o5);
                        l42 = ((api.android.database.Cursor) o6).getLong(i12);
                        l44 = ((api.android.database.Cursor) o6).getLong(i13);
                        l46 = ((api.android.database.Cursor) o6).getLong(i14);
                        i49 = ((api.android.database.Cursor) o6).getInt(i15);
                        i5 = ((api.android.database.Cursor) o6).getInt(i2);
                        o50 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i5);
                        l51 = ((api.android.database.Cursor) o6).getLong(i4);
                        l53 = ((api.android.database.Cursor) o6).getLong(i1);
                        i5 = i34;
                        l55 = ((api.android.database.Cursor) o6).getLong(i5);
                        i34 = i0;
                        i0 = i18;
                        l57 = ((api.android.database.Cursor) o6).getLong(i0);
                        i18 = i0;
                        i0 = i19;
                        i19 = ((api.android.database.Cursor) o6).getInt(i0);
                        i35 = 1;
                        if (i19 == 0) { block = 27; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 26:
                    try {
                        i19 = i0;
                        i0 = i20;
                        i59 = i35;
                        block = 28; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 27:
                    try {
                        i19 = i0;
                        i0 = i20;
                        i59 = 0;
                        o59 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 28:
                    try {
                        i20 = ((api.android.database.Cursor) o6).getInt(i0);
                        o60 = api.androidx.work.impl.model.WorkTypeConverters.intToOutOfQuotaPolicy(i20);
                        i20 = i0;
                        i0 = i21;
                        i61 = ((api.android.database.Cursor) o6).getInt(i0);
                        i21 = i0;
                        i0 = i22;
                        i62 = ((api.android.database.Cursor) o6).getInt(i0);
                        i22 = i0;
                        i0 = i23;
                        l63 = ((api.android.database.Cursor) o6).getLong(i0);
                        i23 = i0;
                        i0 = i24;
                        i65 = ((api.android.database.Cursor) o6).getInt(i0);
                        i24 = i0;
                        i0 = i25;
                        i66 = ((api.android.database.Cursor) o6).getInt(i0);
                        i25 = i0;
                        i0 = i26;
                        i26 = ((api.android.database.Cursor) o6).getInt(i0);
                        o68 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i26);
                        i26 = i0;
                        i0 = i27;
                        i27 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i27 == 0) { block = 30; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 29:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = i35;
                        block = 31; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 30:
                    try {
                        i27 = i0;
                        i0 = i28;
                        i69 = 0;
                        o69 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 31:
                    try {
                        i28 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i28 == 0) { block = 33; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 32:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = i35;
                        block = 34; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 33:
                    try {
                        i28 = i0;
                        i0 = i29;
                        i70 = 0;
                        o70 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 34:
                    try {
                        i29 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i29 == 0) { block = 36; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 35:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = i35;
                        block = 37; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 36:
                    try {
                        i29 = i0;
                        i0 = i30;
                        i71 = 0;
                        o71 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 37:
                    try {
                        i30 = ((api.android.database.Cursor) o6).getInt(i0);
                        if (i30 == 0) { block = 39; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 38:
                    try {
                        i30 = i0;
                        i0 = i31;
                        i72 = i35;
                        block = 40; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 39:
                    try {
                        i30 = i0;
                        i0 = i31;
                        i72 = 0;
                        o72 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 40:
                    try {
                        l73 = ((api.android.database.Cursor) o6).getLong(i0);
                        i31 = i0;
                        i0 = i32;
                        l75 = ((api.android.database.Cursor) o6).getLong(i0);
                        i32 = i0;
                        i0 = i33;
                        i33 = ((api.android.database.Cursor) o6).isNull(i0);
                        if (i33 == 0) { block = 42; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 41:
                    try {
                        i33 = 0;
                        o33 = null;
                        block = 43; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 42:
                    try {
                        o33 = ((api.android.database.Cursor) o6).getBlob(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 43:
                    try {
                        o77 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o33);
                        o48 = api.androidx.work.Constraints.$allocate();
                        o67 = o48;
                        ((api.androidx.work.Constraints) o67).$init(o68, i69, i70, i71, i72, l73, l75, o77);
                        i33 = i0;
                        o0 = api.androidx.work.impl.model.WorkSpec.$allocate();
                        o35 = o0;
                        ((api.androidx.work.impl.model.WorkSpec) o35).$init(o36, o37, o38, o39, o40, o41, l42, l44, l46, o48, i49, o50, l51, l53, l55, l57, i59, o60, i61, i62, l63, i65, i66);
                        ((api.java.util.List) o3).add(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 44:
                    i0 = i34;
                    i34 = i5;
                    block = 9; continue;
                case 45:
                    o0 = caughtError;
                    o2 = o17;
                    block = 58; continue;
                case 46:
                    o0 = caughtError;
                    o2 = o17;
                    block = 54; continue;
                case 47:
                    ((api.android.database.Cursor) o6).close();
                    if (o17 == null) { block = 49; continue; }
                case 48:
                    o0 = api.io.sentry.SpanStatus.OK;
                    o2 = o17;
                    ((api.io.sentry.ISpan) o2).h(o0);
                case 49:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    return o3;
                case 50:
                    o0 = caughtError;
                    o2 = o3;
                    block = 58; continue;
                case 51:
                    o0 = caughtError;
                    o2 = o3;
                    block = 54; continue;
                case 52:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                    block = 58; continue;
                case 53:
                    o0 = caughtError;
                    o2 = o3;
                    o16 = o5;
                case 54:
                    if (o2 == null) { block = 57; continue; }
                case 55:
                    try {
                        o1 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o2).a(o1);
                        ((api.io.sentry.ISpan) o2).g(o0);
                        block = 57; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 56:
                    try {
                        o0 = caughtError;
                        block = 58; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 57:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 58:
                    ((api.android.database.Cursor) o6).close();
                    if (o2 == null) { block = 60; continue; }
                case 59:
                    ((api.io.sentry.ISpan) o2).j();
                case 60:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    throw (Throwable) o0;
            }
        }
    }

    /** getState(Ljava/lang/String;)Landroidx/work/WorkInfo$State; */
    public static Object getState(Object self, Object arg1) throws Throwable {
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
                    o3 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT state FROM workspec WHERE id=?";
                    i3 = 1;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindNull(i3);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindString(i3, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).assertNotSuspendingTransaction();
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                        i3 = ((api.android.database.Cursor) arg1).getInt(i3);
                        o3 = api.java.lang.Integer.valueOf(i3);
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
                        o1 = api.androidx.work.impl.model.WorkTypeConverters.INSTANCE;
                        i1 = ((api.java.lang.Integer) o3).intValue();
                        o1 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i1);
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

    /** getUnfinishedWorkWithName(Ljava/lang/String;)Ljava/util/List; */
    public static Object getUnfinishedWorkWithName(Object self, Object arg1) throws Throwable {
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
                    o3 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)";
                    i3 = 1;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindNull(i3);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindString(i3, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).assertNotSuspendingTransaction();
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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

    /** getUnfinishedWorkWithTag(Ljava/lang/String;)Ljava/util/List; */
    public static Object getUnfinishedWorkWithTag(Object self, Object arg1) throws Throwable {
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
                    o3 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)";
                    i3 = 1;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindNull(i3);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindString(i3, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).assertNotSuspendingTransaction();
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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

    /** getWorkSpec(Ljava/lang/String;)Landroidx/work/impl/model/WorkSpec; */
    public static Object getWorkSpec(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o46 = null, o48 = null, o57 = null, o58 = null, o65 = null, o66 = null, o67 = null, o68 = null, o69 = null, o70 = null, o75 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i36 = 0, i37 = 0, i47 = 0, i57 = 0, i59 = 0, i60 = 0, i63 = 0, i64 = 0, i67 = 0, i68 = 0, i69 = 0, i70 = 0;
        long l40 = 0L, l42 = 0L, l44 = 0L, l49 = 0L, l51 = 0L, l53 = 0L, l55 = 0L, l61 = 0L, l71 = 0L, l73 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o2 = api.io.sentry.Sentry.q();
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o4 = "db";
                    o5 = "androidx.work.impl.model.WorkSpecDao";
                    o2 = ((api.io.sentry.ISpan) o2).v(o4, o5);
                    block = 3; continue;
                case 2:
                    o2 = o3;
                case 3:
                    o4 = "SELECT * FROM workspec WHERE id=?";
                    i5 = 1;
                    o4 = api.androidx.room.RoomSQLiteQuery.acquire(o4, i5);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o4).bindNull(i5);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o4).bindString(i5, o0);
                case 6:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    i6 = 0;
                    o6 = null;
                    o7 = api.androidx.room.util.DBUtil.query(o0, o4, i6, o3);
                case 7:
                    try {
                        o0 = "id";
                        i0 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o0);
                        o8 = "state";
                        i8 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o8);
                        o9 = "worker_class_name";
                        i9 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o9);
                        o10 = "input_merger_class_name";
                        i10 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o10);
                        o11 = "input";
                        i11 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o11);
                        o12 = "output";
                        i12 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o12);
                        o13 = "initial_delay";
                        i13 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o13);
                        o14 = "interval_duration";
                        i14 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o14);
                        o15 = "flex_duration";
                        i15 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o15);
                        o3 = "run_attempt_count";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o3);
                        o5 = "backoff_policy";
                        i5 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o5);
                        o6 = "backoff_delay_duration";
                        i6 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o6);
                        o1 = "last_enqueue_time";
                        i1 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 56; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 55; continue;
                    }
                case 8:
                    o16 = o4;
                case 9:
                    try {
                        o4 = "minimum_retention_duration";
                        i4 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 54; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 53; continue;
                    }
                case 10:
                    o17 = o2;
                case 11:
                    try {
                        o2 = "schedule_requested_at";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i18 = i2;
                        o2 = "run_in_foreground";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i19 = i2;
                        o2 = "out_of_quota_policy";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i20 = i2;
                        o2 = "period_count";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i21 = i2;
                        o2 = "generation";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i22 = i2;
                        o2 = "next_schedule_time_override";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i23 = i2;
                        o2 = "next_schedule_time_override_generation";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i24 = i2;
                        o2 = "stop_reason";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i25 = i2;
                        o2 = "required_network_type";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i26 = i2;
                        o2 = "requires_charging";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i27 = i2;
                        o2 = "requires_device_idle";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i28 = i2;
                        o2 = "requires_battery_not_low";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i29 = i2;
                        o2 = "requires_storage_not_low";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i30 = i2;
                        o2 = "trigger_content_update_delay";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i31 = i2;
                        o2 = "trigger_max_content_delay";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i32 = i2;
                        o2 = "content_uri_triggers";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndexOrThrow(o7, o2);
                        i33 = ((api.android.database.Cursor) o7).moveToFirst();
                        if (i33 == 0) { block = 49; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 12:
                    try {
                        i33 = ((api.android.database.Cursor) o7).isNull(i0);
                        if (i33 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 13:
                    try {
                        i34 = 0;
                        o34 = null;
                        block = 15; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 14:
                    try {
                        o0 = ((api.android.database.Cursor) o7).getString(i0);
                        o34 = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 15:
                    try {
                        i0 = ((api.android.database.Cursor) o7).getInt(i8);
                        o35 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i0);
                        i0 = ((api.android.database.Cursor) o7).isNull(i9);
                        if (i0 == 0) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 16:
                    try {
                        i36 = 0;
                        o36 = null;
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 17:
                    try {
                        o0 = ((api.android.database.Cursor) o7).getString(i9);
                        o36 = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 18:
                    try {
                        i0 = ((api.android.database.Cursor) o7).isNull(i10);
                        if (i0 == 0) { block = 20; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 19:
                    try {
                        i37 = 0;
                        o37 = null;
                        block = 21; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 20:
                    try {
                        o0 = ((api.android.database.Cursor) o7).getString(i10);
                        o37 = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 21:
                    try {
                        i0 = ((api.android.database.Cursor) o7).isNull(i11);
                        if (i0 == 0) { block = 23; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 22:
                    try {
                        i0 = 0;
                        o0 = null;
                        block = 24; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 23:
                    try {
                        o0 = ((api.android.database.Cursor) o7).getBlob(i11);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 24:
                    try {
                        o38 = api.androidx.work.Data.fromByteArray(o0);
                        i0 = ((api.android.database.Cursor) o7).isNull(i12);
                        if (i0 == 0) { block = 26; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 25:
                    try {
                        i0 = 0;
                        o0 = null;
                        block = 27; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 26:
                    try {
                        o0 = ((api.android.database.Cursor) o7).getBlob(i12);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 27:
                    try {
                        o39 = api.androidx.work.Data.fromByteArray(o0);
                        l40 = ((api.android.database.Cursor) o7).getLong(i13);
                        l42 = ((api.android.database.Cursor) o7).getLong(i14);
                        l44 = ((api.android.database.Cursor) o7).getLong(i15);
                        i47 = ((api.android.database.Cursor) o7).getInt(i3);
                        i0 = ((api.android.database.Cursor) o7).getInt(i5);
                        o48 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i0);
                        l49 = ((api.android.database.Cursor) o7).getLong(i6);
                        l51 = ((api.android.database.Cursor) o7).getLong(i1);
                        l53 = ((api.android.database.Cursor) o7).getLong(i4);
                        i0 = i18;
                        l55 = ((api.android.database.Cursor) o7).getLong(i0);
                        i0 = i19;
                        i0 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i0 == 0) { block = 29; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 28:
                    try {
                        i0 = i20;
                        i57 = 1;
                        block = 30; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 29:
                    try {
                        i0 = i20;
                        i57 = 0;
                        o57 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 30:
                    try {
                        i0 = ((api.android.database.Cursor) o7).getInt(i0);
                        o58 = api.androidx.work.impl.model.WorkTypeConverters.intToOutOfQuotaPolicy(i0);
                        i0 = i21;
                        i59 = ((api.android.database.Cursor) o7).getInt(i0);
                        i0 = i22;
                        i60 = ((api.android.database.Cursor) o7).getInt(i0);
                        i0 = i23;
                        l61 = ((api.android.database.Cursor) o7).getLong(i0);
                        i0 = i24;
                        i63 = ((api.android.database.Cursor) o7).getInt(i0);
                        i0 = i25;
                        i64 = ((api.android.database.Cursor) o7).getInt(i0);
                        i0 = i26;
                        i0 = ((api.android.database.Cursor) o7).getInt(i0);
                        o66 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i0);
                        i0 = i27;
                        i0 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i0 == 0) { block = 32; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 31:
                    try {
                        i0 = i28;
                        i67 = 1;
                        block = 33; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 32:
                    try {
                        i0 = i28;
                        i67 = 0;
                        o67 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 33:
                    try {
                        i0 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i0 == 0) { block = 35; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 34:
                    try {
                        i0 = i29;
                        i68 = 1;
                        block = 36; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 35:
                    try {
                        i0 = i29;
                        i68 = 0;
                        o68 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 36:
                    try {
                        i0 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i0 == 0) { block = 38; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 37:
                    try {
                        i0 = i30;
                        i69 = 1;
                        block = 39; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 38:
                    try {
                        i0 = i30;
                        i69 = 0;
                        o69 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 39:
                    try {
                        i0 = ((api.android.database.Cursor) o7).getInt(i0);
                        if (i0 == 0) { block = 41; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 40:
                    try {
                        i0 = i31;
                        i70 = 1;
                        block = 42; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 41:
                    try {
                        i0 = i31;
                        i70 = 0;
                        o70 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 42:
                    try {
                        l71 = ((api.android.database.Cursor) o7).getLong(i0);
                        i0 = i32;
                        l73 = ((api.android.database.Cursor) o7).getLong(i0);
                        i0 = ((api.android.database.Cursor) o7).isNull(i2);
                        if (i0 == 0) { block = 44; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 43:
                    try {
                        i3 = 0;
                        o3 = null;
                        block = 45; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 44:
                    try {
                        o3 = ((api.android.database.Cursor) o7).getBlob(i2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 45:
                    try {
                        o75 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o3);
                        o46 = api.androidx.work.Constraints.$allocate();
                        o65 = o46;
                        ((api.androidx.work.Constraints) o65).$init(o66, i67, i68, i69, i70, l71, l73, o75);
                        o3 = api.androidx.work.impl.model.WorkSpec.$allocate();
                        o33 = o3;
                        ((api.androidx.work.impl.model.WorkSpec) o33).$init(o34, o35, o36, o37, o38, o39, l40, l42, l44, o46, i47, o48, l49, l51, l53, l55, i57, o58, i59, i60, l61, i63, i64);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 46:
                    block = 50; continue;
                case 47:
                    o0 = caughtError;
                    o2 = o17;
                    block = 60; continue;
                case 48:
                    o0 = caughtError;
                    o2 = o17;
                    block = 57; continue;
                case 49:
                    i3 = 0;
                    o3 = null;
                case 50:
                    ((api.android.database.Cursor) o7).close();
                    if (o17 == null) { block = 52; continue; }
                case 51:
                    o0 = api.io.sentry.SpanStatus.OK;
                    o2 = o17;
                    ((api.io.sentry.ISpan) o2).h(o0);
                case 52:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    return o3;
                case 53:
                    o0 = caughtError;
                    block = 60; continue;
                case 54:
                    o0 = caughtError;
                    block = 57; continue;
                case 55:
                    o0 = caughtError;
                    o16 = o4;
                    block = 60; continue;
                case 56:
                    o0 = caughtError;
                    o16 = o4;
                case 57:
                    if (o2 == null) { block = 59; continue; }
                case 58:
                    try {
                        o1 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o2).a(o1);
                        ((api.io.sentry.ISpan) o2).g(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 53; continue;
                    }
                case 59:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 53; continue;
                    }
                case 60:
                    ((api.android.database.Cursor) o7).close();
                    if (o2 == null) { block = 62; continue; }
                case 61:
                    ((api.io.sentry.ISpan) o2).j();
                case 62:
                    ((api.androidx.room.RoomSQLiteQuery) o16).release();
                    throw (Throwable) o0;
            }
        }
    }

    /** getWorkSpecIdAndStatesForName(Ljava/lang/String;)Ljava/util/List; */
    public static Object getWorkSpecIdAndStatesForName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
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
                    o3 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)";
                    i3 = 1;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindNull(i3);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o2).bindString(i3, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).assertNotSuspendingTransaction();
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    i4 = 0;
                    o4 = null;
                    arg1 = api.androidx.room.util.DBUtil.query(arg1, o2, i4, o1);
                case 7:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        i6 = ((api.android.database.Cursor) arg1).getCount();
                        ((api.java.util.ArrayList) o5).$init(i6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 8:
                    try {
                        i6 = ((api.android.database.Cursor) arg1).moveToNext();
                        if (i6 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 9:
                    try {
                        i6 = ((api.android.database.Cursor) arg1).isNull(i4);
                        if (i6 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    try {
                        o6 = o1;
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
                        o6 = ((api.android.database.Cursor) arg1).getString(i4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        i7 = ((api.android.database.Cursor) arg1).getInt(i3);
                        o7 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i7);
                        o8 = api.androidx.work.impl.model.WorkSpec$IdAndState.$allocate();
                        ((api.androidx.work.impl.model.WorkSpec$IdAndState) o8).$init(o6, o7);
                        ((api.java.util.List) o5).add(o8);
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
                    return o5;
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

    /** getWorkStatusPojoFlowDataForIds(Ljava/util/List;)LS8/e; */
    public static Object getWorkStatusPojoFlowDataForIds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.room.util.StringUtil.newStringBuilder();
                    o1 = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.java.util.List) arg1).size();
                    api.androidx.room.util.StringUtil.appendPlaceholders(o0, i1);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                    i1 = 1;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindNull(i2);
                    block = 5; continue;
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindString(i2, o3);
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    o2 = "WorkProgress";
                    o3 = "workspec";
                    o4 = "WorkTag";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o2, (api.java.lang.String) o3};
                    o3 = api.androidx.work.impl.model.WorkSpecDao_Impl$20.$allocate();
                    ((api.androidx.work.impl.model.WorkSpecDao_Impl$20) o3).$init(self, o0);
                    arg1 = api.androidx.room.CoroutinesRoom.createFlow(arg1, i1, o2, o3);
                    return arg1;
            }
        }
    }

    /** getWorkStatusPojoFlowForName(Ljava/lang/String;)LS8/e; */
    public static Object getWorkStatusPojoFlowForName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)";
                    i1 = 1;
                    o0 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindNull(i1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindString(i1, arg1);
                case 3:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    o2 = "workspec";
                    o3 = "workname";
                    o4 = "WorkTag";
                    o5 = "WorkProgress";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o2, (api.java.lang.String) o3};
                    o3 = api.androidx.work.impl.model.WorkSpecDao_Impl$24.$allocate();
                    ((api.androidx.work.impl.model.WorkSpecDao_Impl$24) o3).$init(self, o0);
                    arg1 = api.androidx.room.CoroutinesRoom.createFlow(arg1, i1, o2, o3);
                    return arg1;
            }
        }
    }

    /** getWorkStatusPojoFlowForTag(Ljava/lang/String;)LS8/e; */
    public static Object getWorkStatusPojoFlowForTag(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)";
                    i1 = 1;
                    o0 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindNull(i1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindString(i1, arg1);
                case 3:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    o2 = "workspec";
                    o3 = "worktag";
                    o4 = "WorkTag";
                    o5 = "WorkProgress";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o2, (api.java.lang.String) o3};
                    o3 = api.androidx.work.impl.model.WorkSpecDao_Impl$21.$allocate();
                    ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) o3).$init(self, o0);
                    arg1 = api.androidx.room.CoroutinesRoom.createFlow(arg1, i1, o2, o3);
                    return arg1;
            }
        }
    }

    /** getWorkStatusPojoForId(Ljava/lang/String;)Landroidx/work/impl/model/WorkSpec$WorkInfoPojo; */
    public static Object getWorkStatusPojoForId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o20 = null, o22 = null, o32 = null, o33 = null, o42 = null;
        int i3 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i21 = 0, i27 = 0, i28 = 0, i31 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0;
        long l14 = 0L, l16 = 0L, l18 = 0L, l23 = 0L, l25 = 0L, l29 = 0L, l38 = 0L, l40 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o2 = api.io.sentry.Sentry.q();
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o4 = "db";
                    o5 = "androidx.work.impl.model.WorkSpecDao";
                    o2 = ((api.io.sentry.ISpan) o2).v(o4, o5);
                    block = 3; continue;
                case 2:
                    o2 = o3;
                case 3:
                    o4 = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id=?";
                    i5 = 1;
                    o4 = api.androidx.room.RoomSQLiteQuery.acquire(o4, i5);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o4).bindNull(i5);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o4).bindString(i5, o0);
                case 6:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 7:
                    try {
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                        o6 = api.androidx.room.util.DBUtil.query(o0, o4, i5, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 49; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 8:
                    try {
                        o0 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o0).$init();
                        o7 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o7).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        i8 = ((api.android.database.Cursor) o6).moveToNext();
                        i9 = 0;
                        o9 = null;
                        if (i8 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        o8 = ((api.android.database.Cursor) o6).getString(i9);
                        o10 = ((api.java.util.HashMap) o0).get(o8);
                        o10 = bridge.Runtime.cast(o10, api.java.util.ArrayList.class);
                        if (o10 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.java.util.HashMap) o0).put(o8, o10);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = caughtError;
                        block = 50; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o8 = ((api.android.database.Cursor) o6).getString(i9);
                        o9 = ((api.java.util.HashMap) o7).get(o8);
                        o9 = bridge.Runtime.cast(o9, api.java.util.ArrayList.class);
                        if (o9 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                        ((api.java.util.HashMap) o7).put(o8, o9);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        i8 = -1;
                        ((api.android.database.Cursor) o6).moveToPosition(i8);
                        ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__fetchRelationshipWorkTagAsjavaLangString(o0);
                        ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__fetchRelationshipWorkProgressAsandroidxWorkData(o7);
                        i8 = ((api.android.database.Cursor) o6).moveToFirst();
                        if (i8 == 0) { block = 42; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        i8 = ((api.android.database.Cursor) o6).isNull(i9);
                        if (i8 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    try {
                        o11 = o3;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        o8 = ((api.android.database.Cursor) o6).getString(i9);
                        o11 = o8;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        i8 = ((api.android.database.Cursor) o6).getInt(i5);
                        o12 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i8);
                        i8 = 2;
                        i10 = ((api.android.database.Cursor) o6).isNull(i8);
                        if (i10 == 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 20:
                    try {
                        o8 = o3;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 21:
                    try {
                        o8 = ((api.android.database.Cursor) o6).getBlob(i8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 22:
                    try {
                        o13 = api.androidx.work.Data.fromByteArray(o8);
                        i8 = 3;
                        i21 = ((api.android.database.Cursor) o6).getInt(i8);
                        i8 = 4;
                        i28 = ((api.android.database.Cursor) o6).getInt(i8);
                        i8 = 13;
                        l14 = ((api.android.database.Cursor) o6).getLong(i8);
                        i8 = 14;
                        l16 = ((api.android.database.Cursor) o6).getLong(i8);
                        i8 = 15;
                        l18 = ((api.android.database.Cursor) o6).getLong(i8);
                        i8 = 16;
                        i8 = ((api.android.database.Cursor) o6).getInt(i8);
                        o22 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i8);
                        i8 = 17;
                        l23 = ((api.android.database.Cursor) o6).getLong(i8);
                        i8 = 18;
                        l25 = ((api.android.database.Cursor) o6).getLong(i8);
                        i8 = 19;
                        i27 = ((api.android.database.Cursor) o6).getInt(i8);
                        i8 = 20;
                        l29 = ((api.android.database.Cursor) o6).getLong(i8);
                        i8 = 21;
                        i31 = ((api.android.database.Cursor) o6).getInt(i8);
                        i8 = 5;
                        i8 = ((api.android.database.Cursor) o6).getInt(i8);
                        o33 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i8);
                        i8 = 6;
                        i8 = ((api.android.database.Cursor) o6).getInt(i8);
                        if (i8 == 0) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 23:
                    try {
                        i34 = i5;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 24:
                    try {
                        i34 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 25:
                    try {
                        i8 = 7;
                        i8 = ((api.android.database.Cursor) o6).getInt(i8);
                        if (i8 == 0) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 26:
                    try {
                        i35 = i5;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 27:
                    try {
                        i35 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 28:
                    try {
                        i8 = 8;
                        i8 = ((api.android.database.Cursor) o6).getInt(i8);
                        if (i8 == 0) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 29:
                    try {
                        i36 = i5;
                        block = 31; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 30:
                    try {
                        i36 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 31:
                    try {
                        i8 = 9;
                        i8 = ((api.android.database.Cursor) o6).getInt(i8);
                        if (i8 == 0) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 32:
                    try {
                        i37 = i5;
                        block = 34; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 33:
                    try {
                        i37 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 34:
                    try {
                        i5 = 10;
                        l38 = ((api.android.database.Cursor) o6).getLong(i5);
                        i5 = 11;
                        l40 = ((api.android.database.Cursor) o6).getLong(i5);
                        i5 = 12;
                        i8 = ((api.android.database.Cursor) o6).isNull(i5);
                        if (i8 == 0) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 35:
                    try {
                        block = 37; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 36:
                    try {
                        o3 = ((api.android.database.Cursor) o6).getBlob(i5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 37:
                    try {
                        o42 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o3);
                        o20 = api.androidx.work.Constraints.$allocate();
                        o32 = o20;
                        ((api.androidx.work.Constraints) o32).$init(o33, i34, i35, i36, i37, l38, l40, o42);
                        o3 = ((api.android.database.Cursor) o6).getString(i9);
                        o0 = ((api.java.util.HashMap) o0).get(o3);
                        o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                        if (o0 != null) { block = 39; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 38:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o0).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 39:
                    try {
                        o32 = o0;
                        o0 = ((api.android.database.Cursor) o6).getString(i9);
                        o0 = ((api.java.util.HashMap) o7).get(o0);
                        o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                        if (o0 != null) { block = 41; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 40:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o0).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 41:
                    try {
                        o33 = o0;
                        o3 = api.androidx.work.impl.model.WorkSpec$WorkInfoPojo.$allocate();
                        o10 = o3;
                        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o10).$init(o11, o12, o13, l14, l16, l18, o20, i21, o22, l23, l25, i27, i28, l29, i31, o32, o33);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 42:
                    try {
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                        if (o2 == null) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 43:
                    try {
                        o0 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o2).a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 44:
                    try {
                        ((api.android.database.Cursor) o6).close();
                        ((api.androidx.room.RoomSQLiteQuery) o4).release();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 49; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 45:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    if (o2 == null) { block = 47; continue; }
                case 46:
                    ((api.io.sentry.ISpan) o2).j();
                case 47:
                    return o3;
                case 48:
                    o0 = caughtError;
                    block = 54; continue;
                case 49:
                    o0 = caughtError;
                    block = 51; continue;
                case 50:
                    try {
                        ((api.android.database.Cursor) o6).close();
                        ((api.androidx.room.RoomSQLiteQuery) o4).release();
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 49; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 51:
                    if (o2 == null) { block = 53; continue; }
                case 52:
                    try {
                        o3 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o2).a(o3);
                        ((api.io.sentry.ISpan) o2).g(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 53:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 54:
                    o3 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o3).endTransaction();
                    if (o2 == null) { block = 56; continue; }
                case 55:
                    ((api.io.sentry.ISpan) o2).j();
                case 56:
                    throw (Throwable) o0;
            }
        }
    }

    /** getWorkStatusPojoForIds(Ljava/util/List;)Ljava/util/List; */
    public static Object getWorkStatusPojoForIds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o21 = null, o23 = null, o33 = null, o34 = null, o43 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i22 = 0, i28 = 0, i29 = 0, i32 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0;
        long l15 = 0L, l17 = 0L, l19 = 0L, l24 = 0L, l26 = 0L, l30 = 0L, l39 = 0L, l41 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = api.io.sentry.Sentry.q();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o3 = "db";
                    o4 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o3, o4);
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = o2;
                case 3:
                    o0 = api.androidx.room.util.StringUtil.newStringBuilder();
                    o4 = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    i4 = ((api.java.util.List) arg1).size();
                    api.androidx.room.util.StringUtil.appendPlaceholders(o0, i4);
                    o5 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o4 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i4);
                    o0 = ((api.java.util.List) arg1).iterator();
                    i5 = 1;
                    i6 = i5;
                case 4:
                    i7 = ((api.java.util.Iterator) o0).hasNext();
                    if (i7 == 0) { block = 9; continue; }
                case 5:
                    o7 = ((api.java.util.Iterator) o0).next();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    if (o7 != null) { block = 7; continue; }
                case 6:
                    ((api.androidx.room.RoomSQLiteQuery) o4).bindNull(i6);
                    block = 8; continue;
                case 7:
                    ((api.androidx.room.RoomSQLiteQuery) o4).bindString(i6, o7);
                case 8:
                    i6 = i6 + 1;
                    block = 4; continue;
                case 9:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 10:
                    try {
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                        o6 = api.androidx.room.util.DBUtil.query(o0, o4, i5, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 53; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 11:
                    try {
                        o0 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o0).$init();
                        o7 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o7).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        i8 = ((api.android.database.Cursor) o6).moveToNext();
                        i9 = 0;
                        o9 = null;
                        if (i8 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        o8 = ((api.android.database.Cursor) o6).getString(i9);
                        o10 = ((api.java.util.HashMap) o0).get(o8);
                        o10 = bridge.Runtime.cast(o10, api.java.util.ArrayList.class);
                        if (o10 != null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.java.util.HashMap) o0).put(o8, o10);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = caughtError;
                        block = 54; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 16:
                    try {
                        o8 = ((api.android.database.Cursor) o6).getString(i9);
                        o9 = ((api.java.util.HashMap) o7).get(o8);
                        o9 = bridge.Runtime.cast(o9, api.java.util.ArrayList.class);
                        if (o9 != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 17:
                    try {
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                        ((api.java.util.HashMap) o7).put(o8, o9);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 18:
                    try {
                        i8 = -1;
                        ((api.android.database.Cursor) o6).moveToPosition(i8);
                        ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__fetchRelationshipWorkTagAsjavaLangString(o0);
                        ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__fetchRelationshipWorkProgressAsandroidxWorkData(o7);
                        o8 = api.java.util.ArrayList.$allocate();
                        i10 = ((api.android.database.Cursor) o6).getCount();
                        ((api.java.util.ArrayList) o8).$init(i10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 19:
                    try {
                        i10 = ((api.android.database.Cursor) o6).moveToNext();
                        if (i10 == 0) { block = 46; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 20:
                    try {
                        i10 = ((api.android.database.Cursor) o6).isNull(i9);
                        if (i10 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 21:
                    try {
                        o12 = o2;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 22:
                    try {
                        o10 = ((api.android.database.Cursor) o6).getString(i9);
                        o12 = o10;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 23:
                    try {
                        i10 = ((api.android.database.Cursor) o6).getInt(i5);
                        o13 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i10);
                        i10 = 2;
                        i11 = ((api.android.database.Cursor) o6).isNull(i10);
                        if (i11 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 24:
                    try {
                        o10 = o2;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 25:
                    try {
                        o10 = ((api.android.database.Cursor) o6).getBlob(i10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 26:
                    try {
                        o14 = api.androidx.work.Data.fromByteArray(o10);
                        i10 = 3;
                        i22 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 4;
                        i29 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 13;
                        l15 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 14;
                        l17 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 15;
                        l19 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 16;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        o23 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i10);
                        i10 = 17;
                        l24 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 18;
                        l26 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 19;
                        i28 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 20;
                        l30 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 21;
                        i32 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 5;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        o34 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i10);
                        i10 = 6;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 27:
                    try {
                        i35 = i5;
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 28:
                    try {
                        i35 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 29:
                    try {
                        i10 = 7;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 30:
                    try {
                        i36 = i5;
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 31:
                    try {
                        i36 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 32:
                    try {
                        i10 = 8;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 33:
                    try {
                        i37 = i5;
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 34:
                    try {
                        i37 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 35:
                    try {
                        i10 = 9;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 36:
                    try {
                        i38 = i5;
                        block = 38; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 37:
                    try {
                        i38 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 38:
                    try {
                        i10 = 10;
                        l39 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 11;
                        l41 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 12;
                        i11 = ((api.android.database.Cursor) o6).isNull(i10);
                        if (i11 == 0) { block = 40; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 39:
                    try {
                        o10 = o2;
                        block = 41; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 40:
                    try {
                        o10 = ((api.android.database.Cursor) o6).getBlob(i10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 41:
                    try {
                        o43 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o10);
                        o21 = api.androidx.work.Constraints.$allocate();
                        o33 = o21;
                        ((api.androidx.work.Constraints) o33).$init(o34, i35, i36, i37, i38, l39, l41, o43);
                        o10 = ((api.android.database.Cursor) o6).getString(i9);
                        o10 = ((api.java.util.HashMap) o0).get(o10);
                        o10 = bridge.Runtime.cast(o10, api.java.util.ArrayList.class);
                        if (o10 != null) { block = 43; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 42:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 43:
                    try {
                        o33 = o10;
                        o10 = ((api.android.database.Cursor) o6).getString(i9);
                        o10 = ((api.java.util.HashMap) o7).get(o10);
                        o10 = bridge.Runtime.cast(o10, api.java.util.ArrayList.class);
                        if (o10 != null) { block = 45; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 44:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 45:
                    try {
                        o34 = o10;
                        o10 = api.androidx.work.impl.model.WorkSpec$WorkInfoPojo.$allocate();
                        o11 = o10;
                        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o11).$init(o12, o13, o14, l15, l17, l19, o21, i22, o23, l24, l26, i28, i29, l30, i32, o33, o34);
                        ((api.java.util.List) o8).add(o10);
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 46:
                    try {
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                        if (o3 == null) { block = 48; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 47:
                    try {
                        o0 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o3).a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 48:
                    try {
                        ((api.android.database.Cursor) o6).close();
                        ((api.androidx.room.RoomSQLiteQuery) o4).release();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 53; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 49:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    if (o3 == null) { block = 51; continue; }
                case 50:
                    ((api.io.sentry.ISpan) o3).j();
                case 51:
                    return o8;
                case 52:
                    o0 = caughtError;
                    block = 58; continue;
                case 53:
                    o0 = caughtError;
                    block = 55; continue;
                case 54:
                    try {
                        ((api.android.database.Cursor) o6).close();
                        ((api.androidx.room.RoomSQLiteQuery) o4).release();
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 53; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 55:
                    if (o3 == null) { block = 57; continue; }
                case 56:
                    try {
                        o2 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o3).a(o2);
                        ((api.io.sentry.ISpan) o3).g(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 57:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 58:
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o3 == null) { block = 60; continue; }
                case 59:
                    ((api.io.sentry.ISpan) o3).j();
                case 60:
                    throw (Throwable) o0;
            }
        }
    }

    /** getWorkStatusPojoForName(Ljava/lang/String;)Ljava/util/List; */
    public static Object getWorkStatusPojoForName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o21 = null, o23 = null, o33 = null, o34 = null, o43 = null;
        int i3 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i22 = 0, i28 = 0, i29 = 0, i32 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0;
        long l15 = 0L, l17 = 0L, l19 = 0L, l24 = 0L, l26 = 0L, l30 = 0L, l39 = 0L, l41 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o2 = api.io.sentry.Sentry.q();
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o4 = "db";
                    o5 = "androidx.work.impl.model.WorkSpecDao";
                    o2 = ((api.io.sentry.ISpan) o2).v(o4, o5);
                    block = 3; continue;
                case 2:
                    o2 = o3;
                case 3:
                    o4 = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)";
                    i5 = 1;
                    o4 = api.androidx.room.RoomSQLiteQuery.acquire(o4, i5);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o4).bindNull(i5);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o4).bindString(i5, o0);
                case 6:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 7:
                    try {
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                        o6 = api.androidx.room.util.DBUtil.query(o0, o4, i5, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 50; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 8:
                    try {
                        o0 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o0).$init();
                        o7 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o7).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        i8 = ((api.android.database.Cursor) o6).moveToNext();
                        i9 = 0;
                        o9 = null;
                        if (i8 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        o8 = ((api.android.database.Cursor) o6).getString(i9);
                        o10 = ((api.java.util.HashMap) o0).get(o8);
                        o10 = bridge.Runtime.cast(o10, api.java.util.ArrayList.class);
                        if (o10 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.java.util.HashMap) o0).put(o8, o10);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = caughtError;
                        block = 51; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o8 = ((api.android.database.Cursor) o6).getString(i9);
                        o9 = ((api.java.util.HashMap) o7).get(o8);
                        o9 = bridge.Runtime.cast(o9, api.java.util.ArrayList.class);
                        if (o9 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                        ((api.java.util.HashMap) o7).put(o8, o9);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        i8 = -1;
                        ((api.android.database.Cursor) o6).moveToPosition(i8);
                        ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__fetchRelationshipWorkTagAsjavaLangString(o0);
                        ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__fetchRelationshipWorkProgressAsandroidxWorkData(o7);
                        o8 = api.java.util.ArrayList.$allocate();
                        i10 = ((api.android.database.Cursor) o6).getCount();
                        ((api.java.util.ArrayList) o8).$init(i10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        i10 = ((api.android.database.Cursor) o6).moveToNext();
                        if (i10 == 0) { block = 43; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    try {
                        i10 = ((api.android.database.Cursor) o6).isNull(i9);
                        if (i10 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        o12 = o3;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        o10 = ((api.android.database.Cursor) o6).getString(i9);
                        o12 = o10;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 20:
                    try {
                        i10 = ((api.android.database.Cursor) o6).getInt(i5);
                        o13 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i10);
                        i10 = 2;
                        i11 = ((api.android.database.Cursor) o6).isNull(i10);
                        if (i11 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 21:
                    try {
                        o10 = o3;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 22:
                    try {
                        o10 = ((api.android.database.Cursor) o6).getBlob(i10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 23:
                    try {
                        o14 = api.androidx.work.Data.fromByteArray(o10);
                        i10 = 3;
                        i22 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 4;
                        i29 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 13;
                        l15 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 14;
                        l17 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 15;
                        l19 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 16;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        o23 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i10);
                        i10 = 17;
                        l24 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 18;
                        l26 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 19;
                        i28 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 20;
                        l30 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 21;
                        i32 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 5;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        o34 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i10);
                        i10 = 6;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 24:
                    try {
                        i35 = i5;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 25:
                    try {
                        i35 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 26:
                    try {
                        i10 = 7;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 27:
                    try {
                        i36 = i5;
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 28:
                    try {
                        i36 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 29:
                    try {
                        i10 = 8;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 30:
                    try {
                        i37 = i5;
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 31:
                    try {
                        i37 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 32:
                    try {
                        i10 = 9;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 33:
                    try {
                        i38 = i5;
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 34:
                    try {
                        i38 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 35:
                    try {
                        i10 = 10;
                        l39 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 11;
                        l41 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 12;
                        i11 = ((api.android.database.Cursor) o6).isNull(i10);
                        if (i11 == 0) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 36:
                    try {
                        o10 = o3;
                        block = 38; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 37:
                    try {
                        o10 = ((api.android.database.Cursor) o6).getBlob(i10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 38:
                    try {
                        o43 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o10);
                        o21 = api.androidx.work.Constraints.$allocate();
                        o33 = o21;
                        ((api.androidx.work.Constraints) o33).$init(o34, i35, i36, i37, i38, l39, l41, o43);
                        o10 = ((api.android.database.Cursor) o6).getString(i9);
                        o10 = ((api.java.util.HashMap) o0).get(o10);
                        o10 = bridge.Runtime.cast(o10, api.java.util.ArrayList.class);
                        if (o10 != null) { block = 40; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 39:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 40:
                    try {
                        o33 = o10;
                        o10 = ((api.android.database.Cursor) o6).getString(i9);
                        o10 = ((api.java.util.HashMap) o7).get(o10);
                        o10 = bridge.Runtime.cast(o10, api.java.util.ArrayList.class);
                        if (o10 != null) { block = 42; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 41:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 42:
                    try {
                        o34 = o10;
                        o10 = api.androidx.work.impl.model.WorkSpec$WorkInfoPojo.$allocate();
                        o11 = o10;
                        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o11).$init(o12, o13, o14, l15, l17, l19, o21, i22, o23, l24, l26, i28, i29, l30, i32, o33, o34);
                        ((api.java.util.List) o8).add(o10);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 43:
                    try {
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                        if (o2 == null) { block = 45; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 44:
                    try {
                        o0 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o2).a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 45:
                    try {
                        ((api.android.database.Cursor) o6).close();
                        ((api.androidx.room.RoomSQLiteQuery) o4).release();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 50; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 46:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    if (o2 == null) { block = 48; continue; }
                case 47:
                    ((api.io.sentry.ISpan) o2).j();
                case 48:
                    return o8;
                case 49:
                    o0 = caughtError;
                    block = 55; continue;
                case 50:
                    o0 = caughtError;
                    block = 52; continue;
                case 51:
                    try {
                        ((api.android.database.Cursor) o6).close();
                        ((api.androidx.room.RoomSQLiteQuery) o4).release();
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 50; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 52:
                    if (o2 == null) { block = 54; continue; }
                case 53:
                    try {
                        o3 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o2).a(o3);
                        ((api.io.sentry.ISpan) o2).g(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 54:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 55:
                    o3 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o3).endTransaction();
                    if (o2 == null) { block = 57; continue; }
                case 56:
                    ((api.io.sentry.ISpan) o2).j();
                case 57:
                    throw (Throwable) o0;
            }
        }
    }

    /** getWorkStatusPojoForTag(Ljava/lang/String;)Ljava/util/List; */
    public static Object getWorkStatusPojoForTag(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o21 = null, o23 = null, o33 = null, o34 = null, o43 = null;
        int i3 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i22 = 0, i28 = 0, i29 = 0, i32 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0;
        long l15 = 0L, l17 = 0L, l19 = 0L, l24 = 0L, l26 = 0L, l30 = 0L, l39 = 0L, l41 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o2 = api.io.sentry.Sentry.q();
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o4 = "db";
                    o5 = "androidx.work.impl.model.WorkSpecDao";
                    o2 = ((api.io.sentry.ISpan) o2).v(o4, o5);
                    block = 3; continue;
                case 2:
                    o2 = o3;
                case 3:
                    o4 = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)";
                    i5 = 1;
                    o4 = api.androidx.room.RoomSQLiteQuery.acquire(o4, i5);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o4).bindNull(i5);
                    block = 6; continue;
                case 5:
                    ((api.androidx.room.RoomSQLiteQuery) o4).bindString(i5, o0);
                case 6:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 7:
                    try {
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                        o6 = api.androidx.room.util.DBUtil.query(o0, o4, i5, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 50; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 8:
                    try {
                        o0 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o0).$init();
                        o7 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o7).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        i8 = ((api.android.database.Cursor) o6).moveToNext();
                        i9 = 0;
                        o9 = null;
                        if (i8 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        o8 = ((api.android.database.Cursor) o6).getString(i9);
                        o10 = ((api.java.util.HashMap) o0).get(o8);
                        o10 = bridge.Runtime.cast(o10, api.java.util.ArrayList.class);
                        if (o10 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.java.util.HashMap) o0).put(o8, o10);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = caughtError;
                        block = 51; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o8 = ((api.android.database.Cursor) o6).getString(i9);
                        o9 = ((api.java.util.HashMap) o7).get(o8);
                        o9 = bridge.Runtime.cast(o9, api.java.util.ArrayList.class);
                        if (o9 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                        ((api.java.util.HashMap) o7).put(o8, o9);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        i8 = -1;
                        ((api.android.database.Cursor) o6).moveToPosition(i8);
                        ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__fetchRelationshipWorkTagAsjavaLangString(o0);
                        ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__fetchRelationshipWorkProgressAsandroidxWorkData(o7);
                        o8 = api.java.util.ArrayList.$allocate();
                        i10 = ((api.android.database.Cursor) o6).getCount();
                        ((api.java.util.ArrayList) o8).$init(i10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        i10 = ((api.android.database.Cursor) o6).moveToNext();
                        if (i10 == 0) { block = 43; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    try {
                        i10 = ((api.android.database.Cursor) o6).isNull(i9);
                        if (i10 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        o12 = o3;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        o10 = ((api.android.database.Cursor) o6).getString(i9);
                        o12 = o10;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 20:
                    try {
                        i10 = ((api.android.database.Cursor) o6).getInt(i5);
                        o13 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i10);
                        i10 = 2;
                        i11 = ((api.android.database.Cursor) o6).isNull(i10);
                        if (i11 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 21:
                    try {
                        o10 = o3;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 22:
                    try {
                        o10 = ((api.android.database.Cursor) o6).getBlob(i10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 23:
                    try {
                        o14 = api.androidx.work.Data.fromByteArray(o10);
                        i10 = 3;
                        i22 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 4;
                        i29 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 13;
                        l15 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 14;
                        l17 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 15;
                        l19 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 16;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        o23 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i10);
                        i10 = 17;
                        l24 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 18;
                        l26 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 19;
                        i28 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 20;
                        l30 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 21;
                        i32 = ((api.android.database.Cursor) o6).getInt(i10);
                        i10 = 5;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        o34 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i10);
                        i10 = 6;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 24:
                    try {
                        i35 = i5;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 25:
                    try {
                        i35 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 26:
                    try {
                        i10 = 7;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 27:
                    try {
                        i36 = i5;
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 28:
                    try {
                        i36 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 29:
                    try {
                        i10 = 8;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 30:
                    try {
                        i37 = i5;
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 31:
                    try {
                        i37 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 32:
                    try {
                        i10 = 9;
                        i10 = ((api.android.database.Cursor) o6).getInt(i10);
                        if (i10 == 0) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 33:
                    try {
                        i38 = i5;
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 34:
                    try {
                        i38 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 35:
                    try {
                        i10 = 10;
                        l39 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 11;
                        l41 = ((api.android.database.Cursor) o6).getLong(i10);
                        i10 = 12;
                        i11 = ((api.android.database.Cursor) o6).isNull(i10);
                        if (i11 == 0) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 36:
                    try {
                        o10 = o3;
                        block = 38; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 37:
                    try {
                        o10 = ((api.android.database.Cursor) o6).getBlob(i10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 38:
                    try {
                        o43 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o10);
                        o21 = api.androidx.work.Constraints.$allocate();
                        o33 = o21;
                        ((api.androidx.work.Constraints) o33).$init(o34, i35, i36, i37, i38, l39, l41, o43);
                        o10 = ((api.android.database.Cursor) o6).getString(i9);
                        o10 = ((api.java.util.HashMap) o0).get(o10);
                        o10 = bridge.Runtime.cast(o10, api.java.util.ArrayList.class);
                        if (o10 != null) { block = 40; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 39:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 40:
                    try {
                        o33 = o10;
                        o10 = ((api.android.database.Cursor) o6).getString(i9);
                        o10 = ((api.java.util.HashMap) o7).get(o10);
                        o10 = bridge.Runtime.cast(o10, api.java.util.ArrayList.class);
                        if (o10 != null) { block = 42; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 41:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 42:
                    try {
                        o34 = o10;
                        o10 = api.androidx.work.impl.model.WorkSpec$WorkInfoPojo.$allocate();
                        o11 = o10;
                        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o11).$init(o12, o13, o14, l15, l17, l19, o21, i22, o23, l24, l26, i28, i29, l30, i32, o33, o34);
                        ((api.java.util.List) o8).add(o10);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 43:
                    try {
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                        if (o2 == null) { block = 45; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 44:
                    try {
                        o0 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o2).a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 45:
                    try {
                        ((api.android.database.Cursor) o6).close();
                        ((api.androidx.room.RoomSQLiteQuery) o4).release();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 50; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 46:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    if (o2 == null) { block = 48; continue; }
                case 47:
                    ((api.io.sentry.ISpan) o2).j();
                case 48:
                    return o8;
                case 49:
                    o0 = caughtError;
                    block = 55; continue;
                case 50:
                    o0 = caughtError;
                    block = 52; continue;
                case 51:
                    try {
                        ((api.android.database.Cursor) o6).close();
                        ((api.androidx.room.RoomSQLiteQuery) o4).release();
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 50; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 52:
                    if (o2 == null) { block = 54; continue; }
                case 53:
                    try {
                        o3 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o2).a(o3);
                        ((api.io.sentry.ISpan) o2).g(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 54:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 55:
                    o3 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o3).endTransaction();
                    if (o2 == null) { block = 57; continue; }
                case 56:
                    ((api.io.sentry.ISpan) o2).j();
                case 57:
                    throw (Throwable) o0;
            }
        }
    }

    /** getWorkStatusPojoLiveDataForIds(Ljava/util/List;)Landroidx/lifecycle/LiveData; */
    public static Object getWorkStatusPojoLiveDataForIds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.room.util.StringUtil.newStringBuilder();
                    o1 = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.java.util.List) arg1).size();
                    api.androidx.room.util.StringUtil.appendPlaceholders(o0, i1);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                    i1 = 1;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindNull(i2);
                    block = 5; continue;
                case 4:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindString(i2, o3);
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    arg1 = ((api.androidx.room.RoomDatabase) arg1).getInvalidationTracker();
                    o2 = "WorkProgress";
                    o3 = "workspec";
                    o4 = "WorkTag";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o2, (api.java.lang.String) o3};
                    o3 = api.androidx.work.impl.model.WorkSpecDao_Impl$19.$allocate();
                    ((api.androidx.work.impl.model.WorkSpecDao_Impl$19) o3).$init(self, o0);
                    arg1 = ((api.androidx.room.InvalidationTracker) arg1).createLiveData(o2, i1, o3);
                    return arg1;
            }
        }
    }

    /** getWorkStatusPojoLiveDataForName(Ljava/lang/String;)Landroidx/lifecycle/LiveData; */
    public static Object getWorkStatusPojoLiveDataForName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)";
                    i1 = 1;
                    o0 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindNull(i1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindString(i1, arg1);
                case 3:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    arg1 = ((api.androidx.room.RoomDatabase) arg1).getInvalidationTracker();
                    o2 = "workspec";
                    o3 = "workname";
                    o4 = "WorkTag";
                    o5 = "WorkProgress";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o2, (api.java.lang.String) o3};
                    o3 = api.androidx.work.impl.model.WorkSpecDao_Impl$23.$allocate();
                    ((api.androidx.work.impl.model.WorkSpecDao_Impl$23) o3).$init(self, o0);
                    arg1 = ((api.androidx.room.InvalidationTracker) arg1).createLiveData(o2, i1, o3);
                    return arg1;
            }
        }
    }

    /** getWorkStatusPojoLiveDataForTag(Ljava/lang/String;)Landroidx/lifecycle/LiveData; */
    public static Object getWorkStatusPojoLiveDataForTag(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)";
                    i1 = 1;
                    o0 = api.androidx.room.RoomSQLiteQuery.acquire(o0, i1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindNull(i1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.room.RoomSQLiteQuery) o0).bindString(i1, arg1);
                case 3:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    arg1 = ((api.androidx.room.RoomDatabase) arg1).getInvalidationTracker();
                    o2 = "workspec";
                    o3 = "worktag";
                    o4 = "WorkTag";
                    o5 = "WorkProgress";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o2, (api.java.lang.String) o3};
                    o3 = api.androidx.work.impl.model.WorkSpecDao_Impl$22.$allocate();
                    ((api.androidx.work.impl.model.WorkSpecDao_Impl$22) o3).$init(self, o0);
                    arg1 = ((api.androidx.room.InvalidationTracker) arg1).createLiveData(o2, i1, o3);
                    return arg1;
            }
        }
    }

    /** hasUnfinishedWork()Z */
    public static int hasUnfinishedWork(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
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
                    o3 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1";
                    i3 = 0;
                    o3 = null;
                    o2 = api.androidx.room.RoomSQLiteQuery.acquire(o2, i3);
                    o4 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o4).assertNotSuspendingTransaction();
                    o4 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    o1 = api.androidx.room.util.DBUtil.query(o4, o2, i3, o1);
                case 4:
                    try {
                        i4 = ((api.android.database.Cursor) o1).moveToFirst();
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i4 = ((api.android.database.Cursor) o1).getInt(i3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    if (i4 == 0) { block = 10; continue; }
                case 7:
                    i3 = 1;
                    block = 10; continue;
                case 8:
                    o3 = caughtError;
                    block = 16; continue;
                case 9:
                    o3 = caughtError;
                    block = 13; continue;
                case 10:
                    ((api.android.database.Cursor) o1).close();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = api.io.sentry.SpanStatus.OK;
                    ((api.io.sentry.ISpan) o0).h(o1);
                case 12:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    return i3;
                case 13:
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    try {
                        o4 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o4);
                        ((api.io.sentry.ISpan) o0).g(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    ((api.android.database.Cursor) o1).close();
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    ((api.io.sentry.ISpan) o0).j();
                case 18:
                    ((api.androidx.room.RoomSQLiteQuery) o2).release();
                    throw (Throwable) o3;
            }
        }
    }

    /** incrementGeneration(Ljava/lang/String;)V */
    public static void incrementGeneration(Object self, Object arg1) throws Throwable {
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
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementGeneration;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(i2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(i2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementGeneration;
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementGeneration;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** incrementPeriodCount(Ljava/lang/String;)V */
    public static void incrementPeriodCount(Object self, Object arg1) throws Throwable {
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
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementPeriodCount;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(i2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(i2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementPeriodCount;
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementPeriodCount;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** incrementWorkSpecRunAttemptCount(Ljava/lang/String;)I */
    public static int incrementWorkSpecRunAttemptCount(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementWorkSpecRunAttemptCount;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(i2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(i2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        iA1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                        ((api.androidx.room.RoomDatabase) o2).setTransactionSuccessful();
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
                        o2 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o0).a(o2);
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementWorkSpecRunAttemptCount;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    return iA1;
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfIncrementWorkSpecRunAttemptCount;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** insertWorkSpec(Landroidx/work/impl/model/WorkSpec;)V */
    public static void insertWorkSpec(Object self, Object arg1) throws Throwable {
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
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).beginTransaction();
                case 4:
                    try {
                        o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__insertionAdapterOfWorkSpec;
                        ((api.androidx.room.EntityInsertionAdapter) o1).insert(arg1);
                        arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.io.sentry.ISpan) o0).j();
                case 17:
                    throw (Throwable) arg1;
            }
        }
    }

    /** markWorkSpecScheduled(Ljava/lang/String;J)I */
    public static int markWorkSpecScheduled(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfMarkWorkSpecScheduled;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindLong(i2, arg2);
                    iA2 = 2;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(iA2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(iA2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        iA1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                        ((api.androidx.room.RoomDatabase) oA2).setTransactionSuccessful();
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
                        oA2 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o0).a(oA2);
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
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) oA2).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfMarkWorkSpecScheduled;
                    ((api.androidx.room.SharedSQLiteStatement) oA2).release(o1);
                    return iA1;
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
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) oA2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfMarkWorkSpecScheduled;
                    ((api.androidx.room.SharedSQLiteStatement) oA2).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast()V */
    public static void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast(Object self) throws Throwable {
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
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).beginTransaction();
                case 4:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.io.sentry.ISpan) o0).j();
                case 11:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast;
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
                    o3 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o3).endTransaction();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.io.sentry.ISpan) o0).j();
                case 17:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    throw (Throwable) o2;
            }
        }
    }

    /** resetScheduledState()I */
    public static int resetScheduledState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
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
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetScheduledState;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).beginTransaction();
                case 4:
                    try {
                        i2 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        o3 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                        ((api.androidx.room.RoomDatabase) o3).setTransactionSuccessful();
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
                        o3 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o0).a(o3);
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
                    o3 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o3).endTransaction();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.io.sentry.ISpan) o0).j();
                case 11:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetScheduledState;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    return i2;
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
                    o3 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o3).endTransaction();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.io.sentry.ISpan) o0).j();
                case 17:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetScheduledState;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    throw (Throwable) o2;
            }
        }
    }

    /** resetWorkSpecNextScheduleTimeOverride(Ljava/lang/String;I)V */
    public static void resetWorkSpecNextScheduleTimeOverride(Object self, Object arg1, int arg2) throws Throwable {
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
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetWorkSpecNextScheduleTimeOverride;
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
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetWorkSpecNextScheduleTimeOverride;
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
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) oA2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetWorkSpecNextScheduleTimeOverride;
                    ((api.androidx.room.SharedSQLiteStatement) oA2).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** resetWorkSpecRunAttemptCount(Ljava/lang/String;)I */
    public static int resetWorkSpecRunAttemptCount(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetWorkSpecRunAttemptCount;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(i2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(i2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        iA1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                        ((api.androidx.room.RoomDatabase) o2).setTransactionSuccessful();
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
                        o2 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o0).a(o2);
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetWorkSpecRunAttemptCount;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    return iA1;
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfResetWorkSpecRunAttemptCount;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setCancelledState(Ljava/lang/String;)I */
    public static int setCancelledState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetCancelledState;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(i2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(i2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        iA1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                        ((api.androidx.room.RoomDatabase) o2).setTransactionSuccessful();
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
                        o2 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o0).a(o2);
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetCancelledState;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    return iA1;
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetCancelledState;
                    ((api.androidx.room.SharedSQLiteStatement) o0).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setLastEnqueueTime(Ljava/lang/String;J)V */
    public static void setLastEnqueueTime(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetLastEnqueueTime;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindLong(i2, arg2);
                    iA2 = 2;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(iA2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(iA2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetLastEnqueueTime;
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
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) oA2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetLastEnqueueTime;
                    ((api.androidx.room.SharedSQLiteStatement) oA2).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setNextScheduleTimeOverride(Ljava/lang/String;J)V */
    public static void setNextScheduleTimeOverride(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetNextScheduleTimeOverride;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindLong(i2, arg2);
                    iA2 = 2;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(iA2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(iA2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetNextScheduleTimeOverride;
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
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) oA2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetNextScheduleTimeOverride;
                    ((api.androidx.room.SharedSQLiteStatement) oA2).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setOutput(Ljava/lang/String;Landroidx/work/Data;)V */
    public static void setOutput(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetOutput;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    arg2 = api.androidx.work.Data.toByteArrayInternal(arg2);
                    i2 = 1;
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(i2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindBlob(i2, arg2);
                case 6:
                    iA2 = 2;
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(iA2);
                    block = 9; continue;
                case 8:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(iA2, arg1);
                case 9:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 10:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                        ((api.androidx.room.RoomDatabase) arg1).setTransactionSuccessful();
                        if (o0 == null) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        arg1 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o0).a(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 15; continue;
                case 13:
                    arg1 = caughtError;
                    block = 21; continue;
                case 14:
                    arg1 = caughtError;
                    block = 18; continue;
                case 15:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.io.sentry.ISpan) o0).j();
                case 17:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetOutput;
                    ((api.androidx.room.SharedSQLiteStatement) arg1).release(o1);
                    return;
                case 18:
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    try {
                        arg2 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(arg2);
                        ((api.io.sentry.ISpan) o0).g(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 20:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 21:
                    arg2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg2).endTransaction();
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    ((api.io.sentry.ISpan) o0).j();
                case 23:
                    arg2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetOutput;
                    ((api.androidx.room.SharedSQLiteStatement) arg2).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setState(Landroidx/work/WorkInfo$State;Ljava/lang/String;)I */
    public static int setState(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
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
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetState;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    iA1 = api.androidx.work.impl.model.WorkTypeConverters.stateToInt(arg1);
                    l2 = (long) iA1;
                    iA1 = 1;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindLong(iA1, l2);
                    iA1 = 2;
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(iA1);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(iA1, arg2);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        iA1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                        ((api.androidx.room.RoomDatabase) arg2).setTransactionSuccessful();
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
                        arg2 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o0).a(arg2);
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
                    arg2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg2).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    arg2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetState;
                    ((api.androidx.room.SharedSQLiteStatement) arg2).release(o1);
                    return iA1;
                case 15:
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    try {
                        arg2 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(arg2);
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
                    arg2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    arg2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetState;
                    ((api.androidx.room.SharedSQLiteStatement) arg2).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setStopReason(Ljava/lang/String;I)V */
    public static void setStopReason(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i2 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "db";
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetStopReason;
                    o1 = ((api.androidx.room.SharedSQLiteStatement) o1).acquire();
                    i2 = 1;
                    l3 = (long) arg2;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindLong(i2, l3);
                    arg2 = 2;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindNull(arg2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) o1).bindString(arg2, arg1);
                case 6:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).beginTransaction();
                case 7:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o1).executeUpdateDelete();
                        arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) arg1).endTransaction();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.io.sentry.ISpan) o0).j();
                case 14:
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetStopReason;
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
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) oA2).endTransaction();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.io.sentry.ISpan) o0).j();
                case 20:
                    oA2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__preparedStmtOfSetStopReason;
                    ((api.androidx.room.SharedSQLiteStatement) oA2).release(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** updateWorkSpec(Landroidx/work/impl/model/WorkSpec;)V */
    public static void updateWorkSpec(Object self, Object arg1) throws Throwable {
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
                    o2 = "androidx.work.impl.model.WorkSpecDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).assertNotSuspendingTransaction();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
                    ((api.androidx.room.RoomDatabase) o1).beginTransaction();
                case 4:
                    try {
                        o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__updateAdapterOfWorkSpec;
                        ((api.androidx.room.EntityDeletionOrUpdateAdapter) o1).handle(arg1);
                        arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    arg1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl) self).__db;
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
