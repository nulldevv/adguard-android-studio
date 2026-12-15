package lowered.androidx.lifecycle;

/** ComputableLiveData.kt (androidx.lifecycle.ComputableLiveData) */
public abstract class ComputableLiveData {
    /** Landroidx/lifecycle/LiveData; */
    public Object _liveData;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object computing;
    /** Ljava/util/concurrent/Executor; */
    public Object executor;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object invalid;
    /** Ljava/lang/Runnable; */
    public Object invalidationRunnable;
    /** Landroidx/lifecycle/LiveData; */
    public Object liveData;
    /** Ljava/lang/Runnable; */
    public Object refreshRunnable;

    /** compute()Ljava/lang/Object; */
    public abstract Object compute();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.androidx.lifecycle.ComputableLiveData) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(Ljava/util/concurrent/Executor;)V */
    public static void initialize$2(Object self, Object executor) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.g(executor, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.lifecycle.ComputableLiveData) self).executor = executor;
        executor = api.androidx.lifecycle.ComputableLiveData$_liveData$1.$allocate();
        ((api.androidx.lifecycle.ComputableLiveData$_liveData$1) executor).$init(self);
        ((api.androidx.lifecycle.ComputableLiveData) self)._liveData = executor;
        ((api.androidx.lifecycle.ComputableLiveData) self).liveData = executor;
        executor = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        i0 = 1;
        ((api.java.util.concurrent.atomic.AtomicBoolean) executor).$init(i0);
        ((api.androidx.lifecycle.ComputableLiveData) self).invalid = executor;
        executor = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        i0 = 0;
        o0 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) executor).$init(i0);
        ((api.androidx.lifecycle.ComputableLiveData) self).computing = executor;
        executor = api.androidx.lifecycle.a.$allocate();
        ((api.androidx.lifecycle.a) executor).$init(self);
        ((api.androidx.lifecycle.ComputableLiveData) self).refreshRunnable = executor;
        executor = api.androidx.lifecycle.b.$allocate();
        ((api.androidx.lifecycle.b) executor).$init(self);
        ((api.androidx.lifecycle.ComputableLiveData) self).invalidationRunnable = executor;
        return;
    }

    /** <init>(Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.arch.core.executor.ArchTaskExecutor.getIOThreadExecutor();
                    oA2 = "getIOThreadExecutor()";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA2);
                case 2:
                    ((api.androidx.lifecycle.ComputableLiveData) self).$init(arg1);
                    return;
            }
        }
    }

    /** a(Landroidx/lifecycle/ComputableLiveData;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.lifecycle.ComputableLiveData.refreshRunnable$lambda$0(arg1);
        return;
    }

    /** b(Landroidx/lifecycle/ComputableLiveData;)V */
    public static void b(Object arg1) throws Throwable {
        api.androidx.lifecycle.ComputableLiveData.invalidationRunnable$lambda$1(arg1);
        return;
    }

    /** getInvalidationRunnable$lifecycle_livedata_release$annotations()V */
    public static void getInvalidationRunnable$lifecycle_livedata_release$annotations() throws Throwable {
        return;
    }

    /** getRefreshRunnable$lifecycle_livedata_release$annotations()V */
    public static void getRefreshRunnable$lifecycle_livedata_release$annotations() throws Throwable {
        return;
    }

    /** invalidationRunnable$lambda$1(Landroidx/lifecycle/ComputableLiveData;)V */
    public static void invalidationRunnable$lambda$1(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.androidx.lifecycle.ComputableLiveData) arg1).getLiveData();
                    i0 = ((api.androidx.lifecycle.LiveData) o0).hasActiveObservers();
                    o1 = ((api.androidx.lifecycle.ComputableLiveData) arg1).invalid;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i1 = ((api.java.util.concurrent.atomic.AtomicBoolean) o1).compareAndSet(i2, i3);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.ComputableLiveData) arg1).executor;
                    arg1 = ((api.androidx.lifecycle.ComputableLiveData) arg1).refreshRunnable;
                    ((api.java.util.concurrent.Executor) o0).execute(arg1);
                case 3:
                    return;
            }
        }
    }

    /** refreshRunnable$lambda$0(Landroidx/lifecycle/ComputableLiveData;)V */
    public static void refreshRunnable$lambda$0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    o0 = ((api.androidx.lifecycle.ComputableLiveData) arg1).computing;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i1, i2);
                    if (i0 == 0) { block = 12; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    i3 = i1;
                case 3:
                    try {
                        o4 = ((api.androidx.lifecycle.ComputableLiveData) arg1).invalid;
                        i4 = ((api.java.util.concurrent.atomic.AtomicBoolean) o4).compareAndSet(i2, i1);
                        if (i4 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.androidx.lifecycle.ComputableLiveData) arg1).compute();
                        i3 = i2;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o2 = ((api.androidx.lifecycle.ComputableLiveData) arg1).getLiveData();
                        ((api.androidx.lifecycle.LiveData) o2).postValue(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    o0 = ((api.androidx.lifecycle.ComputableLiveData) arg1).computing;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    if (i3 == 0) { block = 12; continue; }
                case 9:
                    o0 = ((api.androidx.lifecycle.ComputableLiveData) arg1).invalid;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 1; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = ((api.androidx.lifecycle.ComputableLiveData) arg1).computing;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).set(i1);
                    throw (Throwable) o0;
                case 12:
                    return;
            }
        }
    }

    /** getComputing$lifecycle_livedata_release()Ljava/util/concurrent/atomic/AtomicBoolean; */
    public static Object getComputing(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.ComputableLiveData) self).computing;
        return o0;
    }

    /** getExecutor$lifecycle_livedata_release()Ljava/util/concurrent/Executor; */
    public static Object getExecutor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.ComputableLiveData) self).executor;
        return o0;
    }

    /** getInvalid$lifecycle_livedata_release()Ljava/util/concurrent/atomic/AtomicBoolean; */
    public static Object getInvalid(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.ComputableLiveData) self).invalid;
        return o0;
    }

    /** getLiveData()Landroidx/lifecycle/LiveData; */
    public static Object getLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.ComputableLiveData) self).liveData;
        return o0;
    }

    /** invalidate()V */
    public static void invalidate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.arch.core.executor.ArchTaskExecutor.getInstance();
        o1 = ((api.androidx.lifecycle.ComputableLiveData) self).invalidationRunnable;
        ((api.androidx.arch.core.executor.TaskExecutor) o0).executeOnMainThread(o1);
        return;
    }
}
