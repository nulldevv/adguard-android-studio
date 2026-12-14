package androidx.work.impl.foreground;

/** SystemForegroundService.java */
class SystemForegroundService$2 implements Runnable {
    final androidx.work.impl.foreground.SystemForegroundService this$0;
    final android.app.Notification val$notification;
    final int val$notificationId;

    public SystemForegroundService$2(androidx.work.impl.foreground.SystemForegroundService systemForegroundService, int value, android.app.Notification notification) {
        this.this$0 = systemForegroundService;
        this.val$notificationId = value;
        this.val$notification = notification;
    }

    public void run() {
        androidx.work.impl.foreground.SystemForegroundService systemForegroundService = this.this$0;
        android.app.NotificationManager notificationManager = systemForegroundService.mNotificationManager;
        int value = this.val$notificationId;
        android.app.Notification notification = this.val$notification;
        notificationManager.notify(value, notification);
    }
}
