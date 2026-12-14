package androidx.core.app;

/** ServiceCompat.java */
class ServiceCompat$Api29Impl {
    private ServiceCompat$Api29Impl() {}

    public static void startForeground(android.app.Service service, int value, android.app.Notification notification, int value2) {
        if (value2 == 0) {
            service.startForeground(value, notification, value2);
            return;
        }
        if (value2 != -1) {
            int value3 = (value2 & 255);
            service.startForeground(value, notification, value3);
            return;
        }
        service.startForeground(value, notification, value2);
    }
}
