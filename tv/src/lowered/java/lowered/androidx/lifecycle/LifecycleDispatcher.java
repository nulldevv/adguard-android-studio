package lowered.androidx.lifecycle;

/** androidx.lifecycle.LifecycleDispatcher */
public final class LifecycleDispatcher {
    /** Landroidx/lifecycle/LifecycleDispatcher; */
    public static Object INSTANCE;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public static Object initialized;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.lifecycle.LifecycleDispatcher.$allocate();
        ((api.androidx.lifecycle.LifecycleDispatcher) o0).$init();
        api.androidx.lifecycle.LifecycleDispatcher.INSTANCE = o0;
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
        api.androidx.lifecycle.LifecycleDispatcher.initialized = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** init(Landroid/content/Context;)V */
    public static void init(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.androidx.lifecycle.LifecycleDispatcher.initialized;
                    i1 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).getAndSet(i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                    o0 = "null cannot be cast to non-null type android.app.Application";
                    api.kotlin.jvm.internal.p.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Application.class);
                    o0 = api.androidx.lifecycle.LifecycleDispatcher$DispatcherActivityCallback.$allocate();
                    ((api.androidx.lifecycle.LifecycleDispatcher$DispatcherActivityCallback) o0).$init();
                    ((api.android.app.Application) arg1).registerActivityLifecycleCallbacks(o0);
                    return;
            }
        }
    }
}
