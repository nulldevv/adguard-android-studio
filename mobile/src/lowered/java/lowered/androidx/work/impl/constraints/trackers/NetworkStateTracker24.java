package lowered.androidx.work.impl.constraints.trackers;

/** NetworkStateTracker.kt (androidx.work.impl.constraints.trackers.NetworkStateTracker24) */
public final class NetworkStateTracker24 {
    /** Landroid/net/ConnectivityManager; */
    public Object connectivityManager;
    /** Landroidx/work/impl/constraints/trackers/NetworkStateTracker24$networkCallback$1; */
    public Object networkCallback;

    /** <init>(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;)V */
    public static void initialize(Object self, Object context, Object taskExecutor) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "taskExecutor";
        api.kotlin.jvm.internal.Intrinsics.g(taskExecutor, o0);
        ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).$init(context, taskExecutor);
        context = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).getAppContext();
        taskExecutor = "connectivity";
        context = ((api.android.content.Context) context).getSystemService(taskExecutor);
        taskExecutor = "null cannot be cast to non-null type android.net.ConnectivityManager";
        api.kotlin.jvm.internal.Intrinsics.e(context, taskExecutor);
        context = bridge.Runtime.cast(context, api.android.net.ConnectivityManager.class);
        ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24) self).connectivityManager = context;
        context = api.androidx.work.impl.constraints.trackers.NetworkStateTracker24$networkCallback$1.$allocate();
        ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24$networkCallback$1) context).$init(self);
        ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24) self).networkCallback = context;
        return;
    }

    /** access$getConnectivityManager$p(Landroidx/work/impl/constraints/trackers/NetworkStateTracker24;)Landroid/net/ConnectivityManager; */
    public static Object access$getConnectivityManager$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24) arg1).connectivityManager;
        return arg1;
    }

    /** readSystemState()Landroidx/work/impl/constraints/NetworkState; */
    public static Object readSystemState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24) self).connectivityManager;
        o0 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.getActiveNetworkState(o0);
        return o0;
    }

    /** readSystemState()Ljava/lang/Object; */
    public static Object readSystemState$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24) self).readSystemState();
        return o0;
    }

    /** startTracking()V */
    public static void startTracking(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Received exception while registering network callback";
                case 1:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.access$getTAG$p();
                        o3 = "Registering network callback";
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                        o1 = ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24) self).connectivityManager;
                        o2 = ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24) self).networkCallback;
                        api.androidx.work.impl.utils.NetworkApi24.registerDefaultNetworkCallbackCompat(o1, o2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 7; continue;
                case 3:
                    o1 = caughtError;
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    block = 6; continue;
                case 5:
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.access$getTAG$p();
                    ((api.androidx.work.Logger) o2).error(o3, o0, o1);
                    block = 7; continue;
                case 6:
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.access$getTAG$p();
                    ((api.androidx.work.Logger) o2).error(o3, o0, o1);
                case 7:
                    return;
            }
        }
    }

    /** stopTracking()V */
    public static void stopTracking(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Received exception while unregistering network callback";
                case 1:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.access$getTAG$p();
                        o3 = "Unregistering network callback";
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                        o1 = ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24) self).connectivityManager;
                        o2 = ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24) self).networkCallback;
                        api.androidx.work.impl.utils.NetworkApi21.unregisterNetworkCallbackCompat(o1, o2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 7; continue;
                case 3:
                    o1 = caughtError;
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    block = 6; continue;
                case 5:
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.access$getTAG$p();
                    ((api.androidx.work.Logger) o2).error(o3, o0, o1);
                    block = 7; continue;
                case 6:
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.access$getTAG$p();
                    ((api.androidx.work.Logger) o2).error(o3, o0, o1);
                case 7:
                    return;
            }
        }
    }
}
