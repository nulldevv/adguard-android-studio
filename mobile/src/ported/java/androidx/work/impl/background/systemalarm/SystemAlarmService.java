package androidx.work.impl.background.systemalarm;

/** SystemAlarmService.java */
public class SystemAlarmService extends androidx.lifecycle.LifecycleService implements androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$CommandsCompletedListener {
    private static final String TAG;
    private androidx.work.impl.background.systemalarm.SystemAlarmDispatcher mDispatcher;
    private boolean mIsShutdown;

    static {
        String text = androidx.work.Logger.tagWithPrefix("SystemAlarmService");
        TAG = text;
    }

    public SystemAlarmService() {
        super();
    }

    private void initializeDispatcher() {
        androidx.work.impl.background.systemalarm.SystemAlarmDispatcher systemAlarmDispatcher = new androidx.work.impl.background.systemalarm.SystemAlarmDispatcher((android.content.Context) this);
        this.mDispatcher = systemAlarmDispatcher;
        systemAlarmDispatcher.setCompletedListener((androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$CommandsCompletedListener) this);
    }

    public void onAllCommandsCompleted() {
        this.mIsShutdown = true;
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text = androidx.work.impl.background.systemalarm.SystemAlarmService.TAG;
        logger.debug(text, "All commands completed in dispatcher");
        androidx.work.impl.utils.WakeLocks.checkWakeLocks();
        this.stopSelf();
    }

    public void onCreate() {
        super.onCreate();
        this.initializeDispatcher();
        this.mIsShutdown = false;
    }

    public void onDestroy() {
        super.onDestroy();
        this.mIsShutdown = true;
        androidx.work.impl.background.systemalarm.SystemAlarmDispatcher systemAlarmDispatcher = this.mDispatcher;
        systemAlarmDispatcher.onDestroy();
    }

    public int onStartCommand(android.content.Intent intent, int value, int value2) {
        super.onStartCommand(intent, value, value2);
        boolean flag = this.mIsShutdown;
        if (!flag) {
            if (intent == null) {
                return 3;
            }
            androidx.work.impl.background.systemalarm.SystemAlarmDispatcher systemAlarmDispatcher = this.mDispatcher;
            systemAlarmDispatcher.add(intent, value2);
            return 3;
        }
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text = androidx.work.impl.background.systemalarm.SystemAlarmService.TAG;
        logger.info(text, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
        androidx.work.impl.background.systemalarm.SystemAlarmDispatcher systemAlarmDispatcher2 = this.mDispatcher;
        systemAlarmDispatcher2.onDestroy();
        this.initializeDispatcher();
        this.mIsShutdown = false;
        if (intent == null) {
            return 3;
        }
        androidx.work.impl.background.systemalarm.SystemAlarmDispatcher systemAlarmDispatcher3 = this.mDispatcher;
        systemAlarmDispatcher3.add(intent, value2);
        return 3;
    }
}
