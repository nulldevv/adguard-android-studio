package lowered.Y6;

/** ScheduledRunnable.java (Y6.j) */
public final class ScheduledRunnable {
    /** Ljava/lang/Object; */
    public static Object i;
    /** Ljava/lang/Object; */
    public static Object j;
    /** Ljava/lang/Object; */
    public static Object k;
    /** Ljava/lang/Object; */
    public static Object l;
    /** Ljava/lang/Runnable; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.Y6.ScheduledRunnable.i = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.Y6.ScheduledRunnable.j = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.Y6.ScheduledRunnable.k = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.Y6.ScheduledRunnable.l = o0;
        return;
    }

    /** <init>(Ljava/lang/Runnable;LQ6/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 3;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).$init(i0);
        ((api.Y6.ScheduledRunnable) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).lazySet(iA1, arg2);
        return;
    }

    /** a(Ljava/util/concurrent/Future;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).get(i0);
                    o2 = api.Y6.ScheduledRunnable.l;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = api.Y6.ScheduledRunnable.j;
                    if (o1 != o2) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.concurrent.Future) arg1).cancel(i0);
                    return;
                case 4:
                    o2 = api.Y6.ScheduledRunnable.k;
                    if (o1 != o2) { block = 6; continue; }
                case 5:
                    ((api.java.util.concurrent.Future) arg1).cancel(i0);
                    return;
                case 6:
                    i0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).compareAndSet(i0, o1, arg1);
                    if (i0 == 0) { block = 0; continue; }
                case 7:
                    return;
            }
        }
    }

    /** call()Ljava/lang/Object; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.Y6.ScheduledRunnable) self).run();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).get(i0);
                    o2 = api.Y6.ScheduledRunnable.l;
                    i3 = 0;
                    o3 = null;
                    if (o1 == o2) { block = 12; continue; }
                case 1:
                    o2 = api.Y6.ScheduledRunnable.j;
                    if (o1 == o2) { block = 12; continue; }
                case 2:
                    o4 = api.Y6.ScheduledRunnable.k;
                    if (o1 != o4) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    i5 = 2;
                    o5 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).get(i5);
                    o6 = api.java.lang.Thread.currentThread();
                    if (o5 == o6) { block = 6; continue; }
                case 5:
                    i5 = i0;
                    block = 7; continue;
                case 6:
                    i5 = i3;
                case 7:
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    o2 = o4;
                case 9:
                    i0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).compareAndSet(i0, o1, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o1 = bridge.Runtime.cast(o1, api.java.util.concurrent.Future.class);
                    ((api.java.util.concurrent.Future) o1).cancel(i5);
                case 12:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).get(i3);
                    o1 = api.Y6.ScheduledRunnable.l;
                    if (o0 == o1) { block = 18; continue; }
                case 13:
                    o1 = api.Y6.ScheduledRunnable.i;
                    if (o0 == o1) { block = 18; continue; }
                case 14:
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    i1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).compareAndSet(i3, o0, o1);
                    if (i1 == 0) { block = 12; continue; }
                case 17:
                    o0 = bridge.Runtime.cast(o0, api.Q6.DisposableContainer.class);
                    ((api.Q6.DisposableContainer) o0).a(self);
                case 18:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    i1 = 2;
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).lazySet(i1, o0);
                    i0 = 0;
                    o0 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                case 1:
                    try {
                        o4 = ((api.Y6.ScheduledRunnable) self).e;
                        ((api.java.lang.Runnable) o4).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    o4 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).get(i3);
                    o5 = api.Y6.ScheduledRunnable.i;
                    if (o4 == o5) { block = 6; continue; }
                case 3:
                    o5 = api.Y6.ScheduledRunnable.l;
                    i3 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).compareAndSet(i3, o4, o5);
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    o4 = bridge.Runtime.cast(o4, api.Q6.DisposableContainer.class);
                    ((api.Q6.DisposableContainer) o4).a(self);
                case 6:
                    o3 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).get(i2);
                    o4 = api.Y6.ScheduledRunnable.j;
                    if (o3 == o4) { block = 9; continue; }
                case 7:
                    o4 = api.Y6.ScheduledRunnable.k;
                    if (o3 == o4) { block = 9; continue; }
                case 8:
                    o4 = api.Y6.ScheduledRunnable.l;
                    i3 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).compareAndSet(i2, o3, o4);
                    if (i3 == 0) { block = 6; continue; }
                case 9:
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).lazySet(i1, o0);
                    return;
                case 10:
                    o4 = caughtError;
                case 11:
                    try {
                        api.b7.RxJavaPlugins.k(o4);
                        throw (Throwable) o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o4 = caughtError;
                    o5 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).get(i3);
                    o6 = api.Y6.ScheduledRunnable.i;
                    if (o5 == o6) { block = 16; continue; }
                case 13:
                    o6 = api.Y6.ScheduledRunnable.l;
                    i3 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).compareAndSet(i3, o5, o6);
                    if (i3 == 0) { block = 16; continue; }
                case 14:
                    if (o5 == null) { block = 16; continue; }
                case 15:
                    o5 = bridge.Runtime.cast(o5, api.Q6.DisposableContainer.class);
                    ((api.Q6.DisposableContainer) o5).a(self);
                case 16:
                    o3 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).get(i2);
                    o5 = api.Y6.ScheduledRunnable.j;
                    if (o3 == o5) { block = 20; continue; }
                case 17:
                    o5 = api.Y6.ScheduledRunnable.k;
                    if (o3 == o5) { block = 20; continue; }
                case 18:
                    o5 = api.Y6.ScheduledRunnable.l;
                    i3 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).compareAndSet(i2, o3, o5);
                    if (i3 != 0) { block = 20; continue; }
                case 19:
                    block = 16; continue;
                case 20:
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).lazySet(i1, o0);
                    throw (Throwable) o4;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).get(i0);
                    o1 = api.Y6.ScheduledRunnable.l;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = "Finished";
                    block = 9; continue;
                case 2:
                    o1 = api.Y6.ScheduledRunnable.j;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = "Disposed(Sync)";
                    block = 9; continue;
                case 4:
                    o1 = api.Y6.ScheduledRunnable.k;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    o0 = "Disposed(Async)";
                    block = 9; continue;
                case 6:
                    i0 = 2;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) self).get(i0);
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = "Waiting";
                    block = 9; continue;
                case 8:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Running on ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 9:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = api.Y6.ScheduledRunnable.class;
                    o2 = ((api.java.lang.Class) o2).getSimpleName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "[";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }
}
