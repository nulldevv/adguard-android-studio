package androidx.work.impl.constraints.trackers;

/** StorageNotLowTracker.kt */
public final class StorageNotLowTracker extends androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker {
    public StorageNotLowTracker(android.content.Context context, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor) {
        super(context, taskExecutor);
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) taskExecutor, "taskExecutor");
    }

    public android.content.IntentFilter getIntentFilter() {
        android.content.IntentFilter intentFilter = new android.content.IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter;
    }

    public void onBroadcastReceive(android.content.Intent intent) {
        kotlin.jvm.internal.p.g((Object) intent, "intent");
        String text = intent.getAction();
        if (text != null) {
            androidx.work.Logger logger = androidx.work.Logger.get();
            String text2 = androidx.work.impl.constraints.trackers.StorageNotLowTrackerKt.access$getTAG$p();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Received ");
            String text3 = intent.getAction();
            stringBuilder.append(text3);
            String text4 = stringBuilder.toString();
            logger.debug(text2, text4);
            String text5 = intent.getAction();
            if (text5 == null) {
                return;
            }
            int value = text5.hashCode();
            if (value == -1181163412) {
                boolean flag = text5.equals((Object) "android.intent.action.DEVICE_STORAGE_LOW");
                if (flag) {
                    Boolean item = Boolean.FALSE;
                    this.setState((Object) item);
                    return;
                }
                return;
            }
            if (value == -730838620) {
                boolean flag2 = text5.equals((Object) "android.intent.action.DEVICE_STORAGE_OK");
                if (flag2) {
                    Boolean item2 = Boolean.TRUE;
                    this.setState((Object) item2);
                    return;
                }
                return;
            }
            return;
        }
    }

    public Boolean readSystemStateTyped() {
        android.content.Context context = this.getAppContext();
        android.content.IntentFilter intentFilter = this.getIntentFilter();
        android.content.Intent intent = context.registerReceiver((android.content.BroadcastReceiver) null, intentFilter);
        if (intent == null) {
            return Boolean.valueOf(true);
        }
        String text = intent.getAction();
        if (text != null) {
            String text2 = intent.getAction();
            if (text2 == null) {
                return Boolean.valueOf(false);
            }
            int value = text2.hashCode();
            if (value == -1181163412) {
                boolean flag = text2.equals((Object) "android.intent.action.DEVICE_STORAGE_LOW");
                return Boolean.valueOf(false);
            }
            if (value == -730838620) {
                boolean flag2 = text2.equals((Object) "android.intent.action.DEVICE_STORAGE_OK");
                if (flag2) {
                    return Boolean.valueOf(true);
                }
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object readSystemState() {
        Boolean item = this.readSystemStateTyped();
        return item;
    }
}
