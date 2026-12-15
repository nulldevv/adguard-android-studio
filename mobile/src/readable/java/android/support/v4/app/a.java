package android.support.v4.app;

import android.app.Notification;
import android.os.IInterface;

/** INotificationSideChannel.java */
public interface a extends IInterface {
    String a = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    void cancel(String text, int number, String text2);

    void cancelAll(String text);

    void notify(String text, int number, String text2, Notification notification);
}
