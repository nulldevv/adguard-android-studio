package lowered.androidx.media;

/** androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23 */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23 {
    /** Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi23; */
    public Object this$1;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi23;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23) self).this$1 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$MediaBrowserServiceApi21) self).$init(arg1, arg2);
        return;
    }

    /** onLoadItem(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;)V */
    public static void onLoadItem(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23) self).this$1;
        o1 = api.androidx.media.MediaBrowserServiceCompat$ResultWrapper.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) o1).$init(arg2);
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23) o0).onLoadItem(arg1, o1);
        return;
    }
}
