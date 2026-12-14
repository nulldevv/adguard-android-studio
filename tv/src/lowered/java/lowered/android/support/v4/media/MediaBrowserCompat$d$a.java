package lowered.android.support.v4.media;

/** android.support.v4.media.MediaBrowserCompat$d$a */
public final class MediaBrowserCompat$d$a {
    /** Landroid/support/v4/media/MediaBrowserCompat$d; */
    public Object a;

    /** <init>(Landroid/support/v4/media/MediaBrowserCompat$d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.support.v4.media.MediaBrowserCompat$d$a) self).a = arg1;
        ((api.android.media.browse.MediaBrowser$ItemCallback) self).$init();
        return;
    }

    /** onError(Ljava/lang/String;)V */
    public static void onError(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.MediaBrowserCompat$d$a) self).a;
        ((api.android.support.v4.media.MediaBrowserCompat$d) o0).a(arg1);
        return;
    }

    /** onItemLoaded(Landroid/media/browse/MediaBrowser$MediaItem;)V */
    public static void onItemLoaded(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.MediaBrowserCompat$d$a) self).a;
        arg1 = api.android.support.v4.media.MediaBrowserCompat$MediaItem.a(arg1);
        ((api.android.support.v4.media.MediaBrowserCompat$d) o0).b(arg1);
        return;
    }
}
