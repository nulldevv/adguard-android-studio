package androidx.work.impl.background.systemalarm;

/** SystemAlarmDispatcher.java */
class SystemAlarmDispatcher$DequeueAndCheckForCompletion implements Runnable {
    private final androidx.work.impl.background.systemalarm.SystemAlarmDispatcher mDispatcher;

    public SystemAlarmDispatcher$DequeueAndCheckForCompletion(androidx.work.impl.background.systemalarm.SystemAlarmDispatcher systemAlarmDispatcher) {
        this.mDispatcher = systemAlarmDispatcher;
    }

    public void run() {
        androidx.work.impl.background.systemalarm.SystemAlarmDispatcher systemAlarmDispatcher = this.mDispatcher;
        systemAlarmDispatcher.dequeueAndCheckForCompletion();
    }
}
