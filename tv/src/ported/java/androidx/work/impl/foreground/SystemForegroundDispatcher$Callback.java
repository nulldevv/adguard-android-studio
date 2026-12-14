package androidx.work.impl.foreground;

/** SystemForegroundDispatcher.java */
interface SystemForegroundDispatcher$Callback {
    void cancelNotification(int value);

    void notify(int value, android.app.Notification notification);

    void startForeground(int value, int value2, android.app.Notification notification);

    void stop();
}
