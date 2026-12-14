package lowered.android.support.v4.app;

/** android.support.v4.app.a */
public abstract class a {
    public static String a;

    /** cancel(Ljava/lang/String;ILjava/lang/String;)V */
    public abstract void cancel(String arg1, int arg2, String arg3);

    /** cancelAll(Ljava/lang/String;)V */
    public abstract void cancelAll(String arg1);

    /** notify(Ljava/lang/String;ILjava/lang/String;Landroid/app/Notification;)V */
    public abstract void $notify(String arg1, int arg2, String arg3, Object arg4);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        i0 = 36;
        i1 = 46;
        o2 = "android$support$v4$app$INotificationSideChannel";
        o0 = ((api.java.lang.String) o2).replace(i0, i1);
        api.android.support.v4.app.a.a = o0;
        return;
    }
}
