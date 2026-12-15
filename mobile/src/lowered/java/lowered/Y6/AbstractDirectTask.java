package lowered.Y6;

/** AbstractDirectTask.java (Y6.a) */
public final class AbstractDirectTask {
    /** Ljava/util/concurrent/FutureTask; */
    public static Object k;
    /** Ljava/util/concurrent/FutureTask; */
    public static Object l;
    /** Ljava/lang/Runnable; */
    public Object e;
    public boolean i;
    /** Ljava/lang/Thread; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.java.util.concurrent.FutureTask.$allocate();
        o1 = api.U6.Functions.b;
        i2 = 0;
        o2 = null;
        ((api.java.util.concurrent.FutureTask) o0).$init(o1, o2);
        api.Y6.AbstractDirectTask.k = o0;
        o0 = api.java.util.concurrent.FutureTask.$allocate();
        ((api.java.util.concurrent.FutureTask) o0).$init(o1, o2);
        api.Y6.AbstractDirectTask.l = o0;
        return;
    }

    /** <init>(Ljava/lang/Runnable;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.util.concurrent.atomic.AtomicReference) self).$init();
        ((api.Y6.AbstractDirectTask) self).e = arg1;
        ((api.Y6.AbstractDirectTask) self).i = arg2;
        return;
    }

    /** a(Ljava/util/concurrent/Future;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y6.AbstractDirectTask) self).j;
                    o1 = api.java.lang.Thread.currentThread();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.concurrent.Future) arg1).cancel(i0);
                    block = 3; continue;
                case 2:
                    i0 = ((api.Y6.AbstractDirectTask) self).i;
                    ((api.java.util.concurrent.Future) arg1).cancel(i0);
                case 3:
                    return;
            }
        }
    }

    /** b(Ljava/util/concurrent/Future;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) self).get();
                    o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.Future.class);
                    o1 = api.Y6.AbstractDirectTask.k;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    o1 = api.Y6.AbstractDirectTask.l;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    ((api.Y6.AbstractDirectTask) self).a(arg1);
                    block = 5; continue;
                case 4:
                    i0 = ((api.java.util.concurrent.atomic.AtomicReference) self).compareAndSet(o0, arg1);
                    if (i0 == 0) { block = 0; continue; }
                case 5:
                    return;
            }
        }
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) self).get();
                    o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.Future.class);
                    o1 = api.Y6.AbstractDirectTask.k;
                    if (o0 == o1) { block = 5; continue; }
                case 1:
                    o1 = api.Y6.AbstractDirectTask.l;
                    if (o0 == o1) { block = 5; continue; }
                case 2:
                    i1 = ((api.java.util.concurrent.atomic.AtomicReference) self).compareAndSet(o0, o1);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.Y6.AbstractDirectTask) self).a(o0);
                case 5:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) self).get();
                    o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.Future.class);
                    o1 = api.Y6.AbstractDirectTask.k;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = "Finished";
                    block = 7; continue;
                case 2:
                    o1 = api.Y6.AbstractDirectTask.l;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = "Disposed";
                    block = 7; continue;
                case 4:
                    o0 = ((api.Y6.AbstractDirectTask) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Running on ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.Y6.AbstractDirectTask) self).j;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 7; continue;
                case 6:
                    o0 = "Waiting";
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.java.lang.Object) self).$getClass();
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
