package lowered.androidx.room;

/** MultiInstanceInvalidationClient.kt (androidx.room.MultiInstanceInvalidationClient) */
public final class MultiInstanceInvalidationClient {
    /** Landroid/content/Context; */
    public Object appContext;
    /** Landroidx/room/IMultiInstanceInvalidationCallback; */
    public Object callback;
    public int clientId;
    /** Ljava/util/concurrent/Executor; */
    public Object executor;
    /** Landroidx/room/InvalidationTracker; */
    public Object invalidationTracker;
    public String name;
    /** Landroidx/room/InvalidationTracker$Observer; */
    public Object observer;
    /** Ljava/lang/Runnable; */
    public Object removeObserverRunnable;
    /** Landroidx/room/IMultiInstanceInvalidationService; */
    public Object service;
    /** Landroid/content/ServiceConnection; */
    public Object serviceConnection;
    /** Ljava/lang/Runnable; */
    public Object setUpRunnable;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object stopped;

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroidx/room/InvalidationTracker;Ljava/util/concurrent/Executor;)V */
    public static void initialize(Object self, Object context, Object name, Object serviceIntent, Object invalidationTracker, Object executor) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "serviceIntent";
        api.kotlin.jvm.internal.Intrinsics.f(serviceIntent, o0);
        o0 = "invalidationTracker";
        api.kotlin.jvm.internal.Intrinsics.f(invalidationTracker, o0);
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.f(executor, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.MultiInstanceInvalidationClient) self).name = name;
        ((api.androidx.room.MultiInstanceInvalidationClient) self).invalidationTracker = invalidationTracker;
        ((api.androidx.room.MultiInstanceInvalidationClient) self).executor = executor;
        context = ((api.android.content.Context) context).getApplicationContext();
        ((api.androidx.room.MultiInstanceInvalidationClient) self).appContext = context;
        name = api.androidx.room.MultiInstanceInvalidationClient$callback$1.$allocate();
        ((api.androidx.room.MultiInstanceInvalidationClient$callback$1) name).$init(self);
        ((api.androidx.room.MultiInstanceInvalidationClient) self).callback = name;
        name = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA5 = 0;
        executor = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) name).$init(iA5);
        ((api.androidx.room.MultiInstanceInvalidationClient) self).stopped = name;
        name = api.androidx.room.MultiInstanceInvalidationClient$serviceConnection$1.$allocate();
        ((api.androidx.room.MultiInstanceInvalidationClient$serviceConnection$1) name).$init(self);
        ((api.androidx.room.MultiInstanceInvalidationClient) self).serviceConnection = name;
        o0 = api.androidx.room.d.$allocate();
        ((api.androidx.room.d) o0).$init(self);
        ((api.androidx.room.MultiInstanceInvalidationClient) self).setUpRunnable = o0;
        o0 = api.androidx.room.e.$allocate();
        ((api.androidx.room.e) o0).$init(self);
        ((api.androidx.room.MultiInstanceInvalidationClient) self).removeObserverRunnable = o0;
        invalidationTracker = ((api.androidx.room.InvalidationTracker) invalidationTracker).getTableIdLookup();
        invalidationTracker = ((api.java.util.Map) invalidationTracker).keySet();
        executor = new api.java.lang.String[iA5];
        invalidationTracker = ((api.java.util.Collection) invalidationTracker).toArray(executor);
        executor = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>";
        api.kotlin.jvm.internal.Intrinsics.d(invalidationTracker, executor);
        invalidationTracker = bridge.Runtime.cast(invalidationTracker, api.java.lang.String[].class);
        executor = api.androidx.room.MultiInstanceInvalidationClient$1.$allocate();
        ((api.androidx.room.MultiInstanceInvalidationClient$1) executor).$init(self, invalidationTracker);
        ((api.androidx.room.MultiInstanceInvalidationClient) self).setObserver(executor);
        iA4 = 1;
        ((api.android.content.Context) context).bindService(serviceIntent, name, iA4);
        return;
    }

    /** a(Landroidx/room/MultiInstanceInvalidationClient;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.room.MultiInstanceInvalidationClient.removeObserverRunnable$lambda$2(arg1);
        return;
    }

    /** b(Landroidx/room/MultiInstanceInvalidationClient;)V */
    public static void b(Object arg1) throws Throwable {
        api.androidx.room.MultiInstanceInvalidationClient.setUpRunnable$lambda$1(arg1);
        return;
    }

    /** removeObserverRunnable$lambda$2(Landroidx/room/MultiInstanceInvalidationClient;)V */
    public static void removeObserverRunnable$lambda$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) arg1).invalidationTracker;
        arg1 = ((api.androidx.room.MultiInstanceInvalidationClient) arg1).getObserver();
        ((api.androidx.room.InvalidationTracker) o0).removeObserver(arg1);
        return;
    }

    /** setUpRunnable$lambda$1(Landroidx/room/MultiInstanceInvalidationClient;)V */
    public static void setUpRunnable$lambda$1(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) arg1).service;
                        if (o0 == null) { block = 5; continue; }
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.room.MultiInstanceInvalidationClient) arg1).callback;
                        o2 = ((api.androidx.room.MultiInstanceInvalidationClient) arg1).name;
                        i0 = ((api.androidx.room.IMultiInstanceInvalidationService) o0).registerCallback(o1, o2);
                        ((api.androidx.room.MultiInstanceInvalidationClient) arg1).clientId = i0;
                        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) arg1).invalidationTracker;
                        arg1 = ((api.androidx.room.MultiInstanceInvalidationClient) arg1).getObserver();
                        ((api.androidx.room.InvalidationTracker) o0).addObserver(arg1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    o0 = "ROOM";
                    o1 = "Cannot register multi-instance invalidation callback";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o0, o1, arg1);
                case 5:
                    return;
            }
        }
    }

    /** getCallback()Landroidx/room/IMultiInstanceInvalidationCallback; */
    public static Object getCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).callback;
        return o0;
    }

    /** getClientId()I */
    public static int getClientId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).clientId;
        return i0;
    }

    /** getExecutor()Ljava/util/concurrent/Executor; */
    public static Object getExecutor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).executor;
        return o0;
    }

    /** getInvalidationTracker()Landroidx/room/InvalidationTracker; */
    public static Object getInvalidationTracker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).invalidationTracker;
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).name;
        return o0;
    }

    /** getObserver()Landroidx/room/InvalidationTracker$Observer; */
    public static Object getObserver(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).observer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "observer";
                    api.kotlin.jvm.internal.Intrinsics.w(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getRemoveObserverRunnable()Ljava/lang/Runnable; */
    public static Object getRemoveObserverRunnable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).removeObserverRunnable;
        return o0;
    }

    /** getService()Landroidx/room/IMultiInstanceInvalidationService; */
    public static Object getService(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).service;
        return o0;
    }

    /** getServiceConnection()Landroid/content/ServiceConnection; */
    public static Object getServiceConnection(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).serviceConnection;
        return o0;
    }

    /** getSetUpRunnable()Ljava/lang/Runnable; */
    public static Object getSetUpRunnable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).setUpRunnable;
        return o0;
    }

    /** getStopped()Ljava/util/concurrent/atomic/AtomicBoolean; */
    public static Object getStopped(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).stopped;
        return o0;
    }

    /** setClientId(I)V */
    public static void setClientId(Object self, int arg1) throws Throwable {
        ((api.androidx.room.MultiInstanceInvalidationClient) self).clientId = arg1;
        return;
    }

    /** setObserver(Landroidx/room/InvalidationTracker$Observer;)V */
    public static void setObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.androidx.room.MultiInstanceInvalidationClient) self).observer = arg1;
        return;
    }

    /** setService(Landroidx/room/IMultiInstanceInvalidationService;)V */
    public static void setService(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.MultiInstanceInvalidationClient) self).service = arg1;
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).stopped;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i1, i2);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).invalidationTracker;
                    o1 = ((api.androidx.room.MultiInstanceInvalidationClient) self).getObserver();
                    ((api.androidx.room.InvalidationTracker) o0).removeObserver(o1);
                case 2:
                    try {
                        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).service;
                        if (o0 == null) { block = 6; continue; }
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.androidx.room.MultiInstanceInvalidationClient) self).callback;
                        i2 = ((api.androidx.room.MultiInstanceInvalidationClient) self).clientId;
                        ((api.androidx.room.IMultiInstanceInvalidationService) o0).unregisterCallback(o1, i2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    o1 = "ROOM";
                    o2 = "Cannot unregister multi-instance invalidation callback";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o1, o2, o0);
                case 6:
                    o0 = ((api.androidx.room.MultiInstanceInvalidationClient) self).appContext;
                    o1 = ((api.androidx.room.MultiInstanceInvalidationClient) self).serviceConnection;
                    ((api.android.content.Context) o0).unbindService(o1);
                case 7:
                    return;
            }
        }
    }
}
