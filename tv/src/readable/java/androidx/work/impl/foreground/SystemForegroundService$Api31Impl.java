package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.Service;
import androidx.work.Logger;

/** SystemForegroundService.java */
class SystemForegroundService$Api31Impl {
    private SystemForegroundService$Api31Impl() {
    }

    public static void startForeground(Service service, int number, Notification notification, int number2) {
        try {
            service.startForeground(number, notification, number2);
        } catch (SecurityException securityException) {
            Logger.get().warning(SystemForegroundService.access$000(), "Unable to start foreground service", securityException);
        }
    }
}
