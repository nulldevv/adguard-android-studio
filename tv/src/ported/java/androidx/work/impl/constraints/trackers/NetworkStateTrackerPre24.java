package androidx.work.impl.constraints.trackers;

/** NetworkStateTracker.kt */
public final class NetworkStateTrackerPre24 extends androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker {
    private final android.net.ConnectivityManager connectivityManager;

    public NetworkStateTrackerPre24(android.content.Context context, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor) {
        super(context, taskExecutor);
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) taskExecutor, "taskExecutor");
        android.content.Context context2 = this.getAppContext();
        Object object = context2.getSystemService("connectivity");
        kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type android.net.ConnectivityManager");
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) object;
        this.connectivityManager = connectivityManager;
    }

    public static void getIntentFilter$annotations() {

    }

    public android.content.IntentFilter getIntentFilter() {
        return new android.content.IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    public void onBroadcastReceive(android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) intent, "intent");
        String text = intent.getAction();
        boolean flag = kotlin.jvm.internal.p.a((Object) text, (Object) "android.net.conn.CONNECTIVITY_CHANGE");
        if (!flag) {
            return;
        }
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text2 = androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.access$getTAG$p();
        logger.debug(text2, "Network broadcast received");
        android.net.ConnectivityManager connectivityManager2 = this.connectivityManager;
        androidx.work.impl.constraints.NetworkState networkState = androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.getActiveNetworkState(connectivityManager2);
        this.setState((Object) networkState);
    }

    public androidx.work.impl.constraints.NetworkState readSystemStateTyped() {
        android.net.ConnectivityManager connectivityManager2 = this.connectivityManager;
        return androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.getActiveNetworkState(connectivityManager2);
    }

    public Object readSystemState() {
        androidx.work.impl.constraints.NetworkState networkState = this.readSystemStateTyped();
        return networkState;
    }
}
