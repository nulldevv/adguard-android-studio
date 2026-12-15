package lowered.androidx.work.impl.utils;

/** CancelWorkRunnable.java (androidx.work.impl.utils.CancelWorkRunnable$4) */
public final class CancelWorkRunnable$4 {
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object val$workManagerImpl;

    /** <init>(Landroidx/work/impl/WorkManagerImpl;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.work.impl.utils.CancelWorkRunnable$4) self).val$workManagerImpl = arg1;
        ((api.androidx.work.impl.utils.CancelWorkRunnable) self).$init();
        return;
    }

    /** runInternal()V */
    public static void runInternal(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.CancelWorkRunnable$4) self).val$workManagerImpl;
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getWorkDatabase();
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
                        o1 = ((api.androidx.work.impl.model.WorkSpecDao) o1).getAllUnfinishedWork();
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
                        o3 = ((api.androidx.work.impl.utils.CancelWorkRunnable$4) self).val$workManagerImpl;
                        ((api.androidx.work.impl.utils.CancelWorkRunnable) self).cancel(o3, o2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.androidx.work.impl.utils.PreferenceUtils.$allocate();
                        o2 = ((api.androidx.work.impl.utils.CancelWorkRunnable$4) self).val$workManagerImpl;
                        o2 = ((api.androidx.work.impl.WorkManagerImpl) o2).getWorkDatabase();
                        ((api.androidx.work.impl.utils.PreferenceUtils) o1).$init(o2);
                        o2 = ((api.androidx.work.impl.utils.CancelWorkRunnable$4) self).val$workManagerImpl;
                        o2 = ((api.androidx.work.impl.WorkManagerImpl) o2).getConfiguration();
                        o2 = ((api.androidx.work.Configuration) o2).getClock();
                        l2 = ((api.androidx.work.Clock) o2).currentTimeMillis();
                        ((api.androidx.work.impl.utils.PreferenceUtils) o1).setLastCancelAllTimeMillis(l2);
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    return;
                case 7:
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    throw (Throwable) o1;
            }
        }
    }
}
