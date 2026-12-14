package lowered.androidx.work.impl.constraints.trackers;

/** androidx.work.impl.constraints.trackers.NetworkStateTracker24$networkCallback$1 */
public final class NetworkStateTracker24$networkCallback$1 {
    /** Landroidx/work/impl/constraints/trackers/NetworkStateTracker24; */
    public Object this$0;

    /** <init>(Landroidx/work/impl/constraints/trackers/NetworkStateTracker24;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24$networkCallback$1) self).this$0 = arg1;
        ((api.android.net.ConnectivityManager$NetworkCallback) self).$init();
        return;
    }

    /** onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V */
    public static void onCapabilitiesChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "network";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "capabilities";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = api.androidx.work.Logger.get();
        o0 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.access$getTAG$p();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Network capabilities changed: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg2);
        arg2 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.androidx.work.Logger) arg1).debug(o0, arg2);
        arg1 = ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24$networkCallback$1) self).this$0;
        arg2 = api.androidx.work.impl.constraints.trackers.NetworkStateTracker24.access$getConnectivityManager$p(arg1);
        arg2 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.getActiveNetworkState(arg2);
        ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) arg1).setState(arg2);
        return;
    }

    /** onLost(Landroid/net/Network;)V */
    public static void onLost(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "network";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.androidx.work.Logger.get();
        o0 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.access$getTAG$p();
        o1 = "Network connection lost";
        ((api.androidx.work.Logger) arg1).debug(o0, o1);
        arg1 = ((api.androidx.work.impl.constraints.trackers.NetworkStateTracker24$networkCallback$1) self).this$0;
        o0 = api.androidx.work.impl.constraints.trackers.NetworkStateTracker24.access$getConnectivityManager$p(arg1);
        o0 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.getActiveNetworkState(o0);
        ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) arg1).setState(o0);
        return;
    }
}
