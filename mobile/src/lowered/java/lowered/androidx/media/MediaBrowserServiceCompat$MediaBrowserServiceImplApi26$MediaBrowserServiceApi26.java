package lowered.androidx.media;

/** androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 {
    /** Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi26; */
    public Object this$1;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi26;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26) self).this$1 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23) self).$init(arg1, arg2);
        return;
    }

    /** onLoadChildren(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;Landroid/os/Bundle;)V */
    public static void onLoadChildren(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        api.android.support.v4.media.session.MediaSessionCompat.b(arg3);
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26) self).this$1;
        o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) o0).this$0;
        o2 = ((api.androidx.media.MediaBrowserServiceCompat) o1).mConnectionFromFwk;
        ((api.androidx.media.MediaBrowserServiceCompat) o1).mCurConnection = o2;
        o1 = api.androidx.media.MediaBrowserServiceCompat$ResultWrapper.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) o1).$init(arg2);
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) o0).onLoadChildren(arg1, o1, arg3);
        arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26) self).this$1;
        arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) arg1).this$0;
        iA2 = 0;
        arg2 = null;
        ((api.androidx.media.MediaBrowserServiceCompat) arg1).mCurConnection = arg2;
        return;
    }
}
