package lowered.androidx.work.impl.model;

/** WorkSpecDao_Impl.java (androidx.work.impl.model.WorkSpecDao_Impl$18) */
public final class WorkSpecDao_Impl$18 {
    /** Landroidx/work/impl/model/WorkSpecDao_Impl; */
    public Object this$0;
    /** Landroidx/room/RoomSQLiteQuery; */
    public Object val$_statement;

    /** <init>(Landroidx/work/impl/model/WorkSpecDao_Impl;Landroidx/room/RoomSQLiteQuery;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$18) self).this$0 = arg1;
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$18) self).val$_statement = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** call()Ljava/lang/Object; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$18) self).call();
        return o0;
    }

    /** call()Ljava/util/List; */
    public static Object call$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0, i5 = 0;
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
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$18) self).this$0;
                    o2 = api.androidx.work.impl.model.WorkSpecDao_Impl.access$000(o2);
                    ((api.androidx.room.RoomDatabase) o2).beginTransaction();
                case 4:
                    try {
                        o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$18) self).this$0;
                        o2 = api.androidx.work.impl.model.WorkSpecDao_Impl.access$000(o2);
                        o3 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$18) self).val$_statement;
                        i4 = 0;
                        o4 = null;
                        o2 = api.androidx.room.util.DBUtil.query(o2, o3, i4, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 5:
                    try {
                        o3 = api.java.util.ArrayList.$allocate();
                        i5 = ((api.android.database.Cursor) o2).getCount();
                        ((api.java.util.ArrayList) o3).$init(i5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        i5 = ((api.android.database.Cursor) o2).moveToNext();
                        if (i5 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        i5 = ((api.android.database.Cursor) o2).isNull(i4);
                        if (i5 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        o5 = o1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        o5 = ((api.android.database.Cursor) o2).getString(i4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        ((api.java.util.List) o3).add(o5);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o1 = caughtError;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$18) self).this$0;
                        o1 = api.androidx.work.impl.model.WorkSpecDao_Impl.access$000(o1);
                        ((api.androidx.room.RoomDatabase) o1).setTransactionSuccessful();
                        if (o0 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        o1 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o0).a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        ((api.android.database.Cursor) o2).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 15:
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$18) self).this$0;
                    o1 = api.androidx.work.impl.model.WorkSpecDao_Impl.access$000(o1);
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.io.sentry.ISpan) o0).j();
                case 17:
                    return o3;
                case 18:
                    o1 = caughtError;
                    block = 24; continue;
                case 19:
                    o1 = caughtError;
                    block = 21; continue;
                case 20:
                    try {
                        ((api.android.database.Cursor) o2).close();
                        throw (Throwable) o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 21:
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    try {
                        o2 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o0).a(o2);
                        ((api.io.sentry.ISpan) o0).g(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 23:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 24:
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$18) self).this$0;
                    o2 = api.androidx.work.impl.model.WorkSpecDao_Impl.access$000(o2);
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    ((api.io.sentry.ISpan) o0).j();
                case 26:
                    throw (Throwable) o1;
            }
        }
    }

    /** finalize()V */
    public static void $finalize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpecDao_Impl$18) self).val$_statement;
        ((api.androidx.room.RoomSQLiteQuery) o0).release();
        return;
    }
}
