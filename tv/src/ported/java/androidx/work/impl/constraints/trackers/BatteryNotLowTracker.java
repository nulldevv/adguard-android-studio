package androidx.work.impl.constraints.trackers;

/** BatteryNotLowTracker.kt */
public final class BatteryNotLowTracker extends androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker {
    public BatteryNotLowTracker(android.content.Context context, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor) {
        super(context, taskExecutor);
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) taskExecutor, "taskExecutor");
    }

    public android.content.IntentFilter getIntentFilter() {
        android.content.IntentFilter intentFilter = new android.content.IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    public void onBroadcastReceive(android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) intent, "intent");
        String text = intent.getAction();
        if (text != null) {
            androidx.work.Logger logger = androidx.work.Logger.get();
            String text2 = androidx.work.impl.constraints.trackers.BatteryNotLowTrackerKt.access$getTAG$p();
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
            if (value == -1980154005) {
                boolean flag = text5.equals((Object) "android.intent.action.BATTERY_OKAY");
                if (flag) {
                    Boolean item = Boolean.TRUE;
                    this.setState((Object) item);
                    return;
                }
                return;
            }
            if (value == 0x1d398bfd) {
                boolean flag2 = text5.equals((Object) "android.intent.action.BATTERY_LOW");
                if (flag2) {
                    Boolean item2 = Boolean.FALSE;
                    this.setState((Object) item2);
                    return;
                }
                return;
            }
            return;
        }
    }

    public Boolean readSystemStateTyped() {
        android.content.IntentFilter intentFilter = new android.content.IntentFilter("android.intent.action.BATTERY_CHANGED");
        android.content.Context context = this.getAppContext();
        android.content.Intent intent = context.registerReceiver((android.content.BroadcastReceiver) null, intentFilter);
        if (intent != null) {
            int value = intent.getIntExtra("status", -1);
            int value2 = intent.getIntExtra("level", -1);
            int value3 = intent.getIntExtra("scale", -1);
            float value4 = (float) value2;
            float value5 = (float) value3;
            float value6 = (value4 / value5);
            if (value == 1) {
                return Boolean.valueOf(true);
            }
            int value7 = (value6 == 0.15000000596046448f ? 0 : value6 > 0.15000000596046448f ? 1 : -1);
            if (value7 <= 0) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text = androidx.work.impl.constraints.trackers.BatteryNotLowTrackerKt.access$getTAG$p();
        logger.error(text, "getInitialState - null intent received");
        return Boolean.FALSE;
    }

    public Object readSystemState() {
        Boolean item = this.readSystemStateTyped();
        return item;
    }
}
