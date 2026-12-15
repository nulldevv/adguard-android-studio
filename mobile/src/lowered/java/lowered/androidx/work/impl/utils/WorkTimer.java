package lowered.androidx.work.impl.utils;

/** WorkTimer.java (androidx.work.impl.utils.WorkTimer) */
public final class WorkTimer {
    public static String TAG;
    /** Ljava/util/Map; */
    public Object mListeners;
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Landroidx/work/RunnableScheduler; */
    public Object mRunnableScheduler;
    /** Ljava/util/Map; */
    public Object mTimerMap;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "WorkTimer";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.utils.WorkTimer.TAG = o0;
        return;
    }

    /** <init>(Landroidx/work/RunnableScheduler;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.work.impl.utils.WorkTimer) self).mTimerMap = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.work.impl.utils.WorkTimer) self).mListeners = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.work.impl.utils.WorkTimer) self).mLock = o0;
        ((api.androidx.work.impl.utils.WorkTimer) self).mRunnableScheduler = arg1;
        return;
    }

    /** getListeners()Ljava/util/Map; */
    public static Object getListeners(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.WorkTimer) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.utils.WorkTimer) self).mListeners;
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** getTimerMap()Ljava/util/Map; */
    public static Object getTimerMap(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.WorkTimer) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.utils.WorkTimer) self).mTimerMap;
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** startTimer(Landroidx/work/impl/model/WorkGenerationalId;JLandroidx/work/impl/utils/WorkTimer$TimeLimitExceededListener;)V */
    public static void startTimer(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.WorkTimer) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.utils.WorkTimer.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Starting timer for ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                        ((api.androidx.work.impl.utils.WorkTimer) self).stopTimer(arg1);
                        o1 = api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable.$allocate();
                        ((api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable) o1).$init(self, arg1);
                        o2 = ((api.androidx.work.impl.utils.WorkTimer) self).mTimerMap;
                        ((api.java.util.Map) o2).put(arg1, o1);
                        o2 = ((api.androidx.work.impl.utils.WorkTimer) self).mListeners;
                        ((api.java.util.Map) o2).put(arg1, arg3);
                        arg1 = ((api.androidx.work.impl.utils.WorkTimer) self).mRunnableScheduler;
                        ((api.androidx.work.RunnableScheduler) arg1).scheduleWithDelay(arg2, o1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** stopTimer(Landroidx/work/impl/model/WorkGenerationalId;)V */
    public static void stopTimer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.WorkTimer) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.utils.WorkTimer) self).mTimerMap;
                        o1 = ((api.java.util.Map) o1).remove(arg1);
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.utils.WorkTimer$WorkTimerRunnable.class);
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.utils.WorkTimer.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Stopping timer for ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                        o1 = ((api.androidx.work.impl.utils.WorkTimer) self).mListeners;
                        ((api.java.util.Map) o1).remove(arg1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }
}
