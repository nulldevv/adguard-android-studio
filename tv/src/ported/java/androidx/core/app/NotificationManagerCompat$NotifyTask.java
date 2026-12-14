package androidx.core.app;

/** NotificationManagerCompat.java */
class NotificationManagerCompat$NotifyTask implements androidx.core.app.NotificationManagerCompat$Task {
    final int id;
    final android.app.Notification notif;
    final String packageName;
    final String tag;

    public NotificationManagerCompat$NotifyTask(String text, int value, String text2, android.app.Notification notification) {
        this.packageName = text;
        this.id = value;
        this.tag = text2;
        this.notif = notification;
    }

    public void send(android.support.v4.app.a item) {
        String text = this.packageName;
        int value = this.id;
        String text2 = this.tag;
        android.app.Notification notification = this.notif;
        item.notify(text, value, text2, notification);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("NotifyTask[");
        stringBuilder.append("packageName:");
        String text = this.packageName;
        stringBuilder.append(text);
        stringBuilder.append(", id:");
        int value = this.id;
        stringBuilder.append(value);
        stringBuilder.append(", tag:");
        String text2 = this.tag;
        stringBuilder.append(text2);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
