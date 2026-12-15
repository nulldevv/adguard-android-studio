package lowered.androidx.work.impl.model;

/** RawWorkInfoDao_Impl.java (androidx.work.impl.model.RawWorkInfoDao_Impl) */
public final class RawWorkInfoDao_Impl {
    /** Landroidx/room/RoomDatabase; */
    public Object __db;

    /** <init>(Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) self).__db = arg1;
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
                    ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) self).__fetchRelationshipWorkProgressAsandroidxWorkData(o1);
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(i2);
                    block = 4; continue;
                case 8:
                    if (i4 <= 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) self).__fetchRelationshipWorkProgressAsandroidxWorkData(o1);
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
                    o0 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) self).__db;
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
                    ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) self).__fetchRelationshipWorkTagAsjavaLangString(o1);
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(i2);
                    block = 4; continue;
                case 8:
                    if (i4 <= 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) self).__fetchRelationshipWorkTagAsjavaLangString(o1);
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
                    o0 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) self).__db;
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

    /** access$000(Landroidx/work/impl/model/RawWorkInfoDao_Impl;)Landroidx/room/RoomDatabase; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) arg1).__db;
        return arg1;
    }

    /** access$100(Landroidx/work/impl/model/RawWorkInfoDao_Impl;Ljava/util/HashMap;)V */
    public static void access$100(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) arg1).__fetchRelationshipWorkTagAsjavaLangString(arg2);
        return;
    }

    /** access$200(Landroidx/work/impl/model/RawWorkInfoDao_Impl;Ljava/util/HashMap;)V */
    public static void access$200(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) arg1).__fetchRelationshipWorkProgressAsandroidxWorkData(arg2);
        return;
    }

    /** getRequiredConverters()Ljava/util/List; */
    public static Object getRequiredConverters() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        return o0;
    }

    /** getWorkInfoPojos(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List; */
    public static Object getWorkInfoPojos(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o39 = null, o41 = null, o42 = null, o51 = null, o52 = null, o61 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i40 = 0, i41 = 0, i42 = 0, i46 = 0, i47 = 0, i50 = 0, i52 = 0, i53 = 0, i54 = 0, i55 = 0, i56 = 0, i61 = 0, i62 = 0, iA1 = 0;
        long l28 = 0L, l33 = 0L, l35 = 0L, l37 = 0L, l39 = 0L, l42 = 0L, l43 = 0L, l44 = 0L, l45 = 0L, l48 = 0L, l57 = 0L, l59 = 0L;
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
                    o4 = "androidx.work.impl.model.RawWorkInfoDao";
                    o0 = ((api.io.sentry.ISpan) o0).v(o3, o4);
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = o2;
                case 3:
                    o0 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) o1).__db;
                    ((api.androidx.room.RoomDatabase) o0).assertNotSuspendingTransaction();
                    o0 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) o1).__db;
                    i4 = 1;
                    o5 = arg1;
                    o5 = api.androidx.room.util.DBUtil.query(o0, o5, i4, o2);
                case 4:
                    try {
                        o0 = "id";
                        i0 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o0);
                        o6 = "state";
                        i6 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o6);
                        o7 = "output";
                        i7 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o7);
                        o8 = "initial_delay";
                        i8 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o8);
                        o9 = "interval_duration";
                        i9 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o9);
                        o10 = "flex_duration";
                        i10 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o10);
                        o11 = "run_attempt_count";
                        i11 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o11);
                        o12 = "backoff_policy";
                        i12 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o12);
                        o13 = "backoff_delay_duration";
                        i13 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o13);
                        o14 = "last_enqueue_time";
                        i14 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o14);
                        o15 = "period_count";
                        i15 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o15);
                        o2 = "generation";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o2);
                        o4 = "next_schedule_time_override";
                        i4 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 121; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 120; continue;
                    }
                case 5:
                    o16 = o3;
                case 6:
                    try {
                        o3 = "stop_reason";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o3);
                        iA1 = i3;
                        o3 = "required_network_type";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o3);
                        i17 = i3;
                        o3 = "requires_charging";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o3);
                        i18 = i3;
                        o3 = "requires_device_idle";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o3);
                        i19 = i3;
                        o3 = "requires_battery_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o3);
                        i20 = i3;
                        o3 = "requires_storage_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o3);
                        i21 = i3;
                        o3 = "trigger_content_update_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o3);
                        i22 = i3;
                        o3 = "trigger_max_content_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o3);
                        i23 = i3;
                        o3 = "content_uri_triggers";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o5, o3);
                        i24 = i3;
                        o3 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o3).$init();
                        i25 = i4;
                        o4 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o4).$init();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        i26 = ((api.android.database.Cursor) o5).moveToNext();
                        if (i26 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        i26 = i2;
                        o2 = ((api.android.database.Cursor) o5).getString(i0);
                        o27 = ((api.java.util.HashMap) o3).get(o2);
                        o27 = bridge.Runtime.cast(o27, api.java.util.ArrayList.class);
                        if (o27 != null) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        i27 = i15;
                        o15 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o15).$init();
                        ((api.java.util.HashMap) o3).put(o2, o15);
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o0 = caughtError;
                        o2 = o16;
                        block = 126; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        o0 = caughtError;
                        o2 = o16;
                        block = 122; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        i27 = i15;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.android.database.Cursor) o5).getString(i0);
                        o15 = ((api.java.util.HashMap) o4).get(o2);
                        o15 = bridge.Runtime.cast(o15, api.java.util.ArrayList.class);
                        if (o15 != null) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        o15 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o15).$init();
                        ((api.java.util.HashMap) o4).put(o2, o15);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        i2 = i26;
                        i15 = i27;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        i26 = i2;
                        i27 = i15;
                        i2 = -1;
                        ((api.android.database.Cursor) o5).moveToPosition(i2);
                        ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) o1).__fetchRelationshipWorkTagAsjavaLangString(o3);
                        ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) o1).__fetchRelationshipWorkProgressAsandroidxWorkData(o4);
                        o15 = api.java.util.ArrayList.$allocate();
                        i2 = ((api.android.database.Cursor) o5).getCount();
                        ((api.java.util.ArrayList) o15).$init(i2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        i2 = ((api.android.database.Cursor) o5).moveToNext();
                        if (i2 == 0) { block = 117; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    try {
                        i2 = -1;
                        if (i0 != i2) { block = 20; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 19:
                    try {
                        i30 = 0;
                        o30 = null;
                        block = 23; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 20:
                    try {
                        i28 = ((api.android.database.Cursor) o5).isNull(i0);
                        if (i28 == 0) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 21:
                    try {
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 22:
                    try {
                        o28 = ((api.android.database.Cursor) o5).getString(i0);
                        o30 = o28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 23:
                    try {
                        if (i6 != i2) { block = 25; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 24:
                    try {
                        i31 = 0;
                        o31 = null;
                        block = 26; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 25:
                    try {
                        i28 = ((api.android.database.Cursor) o5).getInt(i6);
                        o28 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i28);
                        o31 = o28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 26:
                    try {
                        if (i7 != i2) { block = 28; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 27:
                    try {
                        i32 = 0;
                        o32 = null;
                        block = 32; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 28:
                    try {
                        i2 = ((api.android.database.Cursor) o5).isNull(i7);
                        if (i2 == 0) { block = 30; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 29:
                    try {
                        i2 = 0;
                        o2 = null;
                        block = 31; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 30:
                    try {
                        o2 = ((api.android.database.Cursor) o5).getBlob(i7);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 31:
                    try {
                        o2 = api.androidx.work.Data.fromByteArray(o2);
                        o32 = o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 32:
                    try {
                        l33 = 0L;
                        i2 = -1;
                        if (i8 != i2) { block = 34; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 33:
                    try {
                        l35 = l33;
                        block = 35; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 34:
                    try {
                        l28 = ((api.android.database.Cursor) o5).getLong(i8);
                        l35 = l28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 35:
                    try {
                        if (i9 != i2) { block = 37; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 36:
                    try {
                        l37 = l33;
                        block = 38; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 37:
                    try {
                        l28 = ((api.android.database.Cursor) o5).getLong(i9);
                        l37 = l28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 38:
                    try {
                        if (i10 != i2) { block = 40; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 39:
                    try {
                        l39 = l33;
                        block = 41; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 40:
                    try {
                        l28 = ((api.android.database.Cursor) o5).getLong(i10);
                        l39 = l28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 41:
                    try {
                        i28 = 0;
                        o28 = null;
                        if (i11 != i2) { block = 43; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 42:
                    try {
                        i41 = i28;
                        block = 44; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 43:
                    try {
                        i29 = ((api.android.database.Cursor) o5).getInt(i11);
                        i41 = i29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 44:
                    try {
                        if (i12 != i2) { block = 46; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 45:
                    try {
                        i42 = 0;
                        o42 = null;
                        block = 47; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 46:
                    try {
                        i29 = ((api.android.database.Cursor) o5).getInt(i12);
                        o29 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i29);
                        o42 = o29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 47:
                    try {
                        if (i13 != i2) { block = 49; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 48:
                    try {
                        l43 = l33;
                        block = 50; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 49:
                    try {
                        l43 = ((api.android.database.Cursor) o5).getLong(i13);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 50:
                    try {
                        if (i14 != i2) { block = 52; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 51:
                    try {
                        i1 = i27;
                        l45 = l33;
                        block = 53; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 52:
                    try {
                        l45 = ((api.android.database.Cursor) o5).getLong(i14);
                        i1 = i27;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 53:
                    try {
                        if (i1 != i2) { block = 56; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 54:
                    try {
                        i27 = i28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 55:
                    try {
                        i62 = i26;
                        i26 = i1;
                        i1 = i62;
                        block = 57; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 56:
                    try {
                        i27 = ((api.android.database.Cursor) o5).getInt(i1);
                        block = 55; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 57:
                    try {
                        if (i1 != i2) { block = 60; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 58:
                    try {
                        i47 = i28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 59:
                    try {
                        i62 = i25;
                        i25 = i1;
                        i1 = i62;
                        block = 61; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 60:
                    try {
                        i29 = ((api.android.database.Cursor) o5).getInt(i1);
                        i47 = i29;
                        block = 59; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 61:
                    try {
                        if (i1 != i2) { block = 64; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 62:
                    try {
                        l48 = l33;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 63:
                    try {
                        i62 = i1;
                        i1 = iA1;
                        iA1 = i62;
                        block = 65; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 64:
                    try {
                        l48 = ((api.android.database.Cursor) o5).getLong(i1);
                        block = 63; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 65:
                    try {
                        if (i1 != i2) { block = 68; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 66:
                    try {
                        i50 = i28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 67:
                    try {
                        i62 = i17;
                        i17 = i1;
                        i1 = i62;
                        block = 69; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 68:
                    try {
                        i29 = ((api.android.database.Cursor) o5).getInt(i1);
                        i50 = i29;
                        block = 67; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 69:
                    try {
                        if (i1 != i2) { block = 72; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 70:
                    try {
                        i52 = 0;
                        o52 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 71:
                    try {
                        i62 = i18;
                        i18 = i1;
                        i1 = i62;
                        block = 73; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 72:
                    try {
                        i29 = ((api.android.database.Cursor) o5).getInt(i1);
                        o29 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i29);
                        o52 = o29;
                        block = 71; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 73:
                    try {
                        if (i1 != i2) { block = 76; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 74:
                    try {
                        i53 = i28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 75:
                    try {
                        i62 = i19;
                        i19 = i1;
                        i1 = i62;
                        block = 80; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 76:
                    try {
                        i29 = ((api.android.database.Cursor) o5).getInt(i1);
                        if (i29 == 0) { block = 78; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 77:
                    try {
                        i29 = 1;
                        block = 79; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 78:
                    try {
                        i29 = i28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 79:
                    try {
                        i53 = i29;
                        block = 75; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 80:
                    try {
                        if (i1 != i2) { block = 83; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 81:
                    try {
                        i54 = i28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 82:
                    try {
                        i62 = i20;
                        i20 = i1;
                        i1 = i62;
                        block = 87; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 83:
                    try {
                        i29 = ((api.android.database.Cursor) o5).getInt(i1);
                        if (i29 == 0) { block = 85; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 84:
                    try {
                        i29 = 1;
                        block = 86; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 85:
                    try {
                        i29 = i28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 86:
                    try {
                        i54 = i29;
                        block = 82; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 87:
                    try {
                        if (i1 != i2) { block = 90; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 88:
                    try {
                        i55 = i28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 89:
                    try {
                        i62 = i21;
                        i21 = i1;
                        i1 = i62;
                        block = 94; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 90:
                    try {
                        i29 = ((api.android.database.Cursor) o5).getInt(i1);
                        if (i29 == 0) { block = 92; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 91:
                    try {
                        i29 = 1;
                        block = 93; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 92:
                    try {
                        i29 = i28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 93:
                    try {
                        i55 = i29;
                        block = 89; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 94:
                    try {
                        if (i1 != i2) { block = 96; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 95:
                    try {
                        i56 = i28;
                        i62 = i22;
                        i22 = i1;
                        i1 = i62;
                        block = 98; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 96:
                    try {
                        i29 = ((api.android.database.Cursor) o5).getInt(i1);
                        if (i29 == 0) { block = 95; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 97:
                    try {
                        i28 = 1;
                        block = 95; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 98:
                    try {
                        if (i1 != i2) { block = 101; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 99:
                    try {
                        l57 = l33;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 100:
                    try {
                        i62 = i23;
                        i23 = i1;
                        i1 = i62;
                        block = 102; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 101:
                    try {
                        l28 = ((api.android.database.Cursor) o5).getLong(i1);
                        l57 = l28;
                        block = 100; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 102:
                    try {
                        if (i1 != i2) { block = 104; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 103:
                    try {
                        l59 = l33;
                        i62 = i24;
                        i24 = i1;
                        i1 = i62;
                        block = 105; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 104:
                    try {
                        l33 = ((api.android.database.Cursor) o5).getLong(i1);
                        block = 103; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 105:
                    try {
                        if (i1 != i2) { block = 107; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 106:
                    try {
                        i61 = 0;
                        o61 = null;
                        block = 111; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 107:
                    try {
                        i28 = ((api.android.database.Cursor) o5).isNull(i1);
                        if (i28 == 0) { block = 109; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 108:
                    try {
                        i28 = 0;
                        o28 = null;
                        block = 110; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 109:
                    try {
                        o28 = ((api.android.database.Cursor) o5).getBlob(i1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 110:
                    try {
                        o28 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o28);
                        o61 = o28;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 111:
                    try {
                        o28 = api.androidx.work.Constraints.$allocate();
                        o51 = o28;
                        ((api.androidx.work.Constraints) o51).$init(o52, i53, i54, i55, i56, l57, l59, o61);
                        o2 = ((api.android.database.Cursor) o5).getString(i0);
                        o2 = ((api.java.util.HashMap) o3).get(o2);
                        o2 = bridge.Runtime.cast(o2, api.java.util.ArrayList.class);
                        if (o2 != null) { block = 113; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 112:
                    try {
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 113:
                    try {
                        o51 = o2;
                        o2 = ((api.android.database.Cursor) o5).getString(i0);
                        o2 = ((api.java.util.HashMap) o4).get(o2);
                        o2 = bridge.Runtime.cast(o2, api.java.util.ArrayList.class);
                        if (o2 != null) { block = 115; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 114:
                    try {
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 115:
                    try {
                        o52 = o2;
                        o2 = api.androidx.work.impl.model.WorkSpec$WorkInfoPojo.$allocate();
                        o29 = o2;
                        l33 = l35;
                        l35 = l37;
                        l37 = l39;
                        o39 = o28;
                        i40 = i41;
                        o41 = o42;
                        l42 = l43;
                        l44 = l45;
                        i46 = i27;
                        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o29).$init(o30, o31, o32, l33, l35, l37, o39, i40, o41, l42, l44, i46, i47, l48, i50, o51, o52);
                        ((api.java.util.List) o15).add(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 116:
                    i27 = i26;
                    i26 = i25;
                    i25 = iA1;
                    iA1 = i17;
                    i17 = i18;
                    i18 = i19;
                    i19 = i20;
                    i20 = i21;
                    i21 = i22;
                    i22 = i23;
                    i23 = i24;
                    i24 = i1;
                    o1 = self;
                    block = 17; continue;
                case 117:
                    ((api.android.database.Cursor) o5).close();
                    if (o16 == null) { block = 119; continue; }
                case 118:
                    o0 = api.io.sentry.SpanStatus.OK;
                    o2 = o16;
                    ((api.io.sentry.ISpan) o2).h(o0);
                case 119:
                    return o15;
                case 120:
                    o0 = caughtError;
                    o2 = o3;
                    block = 126; continue;
                case 121:
                    o0 = caughtError;
                    o2 = o3;
                case 122:
                    if (o2 == null) { block = 125; continue; }
                case 123:
                    try {
                        o1 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o2).a(o1);
                        ((api.io.sentry.ISpan) o2).g(o0);
                        block = 125; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 124; continue;
                    }
                case 124:
                    try {
                        o0 = caughtError;
                        block = 126; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 124; continue;
                    }
                case 125:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 124; continue;
                    }
                case 126:
                    ((api.android.database.Cursor) o5).close();
                    if (o2 == null) { block = 128; continue; }
                case 127:
                    ((api.io.sentry.ISpan) o2).j();
                case 128:
                    throw (Throwable) o0;
            }
        }
    }

    /** getWorkInfoPojosFlow(Landroidx/sqlite/db/SupportSQLiteQuery;)LS8/e; */
    public static Object getWorkInfoPojosFlow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        o0 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) self).__db;
        o1 = "WorkProgress";
        o2 = "WorkSpec";
        o3 = "WorkTag";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o1, (api.java.lang.String) o2};
        o2 = api.androidx.work.impl.model.RawWorkInfoDao_Impl$2.$allocate();
        ((api.androidx.work.impl.model.RawWorkInfoDao_Impl$2) o2).$init(self, arg1);
        iA1 = 0;
        arg1 = null;
        arg1 = api.androidx.room.CoroutinesRoom.createFlow(o0, iA1, o1, o2);
        return arg1;
    }

    /** getWorkInfoPojosLiveData(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroidx/lifecycle/LiveData; */
    public static Object getWorkInfoPojosLiveData(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        o0 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) self).__db;
        o0 = ((api.androidx.room.RoomDatabase) o0).getInvalidationTracker();
        o1 = "WorkProgress";
        o2 = "WorkSpec";
        o3 = "WorkTag";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o1, (api.java.lang.String) o2};
        o2 = api.androidx.work.impl.model.RawWorkInfoDao_Impl$1.$allocate();
        ((api.androidx.work.impl.model.RawWorkInfoDao_Impl$1) o2).$init(self, arg1);
        iA1 = 0;
        arg1 = null;
        arg1 = ((api.androidx.room.InvalidationTracker) o0).createLiveData(o1, iA1, o2);
        return arg1;
    }
}
