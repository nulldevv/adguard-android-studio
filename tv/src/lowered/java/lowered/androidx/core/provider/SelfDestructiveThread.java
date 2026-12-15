package lowered.androidx.core.provider;

/** SelfDestructiveThread.java (androidx.core.provider.SelfDestructiveThread) */
public final class SelfDestructiveThread {
    public static final int MSG_DESTRUCTION = 0;
    public static final int MSG_INVOKE_RUNNABLE = 1;
    /** Landroid/os/Handler$Callback; */
    public Object mCallback;
    public int mDestructAfterMillisec;
    public int mGeneration;
    /** Landroid/os/Handler; */
    public Object mHandler;
    /** Ljava/lang/Object; */
    public Object mLock;
    public int mPriority;
    /** Landroid/os/HandlerThread; */
    public Object mThread;
    public String mThreadName;

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.core.provider.SelfDestructiveThread) self).mLock = o0;
        o0 = api.androidx.core.provider.SelfDestructiveThread$1.$allocate();
        ((api.androidx.core.provider.SelfDestructiveThread$1) o0).$init(self);
        ((api.androidx.core.provider.SelfDestructiveThread) self).mCallback = o0;
        ((api.androidx.core.provider.SelfDestructiveThread) self).mThreadName = arg1;
        ((api.androidx.core.provider.SelfDestructiveThread) self).mPriority = arg2;
        ((api.androidx.core.provider.SelfDestructiveThread) self).mDestructAfterMillisec = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.core.provider.SelfDestructiveThread) self).mGeneration = iA1;
        return;
    }

    /** post(Ljava/lang/Runnable;)V */
    public static void post(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.provider.SelfDestructiveThread) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.core.provider.SelfDestructiveThread) self).mThread;
                        i2 = 1;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.android.os.HandlerThread.$allocate();
                        o3 = ((api.androidx.core.provider.SelfDestructiveThread) self).mThreadName;
                        i4 = ((api.androidx.core.provider.SelfDestructiveThread) self).mPriority;
                        ((api.android.os.HandlerThread) o1).$init(o3, i4);
                        ((api.androidx.core.provider.SelfDestructiveThread) self).mThread = o1;
                        ((api.java.lang.Thread) o1).start();
                        o1 = api.android.os.Handler.$allocate();
                        o3 = ((api.androidx.core.provider.SelfDestructiveThread) self).mThread;
                        o3 = ((api.android.os.HandlerThread) o3).getLooper();
                        o4 = ((api.androidx.core.provider.SelfDestructiveThread) self).mCallback;
                        ((api.android.os.Handler) o1).$init(o3, o4);
                        ((api.androidx.core.provider.SelfDestructiveThread) self).mHandler = o1;
                        i1 = ((api.androidx.core.provider.SelfDestructiveThread) self).mGeneration;
                        i1 = i1 + i2;
                        ((api.androidx.core.provider.SelfDestructiveThread) self).mGeneration = i1;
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
                        o1 = ((api.androidx.core.provider.SelfDestructiveThread) self).mHandler;
                        i3 = 0;
                        o3 = null;
                        ((api.android.os.Handler) o1).removeMessages(i3);
                        o1 = ((api.androidx.core.provider.SelfDestructiveThread) self).mHandler;
                        arg1 = ((api.android.os.Handler) o1).obtainMessage(i2, arg1);
                        ((api.android.os.Handler) o1).sendMessage(arg1);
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

    /** getGeneration()I */
    public static int getGeneration(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.provider.SelfDestructiveThread) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.core.provider.SelfDestructiveThread) self).mGeneration;
                        bridge.Runtime.unlock(o0);
                        return i1;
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

    /** isRunning()Z */
    public static int isRunning(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.provider.SelfDestructiveThread) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.core.provider.SelfDestructiveThread) self).mThread;
                        if (o1 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = 1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** onDestruction()V */
    public static void onDestruction(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.provider.SelfDestructiveThread) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.core.provider.SelfDestructiveThread) self).mHandler;
                        i2 = 1;
                        i1 = ((api.android.os.Handler) o1).hasMessages(i2);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.androidx.core.provider.SelfDestructiveThread) self).mThread;
                        ((api.android.os.HandlerThread) o1).quit();
                        i1 = 0;
                        o1 = null;
                        ((api.androidx.core.provider.SelfDestructiveThread) self).mThread = o1;
                        ((api.androidx.core.provider.SelfDestructiveThread) self).mHandler = o1;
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
                    throw (Throwable) o1;
            }
        }
    }

    /** onInvokeRunnable(Ljava/lang/Runnable;)V */
    public static void onInvokeRunnable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Runnable) arg1).run();
                    arg1 = ((api.androidx.core.provider.SelfDestructiveThread) self).mLock;
                    bridge.Runtime.lock(arg1);
                case 1:
                    try {
                        o0 = ((api.androidx.core.provider.SelfDestructiveThread) self).mHandler;
                        i1 = 0;
                        o1 = null;
                        ((api.android.os.Handler) o0).removeMessages(i1);
                        o0 = ((api.androidx.core.provider.SelfDestructiveThread) self).mHandler;
                        o1 = ((api.android.os.Handler) o0).obtainMessage(i1);
                        i2 = ((api.androidx.core.provider.SelfDestructiveThread) self).mDestructAfterMillisec;
                        l2 = (long) i2;
                        ((api.android.os.Handler) o0).sendMessageDelayed(o1, l2);
                        bridge.Runtime.unlock(arg1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o0;
            }
        }
    }

    /** postAndReply(Ljava/util/concurrent/Callable;Landroidx/core/provider/SelfDestructiveThread$ReplyCallback;)V */
    public static void postAndReply(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.core.provider.CalleeHandler.create();
        o1 = api.androidx.core.provider.SelfDestructiveThread$2.$allocate();
        ((api.androidx.core.provider.SelfDestructiveThread$2) o1).$init(self, arg1, o0, arg2);
        ((api.androidx.core.provider.SelfDestructiveThread) self).post(o1);
        return;
    }

    /** postAndWait(Ljava/util/concurrent/Callable;I)Ljava/lang/Object; */
    public static Object postAndWait(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
                    ((api.java.util.concurrent.locks.ReentrantLock) o7).$init();
                    o8 = ((api.java.util.concurrent.locks.ReentrantLock) o7).newCondition();
                    o9 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicReference) o9).$init();
                    o10 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    i0 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o10).$init(i0);
                    o11 = api.androidx.core.provider.SelfDestructiveThread$3.$allocate();
                    o0 = o11;
                    o1 = self;
                    o2 = o9;
                    o3 = arg1;
                    o4 = o7;
                    o5 = o10;
                    o6 = o8;
                    ((api.androidx.core.provider.SelfDestructiveThread$3) o0).$init(o1, o2, o3, o4, o5, o6);
                    ((api.androidx.core.provider.SelfDestructiveThread) self).post(o11);
                    ((api.java.util.concurrent.locks.ReentrantLock) o7).lock();
                case 1:
                    try {
                        iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) o10).get();
                        if (iA1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.java.util.concurrent.atomic.AtomicReference) o9).get();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.java.util.concurrent.locks.ReentrantLock) o7).unlock();
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 13; continue;
                case 5:
                    try {
                        arg1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        l0 = (long) arg2;
                        lA1 = ((api.java.util.concurrent.TimeUnit) arg1).toNanos(l0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        lA1 = ((api.java.util.concurrent.locks.Condition) o8).awaitNanos(lA1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o10).get();
                        if (i0 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.java.util.concurrent.atomic.AtomicReference) o9).get();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    ((api.java.util.concurrent.locks.ReentrantLock) o7).unlock();
                    return arg1;
                case 10:
                    l0 = 0L;
                    i0 = Long.compare(lA1, l0);
                    if (i0 <= 0) { block = 12; continue; }
                case 11:
                    block = 6; continue;
                case 12:
                    try {
                        arg1 = api.java.lang.InterruptedException.$allocate();
                        oA2 = "timeout";
                        ((api.java.lang.InterruptedException) arg1).$init(oA2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    ((api.java.util.concurrent.locks.ReentrantLock) o7).unlock();
                    throw (Throwable) arg1;
            }
        }
    }
}
