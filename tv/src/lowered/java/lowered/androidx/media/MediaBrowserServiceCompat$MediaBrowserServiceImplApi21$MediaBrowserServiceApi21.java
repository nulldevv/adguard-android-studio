package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$MediaBrowserServiceApi21) */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$MediaBrowserServiceApi21 {
    /** Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi21; */
    public Object this$1;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi21;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$MediaBrowserServiceApi21) self).this$1 = arg1;
        ((api.android.service.media.MediaBrowserService) self).$init();
        ((api.android.content.ContextWrapper) self).attachBaseContext(arg2);
        return;
    }

    /** onGetRoot(Ljava/lang/String;ILandroid/os/Bundle;)Landroid/service/media/MediaBrowserService$BrowserRoot; */
    public static Object onGetRoot(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.android.support.v4.media.session.MediaSessionCompat.a(arg3);
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$MediaBrowserServiceApi21) self).this$1;
                    i1 = 0;
                    o1 = null;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    o2 = o1;
                    block = 3; continue;
                case 2:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init(arg3);
                case 3:
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) o0).onGetRoot(arg1, arg2, o2);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = api.android.service.media.MediaBrowserService$BrowserRoot.$allocate();
                    oA2 = api.androidx.media.MediaBrowserServiceCompat$BrowserRoot.access$000(arg1);
                    arg1 = api.androidx.media.MediaBrowserServiceCompat$BrowserRoot.access$100(arg1);
                    ((api.android.service.media.MediaBrowserService$BrowserRoot) o1).$init(oA2, arg1);
                case 6:
                    return o1;
            }
        }
    }

    /** onLoadChildren(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;)V */
    public static void onLoadChildren(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$MediaBrowserServiceApi21) self).this$1;
        o1 = api.androidx.media.MediaBrowserServiceCompat$ResultWrapper.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) o1).$init(arg2);
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) o0).onLoadChildren(arg1, o1);
        return;
    }
}
