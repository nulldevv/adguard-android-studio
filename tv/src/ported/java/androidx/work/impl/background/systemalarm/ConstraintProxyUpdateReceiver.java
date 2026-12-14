package androidx.work.impl.background.systemalarm;

/** ConstraintProxyUpdateReceiver.java */
public class ConstraintProxyUpdateReceiver extends android.content.BroadcastReceiver {
    static final String ACTION = "androidx.work.impl.background.systemalarm.UpdateProxies";
    static final String KEY_BATTERY_CHARGING_PROXY_ENABLED = "KEY_BATTERY_CHARGING_PROXY_ENABLED";
    static final String KEY_BATTERY_NOT_LOW_PROXY_ENABLED = "KEY_BATTERY_NOT_LOW_PROXY_ENABLED";
    static final String KEY_NETWORK_STATE_PROXY_ENABLED = "KEY_NETWORK_STATE_PROXY_ENABLED";
    static final String KEY_STORAGE_NOT_LOW_PROXY_ENABLED = "KEY_STORAGE_NOT_LOW_PROXY_ENABLED";
    static final String TAG;

    static {
        String text = androidx.work.Logger.tagWithPrefix("ConstrntProxyUpdtRecvr");
        TAG = text;
    }

    public ConstraintProxyUpdateReceiver() {
        super();
    }

    public static android.content.Intent newConstraintProxyUpdateIntent(android.content.Context context, boolean flag, boolean flag2, boolean flag3, boolean flag4) {
        android.content.Intent intent = new android.content.Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        Class type = androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver.class;
        android.content.ComponentName componentName = new android.content.ComponentName(context, type);
        intent.setComponent(componentName);
        android.content.Intent intent2 = intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", flag);
        android.content.Intent intent3 = intent2.putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", flag2);
        android.content.Intent intent4 = intent3.putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", flag3);
        intent4.putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", flag4);
        return intent;
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (intent == null) {
            boolean flag = "androidx.work.impl.background.systemalarm.UpdateProxies".equals((Object) null);
            if (flag) {
                android.content.BroadcastReceiver.PendingResult pendingResult = this.goAsync();
                androidx.work.impl.WorkManagerImpl workManagerImpl = androidx.work.impl.WorkManagerImpl.getInstance(context);
                androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor = workManagerImpl.getWorkTaskExecutor();
                androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1 item = new androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1(this, intent, context, pendingResult);
                taskExecutor.executeOnTaskThread((Runnable) item);
                return;
            }
            androidx.work.Logger logger = androidx.work.Logger.get();
            String text = androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver.TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring unknown action ");
            stringBuilder.append((String) null);
            String text2 = stringBuilder.toString();
            logger.debug(text, text2);
            return;
        }
        String text3 = intent.getAction();
        boolean flag2 = "androidx.work.impl.background.systemalarm.UpdateProxies".equals((Object) text3);
        if (flag2) {
            android.content.BroadcastReceiver.PendingResult pendingResult2 = this.goAsync();
            androidx.work.impl.WorkManagerImpl workManagerImpl2 = androidx.work.impl.WorkManagerImpl.getInstance(context);
            androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor2 = workManagerImpl2.getWorkTaskExecutor();
            androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1 item2 = new androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1(this, intent, context, pendingResult2);
            taskExecutor2.executeOnTaskThread((Runnable) item2);
            return;
        }
        androidx.work.Logger logger2 = androidx.work.Logger.get();
        String text4 = androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver.TAG;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Ignoring unknown action ");
        stringBuilder2.append(text3);
        String text5 = stringBuilder2.toString();
        logger2.debug(text4, text5);
    }
}
