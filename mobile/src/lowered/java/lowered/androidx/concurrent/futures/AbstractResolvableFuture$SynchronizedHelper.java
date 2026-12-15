package lowered.androidx.concurrent.futures;

/** AbstractResolvableFuture.java (androidx.concurrent.futures.AbstractResolvableFuture$SynchronizedHelper) */
public final class AbstractResolvableFuture$SynchronizedHelper {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) self).$init(o0);
        return;
    }

    /** casListeners(Landroidx/concurrent/futures/AbstractResolvableFuture;Landroidx/concurrent/futures/AbstractResolvableFuture$Listener;Landroidx/concurrent/futures/AbstractResolvableFuture$Listener;)Z */
    public static int casListeners(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(arg1);
                case 1:
                    try {
                        o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) arg1).listeners;
                        if (o0 != arg2) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.concurrent.futures.AbstractResolvableFuture) arg1).listeners = arg3;
                        bridge.Runtime.unlock(arg1);
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(arg1);
                        iA1 = 0;
                        arg1 = null;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg2;
            }
        }
    }

    /** casValue(Landroidx/concurrent/futures/AbstractResolvableFuture;Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int casValue(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(arg1);
                case 1:
                    try {
                        o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) arg1).value;
                        if (o0 != arg2) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.concurrent.futures.AbstractResolvableFuture) arg1).value = arg3;
                        bridge.Runtime.unlock(arg1);
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(arg1);
                        iA1 = 0;
                        arg1 = null;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg2;
            }
        }
    }

    /** casWaiters(Landroidx/concurrent/futures/AbstractResolvableFuture;Landroidx/concurrent/futures/AbstractResolvableFuture$Waiter;Landroidx/concurrent/futures/AbstractResolvableFuture$Waiter;)Z */
    public static int casWaiters(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(arg1);
                case 1:
                    try {
                        o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) arg1).waiters;
                        if (o0 != arg2) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.concurrent.futures.AbstractResolvableFuture) arg1).waiters = arg3;
                        bridge.Runtime.unlock(arg1);
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(arg1);
                        iA1 = 0;
                        arg1 = null;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg2;
            }
        }
    }

    /** putNext(Landroidx/concurrent/futures/AbstractResolvableFuture$Waiter;Landroidx/concurrent/futures/AbstractResolvableFuture$Waiter;)V */
    public static void putNext(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) arg1).next = arg2;
        return;
    }

    /** putThread(Landroidx/concurrent/futures/AbstractResolvableFuture$Waiter;Ljava/lang/Thread;)V */
    public static void putThread(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) arg1).thread = arg2;
        return;
    }
}
