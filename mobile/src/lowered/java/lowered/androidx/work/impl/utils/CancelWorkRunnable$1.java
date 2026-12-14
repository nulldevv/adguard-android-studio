package lowered.androidx.work.impl.utils;

/** androidx.work.impl.utils.CancelWorkRunnable$1 */
public final class CancelWorkRunnable$1 {
    /** Ljava/util/UUID; */
    public Object val$id;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object val$workManagerImpl;

    /** <init>(Landroidx/work/impl/WorkManagerImpl;Ljava/util/UUID;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.utils.CancelWorkRunnable$1) self).val$workManagerImpl = arg1;
        ((api.androidx.work.impl.utils.CancelWorkRunnable$1) self).val$id = arg2;
        ((api.androidx.work.impl.utils.CancelWorkRunnable) self).$init();
        return;
    }

    /** runInternal()V */
    public static void runInternal(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.CancelWorkRunnable$1) self).val$workManagerImpl;
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getWorkDatabase();
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.utils.CancelWorkRunnable$1) self).val$workManagerImpl;
                        o2 = ((api.androidx.work.impl.utils.CancelWorkRunnable$1) self).val$id;
                        o2 = ((api.java.util.UUID) o2).$toString();
                        ((api.androidx.work.impl.utils.CancelWorkRunnable) self).cancel(o1, o2);
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    o0 = ((api.androidx.work.impl.utils.CancelWorkRunnable$1) self).val$workManagerImpl;
                    ((api.androidx.work.impl.utils.CancelWorkRunnable) self).reschedulePendingWorkers(o0);
                    return;
                case 3:
                    o1 = caughtError;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    throw (Throwable) o1;
            }
        }
    }
}
