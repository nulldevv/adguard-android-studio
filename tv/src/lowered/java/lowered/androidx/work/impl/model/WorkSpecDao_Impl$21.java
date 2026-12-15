package lowered.androidx.work.impl.model;

/** WorkSpecDao_Impl.java (androidx.work.impl.model.WorkSpecDao_Impl$21) */
public final class WorkSpecDao_Impl$21 {
    /** Landroidx/work/impl/model/WorkSpecDao_Impl; */
    public Object this$0;
    /** Landroidx/room/RoomSQLiteQuery; */
    public Object val$_statement;

    /** <init>(Landroidx/work/impl/model/WorkSpecDao_Impl;Landroidx/room/RoomSQLiteQuery;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) self).this$0 = arg1;
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) self).val$_statement = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** call()Ljava/lang/Object; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) self).call();
        return o0;
    }

    /** call()Ljava/util/List; */
    public static Object call$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o20 = null, o22 = null, o32 = null, o33 = null, o42 = null;
        int i2 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i21 = 0, i27 = 0, i28 = 0, i31 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0;
        long l14 = 0L, l16 = 0L, l18 = 0L, l23 = 0L, l25 = 0L, l29 = 0L, l38 = 0L, l40 = 0L;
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
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) o1).this$0;
                    o0 = api.androidx.work.impl.model.WorkSpecDao_Impl.access$000(o0);
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 4:
                    try {
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) o1).this$0;
                        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl.access$000(o0);
                        o4 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) o1).val$_statement;
                        i5 = 1;
                        o4 = api.androidx.room.util.DBUtil.query(o0, o4, i5, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 47; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 46; continue;
                    }
                case 5:
                    try {
                        o0 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o0).$init();
                        o6 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o6).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i7 = ((api.android.database.Cursor) o4).moveToNext();
                        i8 = 0;
                        o8 = null;
                        if (i7 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o7 = ((api.android.database.Cursor) o4).getString(i8);
                        o9 = ((api.java.util.HashMap) o0).get(o7);
                        o9 = bridge.Runtime.cast(o9, api.java.util.ArrayList.class);
                        if (o9 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                        ((api.java.util.HashMap) o0).put(o7, o9);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = caughtError;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o7 = ((api.android.database.Cursor) o4).getString(i8);
                        o8 = ((api.java.util.HashMap) o6).get(o7);
                        o8 = bridge.Runtime.cast(o8, api.java.util.ArrayList.class);
                        if (o8 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        o8 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o8).$init();
                        ((api.java.util.HashMap) o6).put(o7, o8);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        i7 = -1;
                        ((api.android.database.Cursor) o4).moveToPosition(i7);
                        o7 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) o1).this$0;
                        api.androidx.work.impl.model.WorkSpecDao_Impl.access$100(o7, o0);
                        o7 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) o1).this$0;
                        api.androidx.work.impl.model.WorkSpecDao_Impl.access$200(o7, o6);
                        o7 = api.java.util.ArrayList.$allocate();
                        i9 = ((api.android.database.Cursor) o4).getCount();
                        ((api.java.util.ArrayList) o7).$init(i9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        i9 = ((api.android.database.Cursor) o4).moveToNext();
                        if (i9 == 0) { block = 40; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        i9 = ((api.android.database.Cursor) o4).isNull(i8);
                        if (i9 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        o11 = o2;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        o9 = ((api.android.database.Cursor) o4).getString(i8);
                        o11 = o9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        i9 = ((api.android.database.Cursor) o4).getInt(i5);
                        o12 = api.androidx.work.impl.model.WorkTypeConverters.intToState(i9);
                        i9 = 2;
                        i10 = ((api.android.database.Cursor) o4).isNull(i9);
                        if (i10 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    try {
                        o9 = o2;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    try {
                        o9 = ((api.android.database.Cursor) o4).getBlob(i9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 20:
                    try {
                        o13 = api.androidx.work.Data.fromByteArray(o9);
                        i9 = 3;
                        i21 = ((api.android.database.Cursor) o4).getInt(i9);
                        i9 = 4;
                        i28 = ((api.android.database.Cursor) o4).getInt(i9);
                        i9 = 13;
                        l14 = ((api.android.database.Cursor) o4).getLong(i9);
                        i9 = 14;
                        l16 = ((api.android.database.Cursor) o4).getLong(i9);
                        i9 = 15;
                        l18 = ((api.android.database.Cursor) o4).getLong(i9);
                        i9 = 16;
                        i9 = ((api.android.database.Cursor) o4).getInt(i9);
                        o22 = api.androidx.work.impl.model.WorkTypeConverters.intToBackoffPolicy(i9);
                        i9 = 17;
                        l23 = ((api.android.database.Cursor) o4).getLong(i9);
                        i9 = 18;
                        l25 = ((api.android.database.Cursor) o4).getLong(i9);
                        i9 = 19;
                        i27 = ((api.android.database.Cursor) o4).getInt(i9);
                        i9 = 20;
                        l29 = ((api.android.database.Cursor) o4).getLong(i9);
                        i9 = 21;
                        i31 = ((api.android.database.Cursor) o4).getInt(i9);
                        i9 = 5;
                        i9 = ((api.android.database.Cursor) o4).getInt(i9);
                        o33 = api.androidx.work.impl.model.WorkTypeConverters.intToNetworkType(i9);
                        i9 = 6;
                        i9 = ((api.android.database.Cursor) o4).getInt(i9);
                        if (i9 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 21:
                    try {
                        i34 = i5;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 22:
                    try {
                        i34 = i8;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 23:
                    try {
                        i9 = 7;
                        i9 = ((api.android.database.Cursor) o4).getInt(i9);
                        if (i9 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 24:
                    try {
                        i35 = i5;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 25:
                    try {
                        i35 = i8;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 26:
                    try {
                        i9 = 8;
                        i9 = ((api.android.database.Cursor) o4).getInt(i9);
                        if (i9 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 27:
                    try {
                        i36 = i5;
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 28:
                    try {
                        i36 = i8;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 29:
                    try {
                        i9 = 9;
                        i9 = ((api.android.database.Cursor) o4).getInt(i9);
                        if (i9 == 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 30:
                    try {
                        i37 = i5;
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 31:
                    try {
                        i37 = i8;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 32:
                    try {
                        i9 = 10;
                        l38 = ((api.android.database.Cursor) o4).getLong(i9);
                        i9 = 11;
                        l40 = ((api.android.database.Cursor) o4).getLong(i9);
                        i9 = 12;
                        i10 = ((api.android.database.Cursor) o4).isNull(i9);
                        if (i10 == 0) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 33:
                    try {
                        o9 = o2;
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 34:
                    try {
                        o9 = ((api.android.database.Cursor) o4).getBlob(i9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 35:
                    try {
                        o42 = api.androidx.work.impl.model.WorkTypeConverters.byteArrayToSetOfTriggers(o9);
                        o20 = api.androidx.work.Constraints.$allocate();
                        o32 = o20;
                        ((api.androidx.work.Constraints) o32).$init(o33, i34, i35, i36, i37, l38, l40, o42);
                        o9 = ((api.android.database.Cursor) o4).getString(i8);
                        o9 = ((api.java.util.HashMap) o0).get(o9);
                        o9 = bridge.Runtime.cast(o9, api.java.util.ArrayList.class);
                        if (o9 != null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 36:
                    try {
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 37:
                    try {
                        o32 = o9;
                        o9 = ((api.android.database.Cursor) o4).getString(i8);
                        o9 = ((api.java.util.HashMap) o6).get(o9);
                        o9 = bridge.Runtime.cast(o9, api.java.util.ArrayList.class);
                        if (o9 != null) { block = 39; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 38:
                    try {
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 39:
                    try {
                        o33 = o9;
                        o9 = api.androidx.work.impl.model.WorkSpec$WorkInfoPojo.$allocate();
                        o10 = o9;
                        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o10).$init(o11, o12, o13, l14, l16, l18, o20, i21, o22, l23, l25, i27, i28, l29, i31, o32, o33);
                        ((api.java.util.List) o7).add(o9);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 40:
                    try {
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) o1).this$0;
                        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl.access$000(o0);
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                        if (o3 == null) { block = 42; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 41:
                    try {
                        o0 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o3).a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 42:
                    try {
                        ((api.android.database.Cursor) o4).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 47; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 46; continue;
                    }
                case 43:
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) o1).this$0;
                    o0 = api.androidx.work.impl.model.WorkSpecDao_Impl.access$000(o0);
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    if (o3 == null) { block = 45; continue; }
                case 44:
                    ((api.io.sentry.ISpan) o3).j();
                case 45:
                    return o7;
                case 46:
                    o0 = caughtError;
                    block = 52; continue;
                case 47:
                    o0 = caughtError;
                    block = 49; continue;
                case 48:
                    try {
                        ((api.android.database.Cursor) o4).close();
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 47; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 46; continue;
                    }
                case 49:
                    if (o3 == null) { block = 51; continue; }
                case 50:
                    try {
                        o2 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o3).a(o2);
                        ((api.io.sentry.ISpan) o3).g(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 46; continue;
                    }
                case 51:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 46; continue;
                    }
                case 52:
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) o1).this$0;
                    o2 = api.androidx.work.impl.model.WorkSpecDao_Impl.access$000(o2);
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o3 == null) { block = 54; continue; }
                case 53:
                    ((api.io.sentry.ISpan) o3).j();
                case 54:
                    throw (Throwable) o0;
            }
        }
    }

    /** finalize()V */
    public static void $finalize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$21) self).val$_statement;
        ((api.androidx.room.RoomSQLiteQuery) o0).release();
        return;
    }
}
