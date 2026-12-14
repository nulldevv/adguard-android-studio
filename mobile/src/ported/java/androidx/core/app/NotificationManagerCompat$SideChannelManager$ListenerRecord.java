package androidx.core.app;

/** NotificationManagerCompat.java */
class NotificationManagerCompat$SideChannelManager$ListenerRecord {
    boolean bound;
    final android.content.ComponentName componentName;
    int retryCount;
    android.support.v4.app.a service;
    java.util.ArrayDeque taskQueue;

    public NotificationManagerCompat$SideChannelManager$ListenerRecord(android.content.ComponentName componentName) {
        this.bound = false;
        java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque();
        this.taskQueue = arrayDeque;
        this.retryCount = 0;
        this.componentName = componentName;
    }
}
