package lowered.androidx.work.impl.model;

/** WorkSpecDao_Impl.java (androidx.work.impl.model.WorkSpecDao_Impl$25) */
public final class WorkSpecDao_Impl$25 {
    /** Landroidx/work/impl/model/WorkSpecDao_Impl; */
    public Object this$0;
    /** Landroidx/room/RoomSQLiteQuery; */
    public Object val$_statement;

    /** <init>(Landroidx/work/impl/model/WorkSpecDao_Impl;Landroidx/room/RoomSQLiteQuery;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$25) self).this$0 = arg1;
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$25) self).val$_statement = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** call()Ljava/lang/Long; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        long l2 = 0L;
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$25) self).this$0;
                    o2 = api.androidx.work.impl.model.WorkSpecDao_Impl.access$000(o2);
                    o3 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$25) self).val$_statement;
                    i4 = 0;
                    o4 = null;
                    o1 = api.androidx.room.util.DBUtil.query(o2, o3, i4, o1);
                case 4:
                    try {
                        i2 = ((api.android.database.Cursor) o1).moveToFirst();
                        if (i2 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        l2 = ((api.android.database.Cursor) o1).getLong(i4);
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o2 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o2 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        l2 = 0L;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o2 = api.java.lang.Long.valueOf(l2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    ((api.android.database.Cursor) o1).close();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = api.io.sentry.SpanStatus.OK;
                    ((api.io.sentry.ISpan) o0).h(o1);
                case 12:
                    return o2;
                case 13:
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    try {
                        o3 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o3);
                        ((api.io.sentry.ISpan) o0).g(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    ((api.android.database.Cursor) o1).close();
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    ((api.io.sentry.ISpan) o0).j();
                case 18:
                    throw (Throwable) o2;
            }
        }
    }

    /** call()Ljava/lang/Object; */
    public static Object call$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$25) self).call();
        return o0;
    }

    /** finalize()V */
    public static void $finalize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$25) self).val$_statement;
        ((api.androidx.room.RoomSQLiteQuery) o0).release();
        return;
    }
}
