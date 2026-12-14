package lowered.androidx.media;

/** androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi28 */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi28 {
    /** Landroidx/media/MediaBrowserServiceCompat; */
    public Object this$0;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi28) self).this$0 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) self).$init(arg1);
        return;
    }

    /** getCurrentBrowserInfo()Landroidx/media/MediaSessionManager$RemoteUserInfo; */
    public static Object getCurrentBrowserInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi28) self).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mCurConnection;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mConnectionFromFwk;
                    if (o1 != o0) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.media.MediaSessionManager$RemoteUserInfo.$allocate();
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mServiceFwk;
                    o1 = ((api.android.service.media.MediaBrowserService) o1).getCurrentBrowserInfo();
                    ((api.androidx.media.MediaSessionManager$RemoteUserInfo) o0).$init(o1);
                    return o0;
                case 3:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).browserInfo;
                    return o0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
