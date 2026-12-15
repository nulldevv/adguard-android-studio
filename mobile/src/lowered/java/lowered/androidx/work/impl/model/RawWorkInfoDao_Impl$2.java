package lowered.androidx.work.impl.model;

/** RawWorkInfoDao_Impl.java (androidx.work.impl.model.RawWorkInfoDao_Impl$2) */
public final class RawWorkInfoDao_Impl$2 {
    /** Landroidx/work/impl/model/RawWorkInfoDao_Impl; */
    public Object this$0;
    /** Landroidx/sqlite/db/SupportSQLiteQuery; */
    public Object val$_internalQuery;

    /** <init>(Landroidx/work/impl/model/RawWorkInfoDao_Impl;Landroidx/sqlite/db/SupportSQLiteQuery;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.RawWorkInfoDao_Impl$2) self).this$0 = arg1;
        ((api.androidx.work.impl.model.RawWorkInfoDao_Impl$2) self).val$_internalQuery = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** call()Ljava/lang/Object; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl$2) self).call();
        return o0;
    }

    /** call()Ljava/util/List; */
    public static Object call$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o40 = null, o42 = null, o43 = null, o52 = null, o53 = null, o62 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i41 = 0, i42 = 0, i43 = 0, i47 = 0, i48 = 0, i51 = 0, i53 = 0, i54 = 0, i55 = 0, i56 = 0, i57 = 0, i62 = 0, i63 = 0;
        long l29 = 0L, l34 = 0L, l36 = 0L, l38 = 0L, l40 = 0L, l43 = 0L, l44 = 0L, l45 = 0L, l46 = 0L, l49 = 0L, l58 = 0L, l60 = 0L;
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
                    o0 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl$2) o1).this$0;
                    o0 = api.androidx.work.impl.model.RawWorkInfoDao_Impl.access$000(o0);
                    o4 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl$2) o1).val$_internalQuery;
                    i5 = 1;
                    o4 = api.androidx.room.util.DBUtil.query(o0, o4, i5, o2);
                case 4:
                    try {
                        o0 = "id";
                        i0 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o0);
                        o6 = "state";
                        i6 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o6);
                        o7 = "output";
                        i7 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o7);
                        o8 = "initial_delay";
                        i8 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o8);
                        o9 = "interval_duration";
                        i9 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o9);
                        o10 = "flex_duration";
                        i10 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o10);
                        o11 = "run_attempt_count";
                        i11 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o11);
                        o12 = "backoff_policy";
                        i12 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o12);
                        o13 = "backoff_delay_duration";
                        i13 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o13);
                        o14 = "last_enqueue_time";
                        i14 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o14);
                        o15 = "period_count";
                        i15 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o15);
                        o2 = "generation";
                        i2 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o2);
                        o5 = "next_schedule_time_override";
                        i5 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o5);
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
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o3);
                        i17 = i3;
                        o3 = "required_network_type";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o3);
                        i18 = i3;
                        o3 = "requires_charging";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o3);
                        i19 = i3;
                        o3 = "requires_device_idle";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o3);
                        i20 = i3;
                        o3 = "requires_battery_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o3);
                        i21 = i3;
                        o3 = "requires_storage_not_low";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o3);
                        i22 = i3;
                        o3 = "trigger_content_update_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o3);
                        i23 = i3;
                        o3 = "trigger_max_content_delay";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o3);
                        i24 = i3;
                        o3 = "content_uri_triggers";
                        i3 = api.androidx.room.util.CursorUtil.getColumnIndex(o4, o3);
                        i25 = i3;
                        o3 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o3).$init();
                        i26 = i5;
                        o5 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o5).$init();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        i27 = ((api.android.database.Cursor) o4).moveToNext();
                        if (i27 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        i27 = i2;
                        o2 = ((api.android.database.Cursor) o4).getString(i0);
                        o28 = ((api.java.util.HashMap) o3).get(o2);
                        o28 = bridge.Runtime.cast(o28, api.java.util.ArrayList.class);
                        if (o28 != null) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        i28 = i15;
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
                        i28 = i15;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.android.database.Cursor) o4).getString(i0);
                        o15 = ((api.java.util.HashMap) o5).get(o2);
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
                        ((api.java.util.HashMap) o5).put(o2, o15);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        i2 = i27;
                        i15 = i28;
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
                        i27 = i2;
                        i28 = i15;
                        i2 = -1;
                        ((api.android.database.Cursor) o4).moveToPosition(i2);
                        o15 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl$2) o1).this$0;
                        api.androidx.work.impl.model.RawWorkInfoDao_Impl.access$100(o15, o3);
                        o15 = ((api.androidx.work.impl.model.RawWorkInfoDao_Impl$2) o1).this$0;
                        api.androidx.work.impl.model.RawWorkInfoDao_Impl.access$200(o15, o5);
                        o15 = api.java.util.ArrayList.$allocate();
                        i2 = ((api.android.database.Cursor) o4).getCount();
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
                        i2 = ((api.android.database.Cursor) o4).moveToNext();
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
                        i31 = 0;
                        o31 = null;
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
                        i29 = ((api.android.database.Cursor) o4).isNull(i0);
                        if (i29 == 0) { block = 22; continue; }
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
                        o29 = ((api.android.database.Cursor) o4).getString(i0);
                        o31 = o29;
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
                        i32 = 0;
                        o32 = null;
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
                        i29 = ((api.android.database.Cursor) o4).getInt(i6);
                        o29 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i29);
                        o32 = o29;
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
                        i33 = 0;
                        o33 = null;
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
                        i2 = ((api.android.database.Cursor) o4).isNull(i7);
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
                        o2 = ((api.android.database.Cursor) o4).getBlob(i7);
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
                        o33 = o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 32:
                    try {
                        l34 = 0L;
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
                        l36 = l34;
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
                        l29 = ((api.android.database.Cursor) o4).getLong(i8);
                        l36 = l29;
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
                        l38 = l34;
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
                        l29 = ((api.android.database.Cursor) o4).getLong(i9);
                        l38 = l29;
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
                        l40 = l34;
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
                        l29 = ((api.android.database.Cursor) o4).getLong(i10);
                        l40 = l29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 41:
                    try {
                        i29 = 0;
                        o29 = null;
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
                        i42 = i29;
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
                        i30 = ((api.android.database.Cursor) o4).getInt(i11);
                        i42 = i30;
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
                        i43 = 0;
                        o43 = null;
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
                        i30 = ((api.android.database.Cursor) o4).getInt(i12);
                        o30 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i30);
                        o43 = o30;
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
                        l44 = l34;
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
                        l44 = ((api.android.database.Cursor) o4).getLong(i13);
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
                        i1 = i28;
                        l46 = l34;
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
                        l46 = ((api.android.database.Cursor) o4).getLong(i14);
                        i1 = i28;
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
                        i28 = i29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 55:
                    try {
                        i63 = i27;
                        i27 = i1;
                        i1 = i63;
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
                        i28 = ((api.android.database.Cursor) o4).getInt(i1);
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
                        i48 = i29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 59:
                    try {
                        i63 = i26;
                        i26 = i1;
                        i1 = i63;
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
                        i30 = ((api.android.database.Cursor) o4).getInt(i1);
                        i48 = i30;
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
                        l49 = l34;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 63:
                    try {
                        i63 = i17;
                        i17 = i1;
                        i1 = i63;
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
                        l49 = ((api.android.database.Cursor) o4).getLong(i1);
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
                        i51 = i29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 67:
                    try {
                        i63 = i18;
                        i18 = i1;
                        i1 = i63;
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
                        i30 = ((api.android.database.Cursor) o4).getInt(i1);
                        i51 = i30;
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
                        i53 = 0;
                        o53 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 71:
                    try {
                        i63 = i19;
                        i19 = i1;
                        i1 = i63;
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
                        i30 = ((api.android.database.Cursor) o4).getInt(i1);
                        o30 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i30);
                        o53 = o30;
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
                        i54 = i29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 75:
                    try {
                        i63 = i20;
                        i20 = i1;
                        i1 = i63;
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
                        i30 = ((api.android.database.Cursor) o4).getInt(i1);
                        if (i30 == 0) { block = 78; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 77:
                    try {
                        i30 = 1;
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
                        i30 = i29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 79:
                    try {
                        i54 = i30;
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
                        i55 = i29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 82:
                    try {
                        i63 = i21;
                        i21 = i1;
                        i1 = i63;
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
                        i30 = ((api.android.database.Cursor) o4).getInt(i1);
                        if (i30 == 0) { block = 85; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 84:
                    try {
                        i30 = 1;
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
                        i30 = i29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 86:
                    try {
                        i55 = i30;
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
                        i56 = i29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 89:
                    try {
                        i63 = i22;
                        i22 = i1;
                        i1 = i63;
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
                        i30 = ((api.android.database.Cursor) o4).getInt(i1);
                        if (i30 == 0) { block = 92; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 91:
                    try {
                        i30 = 1;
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
                        i30 = i29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 93:
                    try {
                        i56 = i30;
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
                        i57 = i29;
                        i63 = i23;
                        i23 = i1;
                        i1 = i63;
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
                        i30 = ((api.android.database.Cursor) o4).getInt(i1);
                        if (i30 == 0) { block = 95; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 97:
                    try {
                        i29 = 1;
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
                        l58 = l34;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 100:
                    try {
                        i63 = i24;
                        i24 = i1;
                        i1 = i63;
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
                        l29 = ((api.android.database.Cursor) o4).getLong(i1);
                        l58 = l29;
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
                        l60 = l34;
                        i63 = i25;
                        i25 = i1;
                        i1 = i63;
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
                        l34 = ((api.android.database.Cursor) o4).getLong(i1);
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
                        i62 = 0;
                        o62 = null;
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
                        i29 = ((api.android.database.Cursor) o4).isNull(i1);
                        if (i29 == 0) { block = 109; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 108:
                    try {
                        i29 = 0;
                        o29 = null;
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
                        o29 = ((api.android.database.Cursor) o4).getBlob(i1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 110:
                    try {
                        o29 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o29);
                        o62 = o29;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 111:
                    try {
                        o29 = api.androidx.work.Constraints.$allocate();
                        o52 = o29;
                        ((api.androidx.work.Constraints) o52).$init(o53, i54, i55, i56, i57, l58, l60, o62);
                        o2 = ((api.android.database.Cursor) o4).getString(i0);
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
                        o52 = o2;
                        o2 = ((api.android.database.Cursor) o4).getString(i0);
                        o2 = ((api.java.util.HashMap) o5).get(o2);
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
                        o53 = o2;
                        o2 = api.androidx.work.impl.model.WorkSpec$WorkInfoPojo.$allocate();
                        o30 = o2;
                        l34 = l36;
                        l36 = l38;
                        l38 = l40;
                        o40 = o29;
                        i41 = i42;
                        o42 = o43;
                        l43 = l44;
                        l45 = l46;
                        i47 = i28;
                        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o30).$init(o31, o32, o33, l34, l36, l38, o40, i41, o42, l43, l45, i47, i48, l49, i51, o52, o53);
                        ((api.java.util.List) o15).add(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 116:
                    i28 = i27;
                    i27 = i26;
                    i26 = i17;
                    i17 = i18;
                    i18 = i19;
                    i19 = i20;
                    i20 = i21;
                    i21 = i22;
                    i22 = i23;
                    i23 = i24;
                    i24 = i25;
                    i25 = i1;
                    o1 = self;
                    block = 17; continue;
                case 117:
                    ((api.android.database.Cursor) o4).close();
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
                    ((api.android.database.Cursor) o4).close();
                    if (o2 == null) { block = 128; continue; }
                case 127:
                    ((api.io.sentry.ISpan) o2).j();
                case 128:
                    throw (Throwable) o0;
            }
        }
    }
}
