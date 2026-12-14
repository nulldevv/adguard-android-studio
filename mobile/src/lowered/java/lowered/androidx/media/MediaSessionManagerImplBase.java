package lowered.androidx.media;

/** androidx.media.MediaSessionManagerImplBase */
public final class MediaSessionManagerImplBase {
    public static final boolean DEBUG = false;
    public static final String ENABLED_NOTIFICATION_LISTENERS = "enabled_notification_listeners";
    public static final String PERMISSION_MEDIA_CONTENT_CONTROL = "android.permission.MEDIA_CONTENT_CONTROL";
    public static final String PERMISSION_STATUS_BAR_SERVICE = "android.permission.STATUS_BAR_SERVICE";
    public static final String TAG = "MediaSessionManager";
    /** Landroid/content/ContentResolver; */
    public Object mContentResolver;
    /** Landroid/content/Context; */
    public Object mContext;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.media.MediaSessionManager.DEBUG;
        api.androidx.media.MediaSessionManagerImplBase.DEBUG = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.media.MediaSessionManagerImplBase) self).mContext = arg1;
        arg1 = ((api.android.content.Context) arg1).getContentResolver();
        ((api.androidx.media.MediaSessionManagerImplBase) self).mContentResolver = arg1;
        return;
    }

    /** isPermissionGranted(Landroidx/media/MediaSessionManager$RemoteUserInfoImpl;Ljava/lang/String;)Z */
    public static int isPermissionGranted(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.media.MediaSessionManager$RemoteUserInfoImpl) arg1).getPid();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 >= 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaSessionManagerImplBase) self).mContext;
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                    arg1 = ((api.androidx.media.MediaSessionManager$RemoteUserInfoImpl) arg1).getPackageName();
                    iA1 = ((api.android.content.pm.PackageManager) o0).checkPermission(arg2, arg1);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.media.MediaSessionManagerImplBase) self).mContext;
                    i3 = ((api.androidx.media.MediaSessionManager$RemoteUserInfoImpl) arg1).getPid();
                    iA1 = ((api.androidx.media.MediaSessionManager$RemoteUserInfoImpl) arg1).getUid();
                    iA1 = ((api.android.content.Context) o0).checkPermission(arg2, i3, iA1);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    return i1;
            }
        }
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.MediaSessionManagerImplBase) self).mContext;
        return o0;
    }

    /** isEnabledNotificationListener(Landroidx/media/MediaSessionManager$RemoteUserInfoImpl;)Z */
    public static int isEnabledNotificationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaSessionManagerImplBase) self).mContentResolver;
                    o1 = "enabled_notification_listeners";
                    o0 = api.android.provider.Settings$Secure.getString(o0, o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o2 = ":";
                    o0 = ((api.java.lang.String) o0).split(o2);
                    i2 = i1;
                case 2:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i3) { block = 7; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    o3 = api.android.content.ComponentName.unflattenFromString(o3);
                    if (o3 == null) { block = 6; continue; }
                case 4:
                    o3 = ((api.android.content.ComponentName) o3).getPackageName();
                    o4 = ((api.androidx.media.MediaSessionManager$RemoteUserInfoImpl) arg1).getPackageName();
                    i3 = ((api.java.lang.String) o3).$equals(o4);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** isTrustedForMediaControl(Landroidx/media/MediaSessionManager$RemoteUserInfoImpl;)Z */
    public static int isTrustedForMediaControl(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.androidx.media.MediaSessionManagerImplBase) self).mContext;
                        o1 = ((api.android.content.Context) o1).getPackageManager();
                        o2 = ((api.androidx.media.MediaSessionManager$RemoteUserInfoImpl) arg1).getPackageName();
                        o1 = ((api.android.content.pm.PackageManager) o1).getApplicationInfo(o2, i0);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o1 = "android.permission.STATUS_BAR_SERVICE";
                    i1 = ((api.androidx.media.MediaSessionManagerImplBase) self).isPermissionGranted(arg1, o1);
                    if (i1 != 0) { block = 8; continue; }
                case 5:
                    o1 = "android.permission.MEDIA_CONTENT_CONTROL";
                    i1 = ((api.androidx.media.MediaSessionManagerImplBase) self).isPermissionGranted(arg1, o1);
                    if (i1 != 0) { block = 8; continue; }
                case 6:
                    i1 = ((api.androidx.media.MediaSessionManager$RemoteUserInfoImpl) arg1).getUid();
                    i2 = 1000;
                    if (i1 == i2) { block = 8; continue; }
                case 7:
                    iA1 = ((api.androidx.media.MediaSessionManagerImplBase) self).isEnabledNotificationListener(arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    i0 = 1;
                case 9:
                    return i0;
                case 10:
                    i1 = api.androidx.media.MediaSessionManagerImplBase.DEBUG;
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Package ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.androidx.media.MediaSessionManager$RemoteUserInfoImpl) arg1).getPackageName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " doesn\'t exist";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "MediaSessionManager";
                    api.android.util.Log.d(o1, arg1);
                case 12:
                    return i0;
            }
        }
    }
}
