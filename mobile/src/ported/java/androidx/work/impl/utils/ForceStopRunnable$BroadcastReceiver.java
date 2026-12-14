package androidx.work.impl.utils;

/** ForceStopRunnable.java */
public class ForceStopRunnable$BroadcastReceiver extends android.content.BroadcastReceiver {
    private static final String TAG;

    static {
        String text = androidx.work.Logger.tagWithPrefix("ForceStopRunnable$Rcvr");
        TAG = text;
    }

    public ForceStopRunnable$BroadcastReceiver() {
        super();
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (intent == null) {
            return;
        }
        String text = intent.getAction();
        boolean flag = "ACTION_FORCE_STOP_RESCHEDULE".equals((Object) text);
        if (!flag) {
            return;
        }
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text2 = androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver.TAG;
        logger.verbose(text2, "Rescheduling alarm that keeps track of force-stops.");
        androidx.work.impl.utils.ForceStopRunnable.setAlarm(context);
    }
}
