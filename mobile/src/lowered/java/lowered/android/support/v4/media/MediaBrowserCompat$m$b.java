package lowered.android.support.v4.media;

/** android.support.v4.media.MediaBrowserCompat$m$b */
public final class MediaBrowserCompat$m$b {
    /** Landroid/support/v4/media/MediaBrowserCompat$m; */
    public Object b;

    /** <init>(Landroid/support/v4/media/MediaBrowserCompat$m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.support.v4.media.MediaBrowserCompat$m$b) self).b = arg1;
        ((api.android.support.v4.media.MediaBrowserCompat$m$a) self).$init(arg1);
        return;
    }

    /** onChildrenLoaded(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)V */
    public static void onChildrenLoaded(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        api.android.support.v4.media.session.MediaSessionCompat.b(arg3);
        o0 = ((api.android.support.v4.media.MediaBrowserCompat$m$b) self).b;
        arg2 = api.android.support.v4.media.MediaBrowserCompat$MediaItem.b(arg2);
        ((api.android.support.v4.media.MediaBrowserCompat$m) o0).b(arg1, arg2, arg3);
        return;
    }

    /** onError(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onError(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        api.android.support.v4.media.session.MediaSessionCompat.b(arg2);
        o0 = ((api.android.support.v4.media.MediaBrowserCompat$m$b) self).b;
        ((api.android.support.v4.media.MediaBrowserCompat$m) o0).d(arg1, arg2);
        return;
    }
}
