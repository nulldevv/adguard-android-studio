package androidx.work.impl.foreground;

/** SystemForegroundService.java */
class SystemForegroundService$3 implements Runnable {
    final androidx.work.impl.foreground.SystemForegroundService this$0;
    final int val$notificationId;

    public SystemForegroundService$3(androidx.work.impl.foreground.SystemForegroundService systemForegroundService, int value) {
        this.this$0 = systemForegroundService;
        this.val$notificationId = value;
    }

    public void run() {
        androidx.work.impl.foreground.SystemForegroundService systemForegroundService = this.this$0;
        android.app.NotificationManager notificationManager = systemForegroundService.mNotificationManager;
        int value = this.val$notificationId;
        notificationManager.cancel(value);
    }
}
