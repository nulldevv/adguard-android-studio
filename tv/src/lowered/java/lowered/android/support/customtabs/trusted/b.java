package lowered.android.support.customtabs.trusted;

/** android.support.customtabs.trusted.b */
public abstract class b {

    /** areNotificationsEnabled(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public abstract Object areNotificationsEnabled(Object arg1);

    /** cancelNotification(Landroid/os/Bundle;)V */
    public abstract void cancelNotification(Object arg1);

    /** extraCommand(Ljava/lang/String;Landroid/os/Bundle;Landroid/os/IBinder;)Landroid/os/Bundle; */
    public abstract Object extraCommand(String arg1, Object arg2, Object arg3);

    /** getActiveNotifications()Landroid/os/Bundle; */
    public abstract Object getActiveNotifications();

    /** getSmallIconBitmap()Landroid/os/Bundle; */
    public abstract Object getSmallIconBitmap();

    /** getSmallIconId()I */
    public abstract int getSmallIconId();

    /** notifyNotificationWithChannel(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public abstract Object notifyNotificationWithChannel(Object arg1);
}
