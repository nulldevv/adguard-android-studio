package lowered.androidx.work.impl.utils;

/** CancelWorkRunnable.java (androidx.work.impl.utils.CancelWorkRunnable$3) */
public final class CancelWorkRunnable$3 {
    public boolean val$allowReschedule;
    public String val$name;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object val$workManagerImpl;

    /** <init>(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.androidx.work.impl.utils.CancelWorkRunnable$3) self).val$workManagerImpl = arg1;
        ((api.androidx.work.impl.utils.CancelWorkRunnable$3) self).val$name = arg2;
        ((api.androidx.work.impl.utils.CancelWorkRunnable$3) self).val$allowReschedule = arg3;
        ((api.androidx.work.impl.utils.CancelWorkRunnable) self).$init();
        return;
    }

    /** runInternal()V */
    public static void runInternal(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.CancelWorkRunnable$3) self).val$workManagerImpl;
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getWorkDatabase();
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
                        o2 = ((api.androidx.work.impl.utils.CancelWorkRunnable$3) self).val$name;
                        o1 = ((api.androidx.work.impl.model.WorkSpecDao) o1).getUnfinishedWorkWithName(o2);
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        o3 = ((api.androidx.work.impl.utils.CancelWorkRunnable$3) self).val$workManagerImpl;
                        ((api.androidx.work.impl.utils.CancelWorkRunnable) self).cancel(o3, o2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    i0 = ((api.androidx.work.impl.utils.CancelWorkRunnable$3) self).val$allowReschedule;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.work.impl.utils.CancelWorkRunnable$3) self).val$workManagerImpl;
                    ((api.androidx.work.impl.utils.CancelWorkRunnable) self).reschedulePendingWorkers(o0);
                case 8:
                    return;
                case 9:
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    throw (Throwable) o1;
            }
        }
    }
}
