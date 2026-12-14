package androidx.work.impl.foreground;

/** SystemForegroundService.java */
class SystemForegroundService$1 implements Runnable {
    final androidx.work.impl.foreground.SystemForegroundService this$0;
    final android.app.Notification val$notification;
    final int val$notificationId;
    final int val$notificationType;

    public SystemForegroundService$1(androidx.work.impl.foreground.SystemForegroundService systemForegroundService, int value, android.app.Notification notification, int value2) {
        this.this$0 = systemForegroundService;
        this.val$notificationId = value;
        this.val$notification = notification;
        this.val$notificationType = value2;
    }

    public void run() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 31) {
            if (value < 29) {
                androidx.work.impl.foreground.SystemForegroundService systemForegroundService = this.this$0;
                int value2 = this.val$notificationId;
                android.app.Notification notification = this.val$notification;
                ((android.app.Service) systemForegroundService).startForeground(value2, notification);
                return;
            }
            androidx.work.impl.foreground.SystemForegroundService systemForegroundService2 = this.this$0;
            int value3 = this.val$notificationId;
            android.app.Notification notification2 = this.val$notification;
            int value4 = this.val$notificationType;
            androidx.work.impl.foreground.SystemForegroundService$Api29Impl.startForeground((android.app.Service) systemForegroundService2, value3, notification2, value4);
            return;
        }
        androidx.work.impl.foreground.SystemForegroundService systemForegroundService3 = this.this$0;
        int value5 = this.val$notificationId;
        android.app.Notification notification3 = this.val$notification;
        int value6 = this.val$notificationType;
        androidx.work.impl.foreground.SystemForegroundService$Api31Impl.startForeground((android.app.Service) systemForegroundService3, value5, notification3, value6);
    }
}
