package lowered.T6;

/** DisposableHelper.java (T6.a) */
public final class DisposableHelper {
    /** [LT6/a; */
    public static Object[] $VALUES;
    /** LT6/a; */
    public static Object DISPOSED;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.T6.DisposableHelper.$allocate();
        o1 = "DISPOSED";
        i2 = 0;
        o2 = null;
        ((api.T6.DisposableHelper) o0).$init(o1, i2);
        api.T6.DisposableHelper.DISPOSED = o0;
        o0 = new api.T6.DisposableHelper[] {(api.T6.DisposableHelper) o0};
        api.T6.DisposableHelper.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** dispose(Ljava/util/concurrent/atomic/AtomicReference;)Z */
    public static int dispose(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                    o0 = bridge.Runtime.cast(o0, api.Q6.Disposable.class);
                    o1 = api.T6.DisposableHelper.DISPOSED;
                    if (o0 == o1) { block = 5; continue; }
                case 1:
                    arg1 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).getAndSet(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.Q6.Disposable.class);
                    if (arg1 == o1) { block = 5; continue; }
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.Q6.Disposable) arg1).dispose();
                case 4:
                    iA0 = 1;
                    return iA0;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** isDisposed(LQ6/b;)Z */
    public static int isDisposed(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T6.DisposableHelper.DISPOSED;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** replace(Ljava/util/concurrent/atomic/AtomicReference;LQ6/b;)Z */
    public static int replace(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                    o0 = bridge.Runtime.cast(o0, api.Q6.Disposable.class);
                    o1 = api.T6.DisposableHelper.DISPOSED;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    ((api.Q6.Disposable) arg2).dispose();
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 4:
                    i0 = api.androidx.lifecycle.e.a(arg1, o0, arg2);
                    if (i0 == 0) { block = 0; continue; }
                case 5:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** reportDisposableSet()V */
    public static void reportDisposableSet() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.R6.ProtocolViolationException.$allocate();
        o1 = "Disposable already set!";
        ((api.R6.ProtocolViolationException) o0).$init(o1);
        api.b7.RxJavaPlugins.k(o0);
        return;
    }

    /** set(Ljava/util/concurrent/atomic/AtomicReference;LQ6/b;)Z */
    public static int set(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                    o0 = bridge.Runtime.cast(o0, api.Q6.Disposable.class);
                    o1 = api.T6.DisposableHelper.DISPOSED;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    ((api.Q6.Disposable) arg2).dispose();
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 4:
                    i1 = api.androidx.lifecycle.e.a(arg1, o0, arg2);
                    if (i1 == 0) { block = 0; continue; }
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.Q6.Disposable) o0).dispose();
                case 7:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** setOnce(Ljava/util/concurrent/atomic/AtomicReference;LQ6/b;)Z */
    public static int setOnce(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "d is null";
                    api.java.util.Objects.requireNonNull(arg2, o0);
                    i0 = 0;
                    o0 = null;
                    i0 = api.androidx.lifecycle.e.a(arg1, o0, arg2);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    ((api.Q6.Disposable) arg2).dispose();
                    arg1 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                    arg2 = api.T6.DisposableHelper.DISPOSED;
                    if (arg1 == arg2) { block = 3; continue; }
                case 2:
                    api.T6.DisposableHelper.reportDisposableSet();
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 4:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** trySet(Ljava/util/concurrent/atomic/AtomicReference;LQ6/b;)Z */
    public static int trySet(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = api.androidx.lifecycle.e.a(arg1, o0, arg2);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                    o0 = api.T6.DisposableHelper.DISPOSED;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    ((api.Q6.Disposable) arg2).dispose();
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 4:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** validate(LQ6/b;LQ6/b;)Z */
    public static int validate(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    arg2 = "next is null";
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    api.b7.RxJavaPlugins.k(arg1);
                    return i0;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.Q6.Disposable) arg2).dispose();
                    api.T6.DisposableHelper.reportDisposableSet();
                    return i0;
                case 4:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)LT6/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T6.DisposableHelper.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.T6.DisposableHelper.class);
        return arg1;
    }

    /** values()[LT6/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.T6.DisposableHelper.$VALUES;
        o0 = ((api.arrays.api_T6_a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.T6.DisposableHelper[].class);
        return o0;
    }

    /** dispose()V */
    public static void dispose$2(Object self) throws Throwable {
        return;
    }

    /** isDisposed()Z */
    public static int isDisposed$2(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
