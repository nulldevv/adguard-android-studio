package lowered.android.support.v4.media;

/** android.support.v4.media.MediaBrowserCompat$b */
public final class MediaBrowserCompat$b {
    /** Landroid/media/browse/MediaBrowser$ConnectionCallback; */
    public Object mConnectionCallbackFwk;
    /** Landroid/support/v4/media/MediaBrowserCompat$b$b; */
    public Object mConnectionCallbackInternal;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.support.v4.media.MediaBrowserCompat$b$a.$allocate();
        ((api.android.support.v4.media.MediaBrowserCompat$b$a) o0).$init(self);
        ((api.android.support.v4.media.MediaBrowserCompat$b) self).mConnectionCallbackFwk = o0;
        return;
    }

    /** onConnected()V */
    public static void onConnected(Object self) throws Throwable {
        return;
    }

    /** onConnectionFailed()V */
    public static void onConnectionFailed(Object self) throws Throwable {
        return;
    }

    /** onConnectionSuspended()V */
    public static void onConnectionSuspended(Object self) throws Throwable {
        return;
    }

    /** setInternalConnectionCallback(Landroid/support/v4/media/MediaBrowserCompat$b$b;)V */
    public static void setInternalConnectionCallback(Object self, Object arg1) throws Throwable {
        ((api.android.support.v4.media.MediaBrowserCompat$b) self).mConnectionCallbackInternal = arg1;
        return;
    }
}
