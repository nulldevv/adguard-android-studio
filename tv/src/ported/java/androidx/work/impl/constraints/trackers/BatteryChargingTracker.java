package androidx.work.impl.constraints.trackers;

/** BatteryChargingTracker.kt */
public final class BatteryChargingTracker extends androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker {
    public BatteryChargingTracker(android.content.Context context, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor) {
        super(context, taskExecutor);
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) taskExecutor, "taskExecutor");
    }

    private final boolean isBatteryChangedIntentCharging(android.content.Intent intent) {
        int value = intent.getIntExtra("status", -1);
        if (value == 2) {
            return true;
        }
        if (value != 5) {
            return false;
        }
        return true;
    }

    public android.content.IntentFilter getIntentFilter() {
        android.content.IntentFilter intentFilter = new android.content.IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    public void onBroadcastReceive(android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) intent, "intent");
        String text = intent.getAction();
        if (text != null) {
            androidx.work.Logger logger = androidx.work.Logger.get();
            String text2 = androidx.work.impl.constraints.trackers.BatteryChargingTrackerKt.access$getTAG$p();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Received ");
            stringBuilder.append(text);
            String text3 = stringBuilder.toString();
            logger.debug(text2, text3);
            int value = text.hashCode();
            switch (value) {
                case -1886648615:
                {
                    boolean flag = text.equals((Object) "android.intent.action.ACTION_POWER_DISCONNECTED");
                    if (flag) {
                        Boolean item = Boolean.FALSE;
                        this.setState((Object) item);
                        return;
                    }
                    return;
                }
                case -54942926:
                {
                    boolean flag2 = text.equals((Object) "android.os.action.DISCHARGING");
                    if (flag2) {
                        Boolean item2 = Boolean.FALSE;
                        this.setState((Object) item2);
                        return;
                    }
                    return;
                }
                case 948344062:
                {
                    boolean flag3 = text.equals((Object) "android.os.action.CHARGING");
                    if (flag3) {
                        Boolean item3 = Boolean.TRUE;
                        this.setState((Object) item3);
                        return;
                    }
                    return;
                }
                case 1019184907:
                {
                    boolean flag4 = text.equals((Object) "android.intent.action.ACTION_POWER_CONNECTED");
                    if (flag4) {
                        Boolean item4 = Boolean.TRUE;
                        this.setState((Object) item4);
                        return;
                    }
                    return;
                }
            }
            return;
        }
    }

    public Boolean readSystemStateTyped() {
        android.content.IntentFilter intentFilter = new android.content.IntentFilter("android.intent.action.BATTERY_CHANGED");
        android.content.Context context = this.getAppContext();
        android.content.Intent intent = context.registerReceiver((android.content.BroadcastReceiver) null, intentFilter);
        if (intent != null) {
            boolean flag = this.isBatteryChangedIntentCharging(intent);
            return Boolean.valueOf(flag);
        }
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text = androidx.work.impl.constraints.trackers.BatteryChargingTrackerKt.access$getTAG$p();
        logger.error(text, "getInitialState - null intent received");
        return Boolean.FALSE;
    }

    public Object readSystemState() {
        Boolean item = this.readSystemStateTyped();
        return item;
    }
}
