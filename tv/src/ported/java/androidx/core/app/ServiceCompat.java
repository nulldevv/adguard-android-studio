package androidx.core.app;

/** ServiceCompat.java */
public final class ServiceCompat {
    private static final int FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_Q = 255;
    private static final int FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_U = 0x40000fff;
    public static final int START_STICKY = 1;
    public static final int STOP_FOREGROUND_DETACH = 2;
    public static final int STOP_FOREGROUND_REMOVE = 1;

    private ServiceCompat() {}

    public static void startForeground(android.app.Service service, int value, android.app.Notification notification, int value2) {
        int value3 = android.os.Build.VERSION.SDK_INT;
        if (value3 < 34) {
            if (value3 < 29) {
                service.startForeground(value, notification);
                return;
            }
            androidx.core.app.ServiceCompat$Api29Impl.startForeground(service, value, notification, value2);
            return;
        }
        androidx.core.app.ServiceCompat$Api34Impl.startForeground(service, value, notification, value2);
    }

    public static void stopForeground(android.app.Service service, int value) {
        androidx.core.app.ServiceCompat$Api24Impl.stopForeground(service, value);
    }
}
