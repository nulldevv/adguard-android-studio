package lowered.androidx.work.impl.constraints.trackers;

/** NetworkStateTracker.kt (androidx.work.impl.constraints.trackers.NetworkStateTrackerKt) */
public final class NetworkStateTrackerKt {
    public static String TAG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "NetworkStateTracker";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        o1 = "tagWithPrefix(\"NetworkStateTracker\")";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.TAG = o0;
        return;
    }

    /** NetworkStateTracker(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;)Landroidx/work/impl/constraints/trackers/ConstraintTracker; */
    public static Object NetworkStateTracker(Object context, Object taskExecutor) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "taskExecutor";
        api.kotlin.jvm.internal.Intrinsics.g(taskExecutor, o0);
        o0 = api.androidx.work.impl.constraints.trackers.NetworkStateTracker24.$allocate();
        ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24) o0).$init(context, taskExecutor);
        return o0;
    }

    /** access$getTAG$p()Ljava/lang/String; */
    public static Object access$getTAG$p() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.TAG;
        return o0;
    }

    /** getActiveNetworkState(Landroid/net/ConnectivityManager;)Landroidx/work/impl/constraints/NetworkState; */
    public static Object getActiveNetworkState(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.android.net.ConnectivityManager) arg1).getActiveNetworkInfo();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i3 = ((api.android.net.NetworkInfo) o0).isConnected();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i3 = i2;
                    block = 4; continue;
                case 3:
                    i3 = i1;
                case 4:
                    i4 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.isActiveNetworkValidated(arg1);
                    iA0 = api.androidx.core.net.ConnectivityManagerCompat.isActiveNetworkMetered(arg1);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i0 = ((api.android.net.NetworkInfo) o0).isRoaming();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    i1 = i2;
                case 7:
                    o0 = api.androidx.work.impl.constraints.NetworkState.$allocate();
                    ((api.androidx.work.impl.constraints.NetworkState) o0).$init(i3, i4, iA0, i1);
                    return o0;
            }
        }
    }

    /** getActiveNetworkState$annotations(Landroid/net/ConnectivityManager;)V */
    public static void getActiveNetworkState$annotations(Object arg1) throws Throwable {
        return;
    }

    /** isActiveNetworkValidated(Landroid/net/ConnectivityManager;)Z */
    public static int isActiveNetworkValidated(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.work.impl.utils.NetworkApi23.getActiveNetworkCompat(arg1);
                        arg1 = api.androidx.work.impl.utils.NetworkApi21.getNetworkCapabilitiesCompat(arg1, o1);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = 16;
                        i0 = api.androidx.work.impl.utils.NetworkApi21.hasCapabilityCompat(arg1, i1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.TAG;
                    o3 = "Unable to validate active network";
                    ((api.androidx.work.Logger) o1).error(o2, o3, arg1);
                case 5:
                    return i0;
            }
        }
    }
}
