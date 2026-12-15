package lowered.androidx.work.impl.utils;

/** WorkTimer.java (androidx.work.impl.utils.WorkTimer$WorkTimerRunnable) */
public final class WorkTimer$WorkTimerRunnable {
    public static final String TAG = "WrkTimerRunnable";
    /** Landroidx/work/impl/model/WorkGenerationalId; */
    public Object mWorkGenerationalId;
    /** Landroidx/work/impl/utils/WorkTimer; */
    public Object mWorkTimer;

    /** <init>(Landroidx/work/impl/utils/WorkTimer;Landroidx/work/impl/model/WorkGenerationalId;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable) self).mWorkTimer = arg1;
        ((api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable) self).mWorkGenerationalId = arg2;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable) self).mWorkTimer;
                    o0 = ((api.androidx.work.impl.utils.WorkTimer) o0).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable) self).mWorkTimer;
                        o1 = ((api.androidx.work.impl.utils.WorkTimer) o1).mTimerMap;
                        o2 = ((api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable) self).mWorkGenerationalId;
                        o1 = ((api.java.util.Map) o1).remove(o2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable.class);
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable) self).mWorkTimer;
                        o1 = ((api.androidx.work.impl.utils.WorkTimer) o1).mListeners;
                        o2 = ((api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable) self).mWorkGenerationalId;
                        o1 = ((api.java.util.Map) o1).remove(o2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.utils.WorkTimer$TimeLimitExceededListener.class);
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable) self).mWorkGenerationalId;
                        ((api.androidx.work.impl.utils.WorkTimer$TimeLimitExceededListener) o1).onTimeLimitExceeded(o2);
                        block = 6; continue;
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
                        o1 = api.androidx.work.Logger.get();
                        o2 = "WrkTimerRunnable";
                        o3 = "Timer with %s is already marked as complete.";
                        o4 = ((api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable) self).mWorkGenerationalId;
                        o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                        o3 = api.java.lang.String.format(o3, o4);
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    throw (Throwable) o1;
            }
        }
    }
}
