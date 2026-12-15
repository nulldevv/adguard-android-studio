package lowered.androidx.core.os;

/** CancellationSignal.java (androidx.core.os.CancellationSignal) */
public final class CancellationSignal {
    public boolean mCancelInProgress;
    /** Ljava/lang/Object; */
    public Object mCancellationSignalObj;
    public boolean mIsCanceled;
    /** Landroidx/core/os/CancellationSignal$OnCancelListener; */
    public Object mOnCancelListener;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** waitForCancelFinishedLocked()V */
    public static void waitForCancelFinishedLocked(Object self) throws Throwable {
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.os.CancellationSignal) self).mCancelInProgress;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    try {
                        ((api.java.lang.Object) self).$wait();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 0; continue;
                    }
                case 2:
                    block = 0; continue;
                case 3:
                    return;
            }
        }
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.core.os.CancellationSignal) self).mIsCanceled;
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = 1;
                        ((api.androidx.core.os.CancellationSignal) self).mIsCanceled = i0;
                        ((api.androidx.core.os.CancellationSignal) self).mCancelInProgress = i0;
                        o0 = ((api.androidx.core.os.CancellationSignal) self).mOnCancelListener;
                        o1 = ((api.androidx.core.os.CancellationSignal) self).mCancellationSignalObj;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    try {
                        ((api.androidx.core.os.CancellationSignal$OnCancelListener) o0).onCancel();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        if (o1 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o1 = bridge.Runtime.cast(o1, api.android.os.CancellationSignal.class);
                        ((api.android.os.CancellationSignal) o1).cancel();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    block = 17; continue;
                case 11:
                    bridge.Runtime.lock(self);
                case 12:
                    try {
                        ((api.androidx.core.os.CancellationSignal) self).mCancelInProgress = i2;
                        ((api.java.lang.Object) self).$notifyAll();
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    throw (Throwable) o0;
                case 14:
                    o0 = caughtError;
                case 15:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    throw (Throwable) o0;
                case 17:
                    bridge.Runtime.lock(self);
                case 18:
                    try {
                        ((api.androidx.core.os.CancellationSignal) self).mCancelInProgress = i2;
                        ((api.java.lang.Object) self).$notifyAll();
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        o0 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 20:
                    throw (Throwable) o0;
                case 21:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 22:
                    throw (Throwable) o0;
            }
        }
    }

    /** getCancellationSignalObject()Ljava/lang/Object; */
    public static Object getCancellationSignalObject(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.core.os.CancellationSignal) self).mCancellationSignalObj;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.android.os.CancellationSignal.$allocate();
                        ((api.android.os.CancellationSignal) o0).$init();
                        ((api.androidx.core.os.CancellationSignal) self).mCancellationSignalObj = o0;
                        i1 = ((api.androidx.core.os.CancellationSignal) self).mIsCanceled;
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.android.os.CancellationSignal) o0).cancel();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.androidx.core.os.CancellationSignal) self).mCancellationSignalObj;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) o0;
            }
        }
    }

    /** isCanceled()Z */
    public static int isCanceled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.core.os.CancellationSignal) self).mIsCanceled;
                        bridge.Runtime.unlock(self);
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o0;
            }
        }
    }

    /** setOnCancelListener(Landroidx/core/os/CancellationSignal$OnCancelListener;)V */
    public static void setOnCancelListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.androidx.core.os.CancellationSignal) self).waitForCancelFinishedLocked();
                        o0 = ((api.androidx.core.os.CancellationSignal) self).mOnCancelListener;
                        if (o0 != arg1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.core.os.CancellationSignal) self).mOnCancelListener = arg1;
                        i0 = ((api.androidx.core.os.CancellationSignal) self).mIsCanceled;
                        if (i0 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (arg1 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    ((api.androidx.core.os.CancellationSignal$OnCancelListener) arg1).onCancel();
                    return;
                case 9:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** throwIfCanceled()V */
    public static void throwIfCanceled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.os.CancellationSignal) self).isCanceled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.core.os.OperationCanceledException.$allocate();
                    ((api.androidx.core.os.OperationCanceledException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }
}
