package androidx.work.impl.constraints.trackers;

/** BroadcastReceiverConstraintTracker.kt */
public abstract class BroadcastReceiverConstraintTracker extends androidx.work.impl.constraints.trackers.ConstraintTracker {
    private final android.content.BroadcastReceiver broadcastReceiver;

    public BroadcastReceiverConstraintTracker(android.content.Context context, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor) {
        super(context, taskExecutor);
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) taskExecutor, "taskExecutor");
        androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1 item = new androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1(this);
        this.broadcastReceiver = item;
    }

    public abstract android.content.IntentFilter getIntentFilter();

    public abstract void onBroadcastReceive(android.content.Intent intent);

    public void startTracking() {
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text = androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTrackerKt.access$getTAG$p();
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.getClass();
        String text2 = type.getSimpleName();
        stringBuilder.append(text2);
        stringBuilder.append(": registering receiver");
        String text3 = stringBuilder.toString();
        logger.debug(text, text3);
        android.content.Context context = this.getAppContext();
        android.content.BroadcastReceiver broadcastReceiver2 = this.broadcastReceiver;
        android.content.IntentFilter intentFilter = this.getIntentFilter();
        context.registerReceiver(broadcastReceiver2, intentFilter);
    }

    public void stopTracking() {
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text = androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTrackerKt.access$getTAG$p();
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.getClass();
        String text2 = type.getSimpleName();
        stringBuilder.append(text2);
        stringBuilder.append(": unregistering receiver");
        String text3 = stringBuilder.toString();
        logger.debug(text, text3);
        android.content.Context context = this.getAppContext();
        android.content.BroadcastReceiver broadcastReceiver2 = this.broadcastReceiver;
        context.unregisterReceiver(broadcastReceiver2);
    }
}
