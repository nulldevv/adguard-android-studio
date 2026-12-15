package lowered.androidx.core.app;

/** NotificationCompatSideChannelService.java (androidx.core.app.NotificationCompatSideChannelService) */
public abstract class NotificationCompatSideChannelService {

    /** cancel(Ljava/lang/String;ILjava/lang/String;)V */
    public abstract void cancel(String arg1, int arg2, String arg3);

    /** cancelAll(Ljava/lang/String;)V */
    public abstract void cancelAll(String arg1);

    /** notify(Ljava/lang/String;ILjava/lang/String;Landroid/app/Notification;)V */
    public abstract void $notify(String arg1, int arg2, String arg3, Object arg4);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.app.Service) self).$init();
        return;
    }

    /** checkPermission(ILjava/lang/String;)V */
    public static void checkPermission(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) self).getPackageManager();
                    o0 = ((api.android.content.pm.PackageManager) o0).getPackagesForUid(arg1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    i3 = ((api.java.lang.String) o3).$equals(arg2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.java.lang.SecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "NotificationSideChannelService: Uid ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = " is not authorized for package ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.SecurityException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg1 = ((api.android.content.Intent) arg1).getAction();
        o0 = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";
        ((api.java.lang.String) arg1).$equals(o0);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }
}
