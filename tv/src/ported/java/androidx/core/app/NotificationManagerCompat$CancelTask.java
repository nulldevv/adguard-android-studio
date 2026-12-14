package androidx.core.app;

/** NotificationManagerCompat.java */
class NotificationManagerCompat$CancelTask implements androidx.core.app.NotificationManagerCompat$Task {
    final boolean all;
    final int id;
    final String packageName;
    final String tag;

    public NotificationManagerCompat$CancelTask(String text) {
        this.packageName = text;
        this.id = 0;
        this.tag = null;
        this.all = true;
    }

    public NotificationManagerCompat$CancelTask(String text, int value, String text2) {
        this.packageName = text;
        this.id = value;
        this.tag = text2;
        this.all = false;
    }

    public void send(android.support.v4.app.a item) {
        boolean flag = this.all;
        if (!flag) {
            String text = this.packageName;
            int value = this.id;
            String text2 = this.tag;
            item.cancel(text, value, text2);
            return;
        }
        String text3 = this.packageName;
        item.cancelAll(text3);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("CancelTask[");
        stringBuilder.append("packageName:");
        String text = this.packageName;
        stringBuilder.append(text);
        stringBuilder.append(", id:");
        int value = this.id;
        stringBuilder.append(value);
        stringBuilder.append(", tag:");
        String text2 = this.tag;
        stringBuilder.append(text2);
        stringBuilder.append(", all:");
        boolean flag = this.all;
        stringBuilder.append(flag);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
