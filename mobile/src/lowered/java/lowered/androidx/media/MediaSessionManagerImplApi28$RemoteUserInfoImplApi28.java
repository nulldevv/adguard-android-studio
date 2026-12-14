package lowered.androidx.media;

/** androidx.media.MediaSessionManagerImplApi28$RemoteUserInfoImplApi28 */
public final class MediaSessionManagerImplApi28$RemoteUserInfoImplApi28 {
    /** Landroid/media/session/MediaSessionManager$RemoteUserInfo; */
    public Object mObject;

    /** <init>(Landroid/media/session/MediaSessionManager$RemoteUserInfo;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.android.media.session.MediaSessionManager$RemoteUserInfo) arg1).getPackageName();
        i1 = ((api.android.media.session.MediaSessionManager$RemoteUserInfo) arg1).getPid();
        i2 = ((api.android.media.session.MediaSessionManager$RemoteUserInfo) arg1).getUid();
        ((api.androidx.media.MediaSessionManagerImplBase$RemoteUserInfoImplBase) self).$init(o0, i1, i2);
        ((api.androidx.media.MediaSessionManagerImplApi28$RemoteUserInfoImplApi28) self).mObject = arg1;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        ((api.androidx.media.MediaSessionManagerImplBase$RemoteUserInfoImplBase) self).$init(arg1, arg2, arg3);
        o0 = api.android.media.session.MediaSessionManager$RemoteUserInfo.$allocate();
        ((api.android.media.session.MediaSessionManager$RemoteUserInfo) o0).$init(arg1, arg2, arg3);
        ((api.androidx.media.MediaSessionManagerImplApi28$RemoteUserInfoImplApi28) self).mObject = o0;
        return;
    }
}
