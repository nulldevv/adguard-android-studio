package lowered.androidx.work.impl.utils;

/** WorkProgressUpdater.java (androidx.work.impl.utils.WorkProgressUpdater$1) */
public final class WorkProgressUpdater$1 {
    /** Landroidx/work/impl/utils/WorkProgressUpdater; */
    public Object this$0;
    /** Landroidx/work/Data; */
    public Object val$data;
    /** Landroidx/work/impl/utils/futures/SettableFuture; */
    public Object val$future;
    /** Ljava/util/UUID; */
    public Object val$id;

    /** <init>(Landroidx/work/impl/utils/WorkProgressUpdater;Ljava/util/UUID;Landroidx/work/Data;Landroidx/work/impl/utils/futures/SettableFuture;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).this$0 = arg1;
        ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).val$id = arg2;
        ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).val$data = arg3;
        ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).val$future = arg4;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).val$id;
                    o0 = ((api.java.util.UUID) o0).$toString();
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.utils.WorkProgressUpdater.TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Updating progress for ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).val$id;
                    ((api.java.lang.StringBuilder) o3).append$2(o4);
                    o4 = " (";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).val$data;
                    ((api.java.lang.StringBuilder) o3).append$2(o4);
                    o4 = ")";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, o3);
                    o1 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).this$0;
                    o1 = ((api.androidx.work.impl.utils.WorkProgressUpdater) o1).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o1).beginTransaction();
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).this$0;
                        o1 = ((api.androidx.work.impl.utils.WorkProgressUpdater) o1).mWorkDatabase;
                        o1 = ((api.androidx.work.impl.WorkDatabase) o1).workSpecDao();
                        o1 = ((api.androidx.work.impl.model.WorkSpecDao) o1).getWorkSpec(o0);
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.work.impl.model.WorkSpec) o1).state;
                        o3 = api.androidx.work.WorkInfo$State.RUNNING;
                        if (o1 != o3) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.work.impl.model.WorkProgress.$allocate();
                        o2 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).val$data;
                        ((api.androidx.work.impl.model.WorkProgress) o1).$init(o0, o2);
                        o0 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).this$0;
                        o0 = ((api.androidx.work.impl.utils.WorkProgressUpdater) o0).mWorkDatabase;
                        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workProgressDao();
                        ((api.androidx.work.impl.model.WorkProgressDao) o0).insert(o1);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Ignoring setProgressAsync(...). WorkSpec (";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        o0 = ") is not in a RUNNING state.";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).warning(o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).val$future;
                        i1 = 0;
                        o1 = null;
                        ((api.androidx.work.impl.utils.futures.SettableFuture) o0).set(o1);
                        o0 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).this$0;
                        o0 = ((api.androidx.work.impl.utils.WorkProgressUpdater) o0).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    o0 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).this$0;
                    o0 = ((api.androidx.work.impl.utils.WorkProgressUpdater) o0).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    block = 11; continue;
                case 8:
                    try {
                        o0 = "Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.";
                        o1 = api.java.lang.IllegalStateException.$allocate();
                        ((api.java.lang.IllegalStateException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.utils.WorkProgressUpdater.TAG;
                        o3 = "Error updating Worker progress";
                        ((api.androidx.work.Logger) o1).error(o2, o3, o0);
                        o1 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).val$future;
                        ((api.androidx.work.impl.utils.futures.SettableFuture) o1).setException(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    block = 7; continue;
                case 11:
                    return;
                case 12:
                    o0 = caughtError;
                    o1 = ((api.androidx.work.impl.utils.WorkProgressUpdater$1) self).this$0;
                    o1 = ((api.androidx.work.impl.utils.WorkProgressUpdater) o1).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    throw (Throwable) o0;
            }
        }
    }
}
