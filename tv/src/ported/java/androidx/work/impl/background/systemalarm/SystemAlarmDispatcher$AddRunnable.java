package androidx.work.impl.background.systemalarm;

/** SystemAlarmDispatcher.java */
class SystemAlarmDispatcher$AddRunnable implements Runnable {
    private final androidx.work.impl.background.systemalarm.SystemAlarmDispatcher mDispatcher;
    private final android.content.Intent mIntent;
    private final int mStartId;

    public SystemAlarmDispatcher$AddRunnable(androidx.work.impl.background.systemalarm.SystemAlarmDispatcher systemAlarmDispatcher, android.content.Intent intent, int value) {
        this.mDispatcher = systemAlarmDispatcher;
        this.mIntent = intent;
        this.mStartId = value;
    }

    public void run() {
        androidx.work.impl.background.systemalarm.SystemAlarmDispatcher systemAlarmDispatcher = this.mDispatcher;
        android.content.Intent intent = this.mIntent;
        int value = this.mStartId;
        systemAlarmDispatcher.add(intent, value);
    }
}
