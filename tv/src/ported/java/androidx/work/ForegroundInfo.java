package androidx.work;

/** ForegroundInfo.java */
public final class ForegroundInfo {
    private final int mForegroundServiceType;
    private final android.app.Notification mNotification;
    private final int mNotificationId;

    public ForegroundInfo(int value, android.app.Notification notification) {
        this(value, notification, 0);
    }

    public ForegroundInfo(int value, android.app.Notification notification, int value2) {
        this.mNotificationId = value;
        this.mNotification = notification;
        this.mForegroundServiceType = value2;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = object.getClass();
            Class type2 = androidx.work.ForegroundInfo.class;
            if (type2 == type) {
                androidx.work.ForegroundInfo foregroundInfo = (androidx.work.ForegroundInfo) object;
                int value = this.mNotificationId;
                int value2 = foregroundInfo.mNotificationId;
                if (value == value2) {
                    int value3 = this.mForegroundServiceType;
                    int value4 = foregroundInfo.mForegroundServiceType;
                    if (value3 == value4) {
                        android.app.Notification notification = this.mNotification;
                        android.app.Notification notification2 = foregroundInfo.mNotification;
                        return notification.equals((Object) notification2);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int getForegroundServiceType() {
        return this.mForegroundServiceType;
    }

    public android.app.Notification getNotification() {
        return this.mNotification;
    }

    public int getNotificationId() {
        return this.mNotificationId;
    }

    public int hashCode() {
        int value = this.mNotificationId;
        int value2 = (value * 31);
        int value3 = this.mForegroundServiceType;
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        android.app.Notification notification = this.mNotification;
        int value6 = notification.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("ForegroundInfo{");
        stringBuilder.append("mNotificationId=");
        int value = this.mNotificationId;
        stringBuilder.append(value);
        stringBuilder.append(", mForegroundServiceType=");
        int value2 = this.mForegroundServiceType;
        stringBuilder.append(value2);
        stringBuilder.append(", mNotification=");
        android.app.Notification notification = this.mNotification;
        stringBuilder.append((Object) notification);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
