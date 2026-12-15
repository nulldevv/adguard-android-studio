package lowered.androidx.concurrent.futures;

/** AbstractResolvableFuture.java (androidx.concurrent.futures.AbstractResolvableFuture) */
public final class AbstractResolvableFuture {
    /** Landroidx/concurrent/futures/AbstractResolvableFuture$AtomicHelper; */
    public static Object ATOMIC_HELPER;
    public static final boolean GENERATE_CANCELLATION_CAUSES = false;
    /** Ljava/lang/Object; */
    public static Object NULL;
    public static final long SPIN_THRESHOLD_NANOS = 1000L;
    /** Ljava/util/logging/Logger; */
    public static Object log;
    /** Landroidx/concurrent/futures/AbstractResolvableFuture$Listener; */
    public volatile Object listeners;
    /** Ljava/lang/Object; */
    public volatile Object value;
    /** Landroidx/concurrent/futures/AbstractResolvableFuture$Waiter; */
    public volatile Object waiters;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter.class;
                    o1 = "guava.concurrent.generate_cancellation_cause";
                    o2 = "false";
                    o1 = api.java.lang.System.getProperty(o1, o2);
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    api.androidx.concurrent.futures.AbstractResolvableFuture.GENERATE_CANCELLATION_CAUSES = i1;
                    o1 = api.androidx.concurrent.futures.AbstractResolvableFuture.class;
                    o2 = ((api.java.lang.Class) o1).getName();
                    o2 = api.java.util.logging.Logger.getLogger(o2);
                    api.androidx.concurrent.futures.AbstractResolvableFuture.log = o2;
                case 1:
                    try {
                        o2 = api.androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper.$allocate();
                        o3 = api.java.lang.Thread.class;
                        o4 = "thread";
                        o4 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o0, o3, o4);
                        o3 = "next";
                        o5 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o0, o0, o3);
                        o3 = "waiters";
                        o6 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o0, o3);
                        o0 = api.androidx.concurrent.futures.AbstractResolvableFuture$Listener.class;
                        o3 = "listeners";
                        o7 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o0, o3);
                        o0 = api.java.lang.Object.class;
                        o3 = "value";
                        o8 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o0, o3);
                        o3 = o2;
                        ((api.androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper) o3).$init(o4, o5, o6, o7, o8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    i0 = 0;
                    o0 = null;
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o2 = api.androidx.concurrent.futures.AbstractResolvableFuture$SynchronizedHelper.$allocate();
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$SynchronizedHelper) o2).$init();
                case 4:
                    api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER = o2;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.androidx.concurrent.futures.AbstractResolvableFuture.log;
                    o2 = api.java.util.logging.Level.SEVERE;
                    o3 = "SafeAtomicHelper is broken!";
                    ((api.java.util.logging.Logger) o1).log(o2, o3, o0);
                case 6:
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    api.androidx.concurrent.futures.AbstractResolvableFuture.NULL = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addDoneString(Ljava/lang/StringBuilder;)V */
    public static void addDoneString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "]";
                case 1:
                    try {
                        o1 = api.androidx.concurrent.futures.AbstractResolvableFuture.getUninterruptibly(self);
                        o2 = "SUCCESS, result=[";
                        ((api.java.lang.StringBuilder) arg1).append(o2);
                        o1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).userObjectToString(o1);
                        ((api.java.lang.StringBuilder) arg1).append(o1);
                        ((api.java.lang.StringBuilder) arg1).append(o0);
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    block = 7; continue;
                case 5:
                    o1 = "UNKNOWN, cause=[";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    o0 = " thrown from get()]";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 8; continue;
                case 6:
                    o0 = "CANCELLED";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 8; continue;
                case 7:
                    o2 = "FAILURE, cause=[";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    o1 = ((api.java.lang.Throwable) o1).getCause();
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 8:
                    return;
            }
        }
    }

    /** cancellationExceptionWithCause(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException; */
    public static Object cancellationExceptionWithCause(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.concurrent.CancellationException.$allocate();
        ((api.java.util.concurrent.CancellationException) o0).$init(arg1);
        ((api.java.lang.Throwable) o0).initCause(arg2);
        return o0;
    }

    /** checkNotNull(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object checkNotNull(Object arg1) throws Throwable {
        ((api.java.lang.Object) arg1).$getClass();
        return arg1;
    }

    /** clearListeners(Landroidx/concurrent/futures/AbstractResolvableFuture$Listener;)Landroidx/concurrent/futures/AbstractResolvableFuture$Listener; */
    public static Object clearListeners(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).listeners;
                    o1 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    o2 = api.androidx.concurrent.futures.AbstractResolvableFuture$Listener.TOMBSTONE;
                    i1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) o1).casListeners(self, o0, o2);
                    if (i1 == 0) { block = 0; continue; }
                case 1:
                    o3 = o0;
                    o0 = arg1;
                    arg1 = o3;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Listener) arg1).next;
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Listener) arg1).next = o0;
                    o0 = arg1;
                    arg1 = o1;
                    block = 2; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** complete(Landroidx/concurrent/futures/AbstractResolvableFuture;)V */
    public static void complete(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture) arg1).releaseWaiters();
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture) arg1).afterDone();
                    arg1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) arg1).clearListeners(o0);
                case 2:
                    if (arg1 == null) { block = 9; continue; }
                case 3:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Listener) arg1).next;
                    o1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Listener) arg1).task;
                    i2 = (o1 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture.class);
                    arg1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture) o1).owner;
                    o2 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) arg1).value;
                    if (o2 != o1) { block = 8; continue; }
                case 5:
                    o2 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture) o1).future;
                    o2 = api.androidx.concurrent.futures.AbstractResolvableFuture.getFutureValue(o2);
                    o3 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    i1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) o3).casValue(arg1, o1, o2);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    arg1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Listener) arg1).executor;
                    api.androidx.concurrent.futures.AbstractResolvableFuture.executeListener(o1, arg1);
                case 8:
                    arg1 = o0;
                    block = 2; continue;
                case 9:
                    return;
            }
        }
    }

    /** executeListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V */
    public static void executeListener(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.java.util.concurrent.Executor) arg2).execute(arg1);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.androidx.concurrent.futures.AbstractResolvableFuture.log;
                    o2 = api.java.util.logging.Level.SEVERE;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "RuntimeException while executing runnable ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    arg1 = " with executor ";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    ((api.java.lang.StringBuilder) o3).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.util.logging.Logger) o1).log(o2, arg1, o0);
                case 3:
                    return;
            }
        }
    }

    /** getDoneValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getDoneValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation ? 1 : 0);
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = (arg1 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$Failure ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = api.androidx.concurrent.futures.AbstractResolvableFuture.NULL;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
                case 5:
                    o0 = api.java.util.concurrent.ExecutionException.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.concurrent.futures.AbstractResolvableFuture$Failure.class);
                    arg1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Failure) arg1).exception;
                    ((api.java.util.concurrent.ExecutionException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation.class);
                    arg1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation) arg1).cause;
                    o0 = "Task was cancelled.";
                    arg1 = api.androidx.concurrent.futures.AbstractResolvableFuture.cancellationExceptionWithCause(o0, arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getFutureValue(La6/a;)Ljava/lang/Object; */
    public static Object getFutureValue(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.concurrent.futures.AbstractResolvableFuture.class);
                    arg1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) arg1).value;
                    i0 = (arg1 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation.class);
                    i2 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation) o0).wasInterrupted;
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation) o0).cause;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation.$allocate();
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation) o0).cause;
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation) arg1).$init(i1, o0);
                    block = 6; continue;
                case 5:
                    arg1 = api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation.CAUSELESS_CANCELLED;
                case 6:
                    return arg1;
                case 7:
                    i0 = ((api.java.util.concurrent.Future) arg1).isCancelled();
                    i2 = api.androidx.concurrent.futures.AbstractResolvableFuture.GENERATE_CANCELLATION_CAUSES;
                    i2 = i2 ^ 1;
                    i2 = i2 & i0;
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation.CAUSELESS_CANCELLED;
                    return arg1;
                case 9:
                    try {
                        o2 = api.androidx.concurrent.futures.AbstractResolvableFuture.getUninterruptibly(arg1);
                        if (o2 != null) { block = 15; continue; }
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        o2 = api.androidx.concurrent.futures.AbstractResolvableFuture.NULL;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 15; continue;
                case 12:
                    arg1 = caughtError;
                    block = 16; continue;
                case 13:
                    o2 = caughtError;
                    block = 17; continue;
                case 14:
                    arg1 = caughtError;
                    block = 20; continue;
                case 15:
                    return o2;
                case 16:
                    o0 = api.androidx.concurrent.futures.AbstractResolvableFuture$Failure.$allocate();
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Failure) o0).$init(arg1);
                    return o0;
                case 17:
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    o0 = api.androidx.concurrent.futures.AbstractResolvableFuture$Failure.$allocate();
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "get() threw CancellationException, despite reporting isCancelled() == false: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(arg1, o2);
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Failure) o0).$init(o1);
                    return o0;
                case 19:
                    arg1 = api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation.$allocate();
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation) arg1).$init(i1, o2);
                    return arg1;
                case 20:
                    o0 = api.androidx.concurrent.futures.AbstractResolvableFuture$Failure.$allocate();
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Failure) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** getUninterruptibly(Ljava/util/concurrent/Future;)Ljava/lang/Object; */
    public static Object getUninterruptibly(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = ((api.java.util.concurrent.Future) arg1).get();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o0).interrupt();
                case 4:
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o0).interrupt();
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    i0 = 1;
                    block = 1; continue;
            }
        }
    }

    /** releaseWaiters()V */
    public static void releaseWaiters(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).waiters;
                    o1 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    o2 = api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter.TOMBSTONE;
                    i1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) o1).casWaiters(self, o0, o2);
                    if (i1 == 0) { block = 0; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) o0).unpark();
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) o0).next;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** removeWaiter(Landroidx/concurrent/futures/AbstractResolvableFuture$Waiter;)V */
    public static void removeWaiter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) arg1).thread = o0;
                case 1:
                    arg1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).waiters;
                    o1 = api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter.TOMBSTONE;
                    if (arg1 != o1) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = o0;
                case 4:
                    if (arg1 == null) { block = 13; continue; }
                case 5:
                    o2 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) arg1).next;
                    o3 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) arg1).thread;
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o1 = arg1;
                    block = 12; continue;
                case 7:
                    if (o1 == null) { block = 10; continue; }
                case 8:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) o1).next = o2;
                    arg1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) o1).thread;
                    if (arg1 != null) { block = 12; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    o3 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    iA1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) o3).casWaiters(self, arg1, o2);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    block = 1; continue;
                case 12:
                    arg1 = o2;
                    block = 4; continue;
                case 13:
                    return;
            }
        }
    }

    /** userObjectToString(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object userObjectToString(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    arg1 = "this future";
                    return arg1;
                case 2:
                    arg1 = api.java.lang.String.valueOf(arg1);
                    return arg1;
            }
        }
    }

    /** addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V */
    public static void addListener(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.concurrent.futures.AbstractResolvableFuture.checkNotNull(arg1);
                    api.androidx.concurrent.futures.AbstractResolvableFuture.checkNotNull(arg2);
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).listeners;
                    o1 = api.androidx.concurrent.futures.AbstractResolvableFuture$Listener.TOMBSTONE;
                    if (o0 == o1) { block = 5; continue; }
                case 1:
                    o1 = api.androidx.concurrent.futures.AbstractResolvableFuture$Listener.$allocate();
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Listener) o1).$init(arg1, arg2);
                case 2:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Listener) o1).next = o0;
                    o2 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    i0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) o2).casListeners(self, o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).listeners;
                    o2 = api.androidx.concurrent.futures.AbstractResolvableFuture$Listener.TOMBSTONE;
                    if (o0 != o2) { block = 2; continue; }
                case 5:
                    api.androidx.concurrent.futures.AbstractResolvableFuture.executeListener(arg1, arg2);
                    return;
            }
        }
    }

    /** afterDone()V */
    public static void afterDone(Object self) throws Throwable {
        return;
    }

    /** cancel(Z)Z */
    public static int cancel(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).value;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i3 = i1;
                    block = 3; continue;
                case 2:
                    i3 = i2;
                case 3:
                    i4 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    i3 = i3 | i4;
                    if (i3 == 0) { block = 23; continue; }
                case 4:
                    i3 = api.androidx.concurrent.futures.AbstractResolvableFuture.GENERATE_CANCELLATION_CAUSES;
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation.$allocate();
                    o4 = api.java.util.concurrent.CancellationException.$allocate();
                    o5 = "Future.cancel() was called.";
                    ((api.java.util.concurrent.CancellationException) o4).$init(o5);
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation) o3).$init(arg1, o4);
                    block = 9; continue;
                case 6:
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    o3 = api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation.CAUSELESS_INTERRUPTED;
                    block = 9; continue;
                case 8:
                    o3 = api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation.CAUSELESS_CANCELLED;
                case 9:
                    o4 = self;
                    i5 = i2;
                case 10:
                    o6 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    i6 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) o6).casValue(o4, o0, o3);
                    if (i6 == 0) { block = 21; continue; }
                case 11:
                    if (arg1 == 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture) o4).interruptTask();
                case 13:
                    api.androidx.concurrent.futures.AbstractResolvableFuture.complete(o4);
                    i4 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    if (i4 == 0) { block = 24; continue; }
                case 14:
                    o0 = bridge.Runtime.cast(o0, api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture.class);
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture) o0).future;
                    i4 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture ? 1 : 0);
                    if (i4 == 0) { block = 20; continue; }
                case 15:
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.androidx.concurrent.futures.AbstractResolvableFuture.class);
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o4).value;
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    i5 = i1;
                    block = 18; continue;
                case 17:
                    i5 = i2;
                case 18:
                    i6 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    i5 = i5 | i6;
                    if (i5 == 0) { block = 24; continue; }
                case 19:
                    i5 = i1;
                    block = 10; continue;
                case 20:
                    ((api.java.util.concurrent.Future) o0).cancel(arg1);
                    block = 24; continue;
                case 21:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o4).value;
                    i6 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    if (i6 != 0) { block = 10; continue; }
                case 22:
                    i1 = i5;
                    block = 24; continue;
                case 23:
                    i1 = i2;
                case 24:
                    return i1;
            }
        }
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Thread.interrupted();
                    if (i0 != 0) { block = 18; continue; }
                case 1:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).value;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i3 = i2;
                    block = 4; continue;
                case 3:
                    i3 = i1;
                case 4:
                    i4 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    i4 = i4 ^ i2;
                    i3 = i3 & i4;
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).getDoneValue(o0);
                    return o0;
                case 6:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).waiters;
                    o3 = api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter.TOMBSTONE;
                    if (o0 == o3) { block = 17; continue; }
                case 7:
                    o3 = api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter.$allocate();
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) o3).$init();
                case 8:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) o3).setNext(o0);
                    o4 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    i0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) o4).casWaiters(self, o0, o3);
                    if (i0 == 0) { block = 16; continue; }
                case 9:
                    api.java.util.concurrent.locks.LockSupport.park(self);
                    i0 = api.java.lang.Thread.interrupted();
                    if (i0 != 0) { block = 15; continue; }
                case 10:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).value;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    i4 = i2;
                    block = 13; continue;
                case 12:
                    i4 = i1;
                case 13:
                    i5 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    i5 = i5 ^ i2;
                    i4 = i4 & i5;
                    if (i4 == 0) { block = 9; continue; }
                case 14:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).getDoneValue(o0);
                    return o0;
                case 15:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).removeWaiter(o3);
                    o0 = api.java.lang.InterruptedException.$allocate();
                    ((api.java.lang.InterruptedException) o0).$init();
                    throw (Throwable) o0;
                case 16:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).waiters;
                    o4 = api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter.TOMBSTONE;
                    if (o0 != o4) { block = 8; continue; }
                case 17:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).value;
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).getDoneValue(o0);
                    return o0;
                case 18:
                    o0 = api.java.lang.InterruptedException.$allocate();
                    ((api.java.lang.InterruptedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object; */
    public static Object get$2(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o11 = null, o12 = null, o15 = null, o16 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i16 = 0;
        long l1 = 0L, l4 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = arg1;
                    o3 = arg2;
                    l4 = ((api.java.util.concurrent.TimeUnit) o3).toNanos(l1);
                    i6 = api.java.lang.Thread.interrupted();
                    if (i6 != 0) { block = 49; continue; }
                case 1:
                    o6 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).value;
                    i8 = 1;
                    if (o6 == null) { block = 3; continue; }
                case 2:
                    i9 = i8;
                    block = 4; continue;
                case 3:
                    i9 = 0;
                    o9 = null;
                case 4:
                    i10 = (o6 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    i10 = i10 ^ i8;
                    i9 = i9 & i10;
                    if (i9 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).getDoneValue(o6);
                    return o1;
                case 6:
                    l9 = 0L;
                    i6 = Long.compare(l4, l9);
                    if (i6 <= 0) { block = 8; continue; }
                case 7:
                    l11 = api.java.lang.System.nanoTime();
                    l11 = l11 + l4;
                    block = 9; continue;
                case 8:
                    l11 = l9;
                case 9:
                    l13 = 1000L;
                    i6 = Long.compare(l4, l13);
                    if (i6 < 0) { block = 24; continue; }
                case 10:
                    o6 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).waiters;
                    o15 = api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter.TOMBSTONE;
                    if (o6 == o15) { block = 23; continue; }
                case 11:
                    o15 = api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter.$allocate();
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) o15).$init();
                case 12:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter) o15).setNext(o6);
                    o7 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    i6 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) o7).casWaiters(o0, o6, o15);
                    if (i6 == 0) { block = 22; continue; }
                case 13:
                    api.java.util.concurrent.locks.LockSupport.parkNanos(o0, l4);
                    i4 = api.java.lang.Thread.interrupted();
                    if (i4 != 0) { block = 21; continue; }
                case 14:
                    o4 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).value;
                    if (o4 == null) { block = 16; continue; }
                case 15:
                    i5 = i8;
                    block = 17; continue;
                case 16:
                    i5 = 0;
                    o5 = null;
                case 17:
                    i6 = (o4 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    i6 = i6 ^ i8;
                    i5 = i5 & i6;
                    if (i5 == 0) { block = 19; continue; }
                case 18:
                    o1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).getDoneValue(o4);
                    return o1;
                case 19:
                    l4 = api.java.lang.System.nanoTime();
                    l4 = l11 - l4;
                    i6 = Long.compare(l4, l13);
                    if (i6 >= 0) { block = 13; continue; }
                case 20:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).removeWaiter(o15);
                    block = 24; continue;
                case 21:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).removeWaiter(o15);
                    o1 = api.java.lang.InterruptedException.$allocate();
                    ((api.java.lang.InterruptedException) o1).$init();
                    throw (Throwable) o1;
                case 22:
                    o6 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).waiters;
                    o7 = api.androidx.concurrent.futures.AbstractResolvableFuture$Waiter.TOMBSTONE;
                    if (o6 != o7) { block = 12; continue; }
                case 23:
                    o1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).value;
                    o1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).getDoneValue(o1);
                    return o1;
                case 24:
                    i6 = Long.compare(l4, l9);
                    if (i6 <= 0) { block = 33; continue; }
                case 25:
                    o4 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).value;
                    if (o4 == null) { block = 27; continue; }
                case 26:
                    i5 = i8;
                    block = 28; continue;
                case 27:
                    i5 = 0;
                    o5 = null;
                case 28:
                    i6 = (o4 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    i6 = i6 ^ i8;
                    i5 = i5 & i6;
                    if (i5 == 0) { block = 30; continue; }
                case 29:
                    o1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).getDoneValue(o4);
                    return o1;
                case 30:
                    i4 = api.java.lang.Thread.interrupted();
                    if (i4 != 0) { block = 32; continue; }
                case 31:
                    l4 = api.java.lang.System.nanoTime();
                    l4 = l11 - l4;
                    block = 24; continue;
                case 32:
                    o1 = api.java.lang.InterruptedException.$allocate();
                    ((api.java.lang.InterruptedException) o1).$init();
                    throw (Throwable) o1;
                case 33:
                    o6 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).$toString();
                    o7 = ((api.java.lang.Object) arg2).$toString();
                    o11 = api.java.util.Locale.ROOT;
                    o7 = ((api.java.lang.String) o7).toLowerCase(o11);
                    o12 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o12).$init();
                    o15 = "Waited ";
                    ((api.java.lang.StringBuilder) o12).append(o15);
                    ((api.java.lang.StringBuilder) o12).append(l1);
                    o1 = " ";
                    ((api.java.lang.StringBuilder) o12).append(o1);
                    o2 = ((api.java.lang.Object) arg2).$toString();
                    o2 = ((api.java.lang.String) o2).toLowerCase(o11);
                    ((api.java.lang.StringBuilder) o12).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o12).$toString();
                    l11 = l4 + l13;
                    i11 = Long.compare(l11, l9);
                    if (i11 >= 0) { block = 46; continue; }
                case 34:
                    o11 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o11).$init();
                    ((api.java.lang.StringBuilder) o11).append(o2);
                    o2 = " (plus ";
                    ((api.java.lang.StringBuilder) o11).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o11).$toString();
                    l4 = -l4;
                    o11 = api.java.util.concurrent.TimeUnit.NANOSECONDS;
                    l11 = ((api.java.util.concurrent.TimeUnit) o3).convert(l4, o11);
                    l17 = ((api.java.util.concurrent.TimeUnit) o3).toNanos(l11);
                    l4 = l4 - l17;
                    i3 = Long.compare(l11, l9);
                    if (i3 == 0) { block = 38; continue; }
                case 35:
                    i9 = Long.compare(l4, l13);
                    if (i9 <= 0) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    i16 = 0;
                    o16 = null;
                    block = 39; continue;
                case 38:
                    i16 = i8;
                case 39:
                    if (i3 <= 0) { block = 43; continue; }
                case 40:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(l11);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(o7);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    if (i16 == 0) { block = 42; continue; }
                case 41:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ",";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                case 42:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                case 43:
                    if (i16 == 0) { block = 45; continue; }
                case 44:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(l4);
                    o2 = " nanoseconds ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o1).$toString();
                case 45:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "delay)";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o1).$toString();
                case 46:
                    i1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).isDone();
                    if (i1 == 0) { block = 48; continue; }
                case 47:
                    o1 = api.java.util.concurrent.TimeoutException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = " but future completed as timeout expired";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.util.concurrent.TimeoutException) o1).$init(o2);
                    throw (Throwable) o1;
                case 48:
                    o1 = api.java.util.concurrent.TimeoutException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = " for ";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.util.concurrent.TimeoutException) o1).$init(o2);
                    throw (Throwable) o1;
                case 49:
                    o1 = api.java.lang.InterruptedException.$allocate();
                    ((api.java.lang.InterruptedException) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** interruptTask()V */
    public static void interruptTask(Object self) throws Throwable {
        return;
    }

    /** isCancelled()Z */
    public static int isCancelled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).value;
        i0 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation ? 1 : 0);
        return i0;
    }

    /** isDone()Z */
    public static int isDone(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).value;
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    i0 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    i0 = i0 ^ i1;
                    i0 = i0 & i2;
                    return i0;
            }
        }
    }

    /** maybePropagateCancellationTo(Ljava/util/concurrent/Future;)V */
    public static void maybePropagateCancellationTo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).isCancelled();
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).wasInterrupted();
                    ((api.java.util.concurrent.Future) arg1).cancel(i0);
                case 5:
                    return;
            }
        }
    }

    /** pendingToString()Ljava/lang/String; */
    public static Object pendingToString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).value;
                    i1 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "setFuture=[";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture.class);
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture) o0).future;
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).userObjectToString(o0);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 2:
                    i0 = (self instanceof api.java.util.concurrent.ScheduledFuture ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "remaining delay=[";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = self;
                    o1 = bridge.Runtime.cast(o1, api.java.util.concurrent.ScheduledFuture.class);
                    o2 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    l1 = ((api.java.util.concurrent.Delayed) o1).getDelay(o2);
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o1 = " ms]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** set(Ljava/lang/Object;)Z */
    public static int set(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.concurrent.futures.AbstractResolvableFuture.NULL;
                case 2:
                    o0 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    i1 = 0;
                    o1 = null;
                    iA1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) o0).casValue(self, o1, arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    api.androidx.concurrent.futures.AbstractResolvableFuture.complete(self);
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setException(Ljava/lang/Throwable;)Z */
    public static int setException(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.concurrent.futures.AbstractResolvableFuture$Failure.$allocate();
                    arg1 = api.androidx.concurrent.futures.AbstractResolvableFuture.checkNotNull(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Throwable.class);
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$Failure) o0).$init(arg1);
                    arg1 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    i1 = 0;
                    o1 = null;
                    iA1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) arg1).casValue(self, o1, o0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    api.androidx.concurrent.futures.AbstractResolvableFuture.complete(self);
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setFuture(La6/a;)Z */
    public static int setFuture(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.concurrent.futures.AbstractResolvableFuture.checkNotNull(arg1);
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).value;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 15; continue; }
                case 1:
                    i0 = ((api.java.util.concurrent.Future) arg1).isDone();
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    arg1 = api.androidx.concurrent.futures.AbstractResolvableFuture.getFutureValue(arg1);
                    o0 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    iA1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) o0).casValue(self, o3, arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    api.androidx.concurrent.futures.AbstractResolvableFuture.complete(self);
                    return i2;
                case 4:
                    return i1;
                case 5:
                    o0 = api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture.$allocate();
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$SetFuture) o0).$init(self, arg1);
                    o4 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    i3 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) o4).casValue(self, o3, o0);
                    if (i3 == 0) { block = 14; continue; }
                case 6:
                    try {
                        o1 = api.androidx.concurrent.futures.DirectExecutor.INSTANCE;
                        ((api.a6.ListenableFuture) arg1).addListener(o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 13; continue;
                case 8:
                    arg1 = caughtError;
                case 9:
                    try {
                        o1 = api.androidx.concurrent.futures.AbstractResolvableFuture$Failure.$allocate();
                        ((api.androidx.concurrent.futures.AbstractResolvableFuture$Failure) o1).$init(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = api.androidx.concurrent.futures.AbstractResolvableFuture$Failure.FALLBACK_INSTANCE;
                case 12:
                    arg1 = api.androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper) arg1).casValue(self, o0, o1);
                case 13:
                    return i2;
                case 14:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).value;
                case 15:
                    i2 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation ? 1 : 0);
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    o0 = bridge.Runtime.cast(o0, api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation.class);
                    i0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation) o0).wasInterrupted;
                    ((api.java.util.concurrent.Future) arg1).cancel(i0);
                case 17:
                    return i1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.java.lang.Object) self).$parent$$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "[status=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).isCancelled();
                    o2 = "]";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = "CANCELLED";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 13; continue;
                case 2:
                    i1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).isDone();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).addDoneString(o0);
                    block = 13; continue;
                case 4:
                    try {
                        o1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).pendingToString();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = caughtError;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Exception thrown from implementation: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                case 7:
                    if (o1 == null) { block = 10; continue; }
                case 8:
                    i3 = ((api.java.lang.String) o1).isEmpty();
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    o3 = "PENDING, info=[";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 13; continue;
                case 10:
                    i1 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).isDone();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).addDoneString(o0);
                    block = 13; continue;
                case 12:
                    o1 = "PENDING";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 13:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** wasInterrupted()Z */
    public static int wasInterrupted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).value;
                    i1 = (o0 instanceof api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation.class);
                    i0 = ((api.androidx.concurrent.futures.AbstractResolvableFuture$Cancellation) o0).wasInterrupted;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }
}
