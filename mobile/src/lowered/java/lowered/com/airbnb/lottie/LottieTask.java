package lowered.com.airbnb.lottie;

/** LottieTask.java (com.airbnb.lottie.L) */
public final class LottieTask {
    /** Ljava/util/concurrent/Executor; */
    public static Object e;
    /** Ljava/util/Set; */
    public Object a;
    /** Ljava/util/Set; */
    public Object b;
    /** Landroid/os/Handler; */
    public Object c;
    /** Lcom/airbnb/lottie/J; */
    public volatile Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.concurrent.Executors.newCachedThreadPool();
        api.com.airbnb.lottie.LottieTask.e = o0;
        return;
    }

    /** <init>(Ljava/util/concurrent/Callable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.airbnb.lottie.LottieTask) self).$init(arg1, i0);
        return;
    }

    /** <init>(Ljava/util/concurrent/Callable;Z)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    i1 = 1;
                    ((api.java.util.LinkedHashSet) o0).$init(i1);
                    ((api.com.airbnb.lottie.LottieTask) self).a = o0;
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init(i1);
                    ((api.com.airbnb.lottie.LottieTask) self).b = o0;
                    o0 = api.android.os.Handler.$allocate();
                    o1 = api.android.os.Looper.getMainLooper();
                    ((api.android.os.Handler) o0).$init(o1);
                    ((api.com.airbnb.lottie.LottieTask) self).c = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.airbnb.lottie.LottieTask) self).d = o0;
                    if (arg2 == 0) { block = 4; continue; }
                case 1:
                    try {
                        arg1 = ((api.java.util.concurrent.Callable) arg1).call();
                        arg1 = bridge.Runtime.cast(arg1, api.com.airbnb.lottie.LottieResult.class);
                        ((api.com.airbnb.lottie.LottieTask) self).k(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = caughtError;
                    oA2 = api.com.airbnb.lottie.LottieResult.$allocate();
                    ((api.com.airbnb.lottie.LottieResult) oA2).$init(arg1);
                    ((api.com.airbnb.lottie.LottieTask) self).k(oA2);
                    block = 5; continue;
                case 4:
                    oA2 = api.com.airbnb.lottie.LottieTask.e;
                    o0 = api.com.airbnb.lottie.LottieTask$a.$allocate();
                    ((api.com.airbnb.lottie.LottieTask$a) o0).$init(self, arg1);
                    ((api.java.util.concurrent.Executor) oA2).execute(o0);
                case 5:
                    return;
            }
        }
    }

    /** a(Lcom/airbnb/lottie/L;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieTask) arg1).e();
        return;
    }

    /** b(Lcom/airbnb/lottie/L;Lcom/airbnb/lottie/J;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.com.airbnb.lottie.LottieTask) arg1).k(arg2);
        return;
    }

    /** c(Lcom/airbnb/lottie/F;)Lcom/airbnb/lottie/L; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.airbnb.lottie.LottieTask) self).d;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.com.airbnb.lottie.LottieResult) o0).a();
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.com.airbnb.lottie.LottieResult) o0).a();
                        ((api.com.airbnb.lottie.LottieListener) arg1).onResult(o0);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.com.airbnb.lottie.LottieTask) self).b;
                        ((api.java.util.Set) o0).add(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return self;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Lcom/airbnb/lottie/F;)Lcom/airbnb/lottie/L; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.airbnb.lottie.LottieTask) self).d;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.com.airbnb.lottie.LottieResult) o0).b();
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.com.airbnb.lottie.LottieResult) o0).b();
                        ((api.com.airbnb.lottie.LottieListener) arg1).onResult(o0);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.com.airbnb.lottie.LottieTask) self).a;
                        ((api.java.util.Set) o0).add(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return self;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieTask) self).d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.airbnb.lottie.LottieResult) o0).b();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.airbnb.lottie.LottieResult) o0).b();
                    ((api.com.airbnb.lottie.LottieTask) self).h(o0);
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.airbnb.lottie.LottieResult) o0).a();
                    ((api.com.airbnb.lottie.LottieTask) self).f(o0);
                case 5:
                    return;
            }
        }
    }

    /** f(Ljava/lang/Throwable;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        o1 = ((api.com.airbnb.lottie.LottieTask) self).b;
                        ((api.java.util.ArrayList) o0).$init(o1);
                        i1 = ((api.java.util.List) o0).isEmpty();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = "Lottie encountered an error but no failure listener was added:";
                        api.Y5.Logger.d(o0, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 10; continue;
                case 5:
                    try {
                        o0 = ((api.java.util.List) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.com.airbnb.lottie.LottieListener.class);
                        ((api.com.airbnb.lottie.LottieListener) o1).onResult(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    block = 6; continue;
                case 9:
                    bridge.Runtime.unlock(self);
                    return;
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.airbnb.lottie.LottieTask) self).c;
        o1 = api.com.airbnb.lottie.K.$allocate();
        ((api.com.airbnb.lottie.K) o1).$init(self);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** h(Ljava/lang/Object;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        o1 = ((api.com.airbnb.lottie.LottieTask) self).a;
                        ((api.java.util.ArrayList) o0).$init(o1);
                        o0 = ((api.java.util.List) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.com.airbnb.lottie.LottieListener.class);
                        ((api.com.airbnb.lottie.LottieListener) o1).onResult(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(Lcom/airbnb/lottie/F;)Lcom/airbnb/lottie/L; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.airbnb.lottie.LottieTask) self).b;
                        ((api.java.util.Set) o0).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return self;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(Lcom/airbnb/lottie/F;)Lcom/airbnb/lottie/L; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.airbnb.lottie.LottieTask) self).a;
                        ((api.java.util.Set) o0).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return self;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k(Lcom/airbnb/lottie/J;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieTask) self).d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.airbnb.lottie.LottieTask) self).d = arg1;
                    ((api.com.airbnb.lottie.LottieTask) self).g();
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "A task may only be set once.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
