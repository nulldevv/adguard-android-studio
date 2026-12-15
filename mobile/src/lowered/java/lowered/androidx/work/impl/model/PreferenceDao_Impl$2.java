package lowered.androidx.work.impl.model;

/** PreferenceDao_Impl.java (androidx.work.impl.model.PreferenceDao_Impl$2) */
public final class PreferenceDao_Impl$2 {
    /** Landroidx/work/impl/model/PreferenceDao_Impl; */
    public Object this$0;
    /** Landroidx/room/RoomSQLiteQuery; */
    public Object val$_statement;

    /** <init>(Landroidx/work/impl/model/PreferenceDao_Impl;Landroidx/room/RoomSQLiteQuery;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.PreferenceDao_Impl$2) self).this$0 = arg1;
        ((api.androidx.work.impl.model.PreferenceDao_Impl$2) self).val$_statement = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** call()Ljava/lang/Long; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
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
                    o2 = ((api.androidx.work.impl.model.PreferenceDao_Impl$2) self).this$0;
                    o2 = api.androidx.work.impl.model.PreferenceDao_Impl.access$000(o2);
                    o3 = ((api.androidx.work.impl.model.PreferenceDao_Impl$2) self).val$_statement;
                    i4 = 0;
                    o4 = null;
                    o2 = api.androidx.room.util.DBUtil.query(o2, o3, i4, o1);
                case 4:
                    try {
                        i3 = ((api.android.database.Cursor) o2).moveToFirst();
                        if (i3 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        i3 = ((api.android.database.Cursor) o2).isNull(i4);
                        if (i3 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        l3 = ((api.android.database.Cursor) o2).getLong(i4);
                        o1 = api.java.lang.Long.valueOf(l3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    o1 = caughtError;
                    block = 17; continue;
                case 10:
                    o1 = caughtError;
                    block = 14; continue;
                case 11:
                    ((api.android.database.Cursor) o2).close();
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o2 = api.io.sentry.SpanStatus.OK;
                    ((api.io.sentry.ISpan) o0).h(o2);
                case 13:
                    return o1;
                case 14:
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    try {
                        o3 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o3);
                        ((api.io.sentry.ISpan) o0).g(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    ((api.android.database.Cursor) o2).close();
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    ((api.io.sentry.ISpan) o0).j();
                case 19:
                    throw (Throwable) o1;
            }
        }
    }

    /** call()Ljava/lang/Object; */
    public static Object call$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.PreferenceDao_Impl$2) self).call();
        return o0;
    }

    /** finalize()V */
    public static void $finalize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.PreferenceDao_Impl$2) self).val$_statement;
        ((api.androidx.room.RoomSQLiteQuery) o0).release();
        return;
    }
}
