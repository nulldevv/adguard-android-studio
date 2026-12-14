package lowered.androidx.media;

/** androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1 */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1 {
    /** Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi23; */
    public Object this$1;
    /** Landroidx/media/MediaBrowserServiceCompat$ResultWrapper; */
    public Object val$resultWrapper;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi23;Ljava/lang/Object;Landroidx/media/MediaBrowserServiceCompat$ResultWrapper;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1) self).this$1 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1) self).val$resultWrapper = arg3;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) self).$init(arg2);
        return;
    }

    /** detach()V */
    public static void detach(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1) self).val$resultWrapper;
        ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) o0).detach();
        return;
    }

    /** onResultSent(Landroid/support/v4/media/MediaBrowserCompat$MediaItem;)V */
    public static void onResultSent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1) self).val$resultWrapper;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) arg1).sendResult(o0);
                    block = 3; continue;
                case 2:
                    o0 = api.android.os.Parcel.obtain();
                    i1 = 0;
                    o1 = null;
                    ((api.android.support.v4.media.MediaBrowserCompat$MediaItem) arg1).writeToParcel(o0, i1);
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1) self).val$resultWrapper;
                    ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) arg1).sendResult(o0);
                case 3:
                    return;
            }
        }
    }

    /** onResultSent(Ljava/lang/Object;)V */
    public static void onResultSent$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.support.v4.media.MediaBrowserCompat$MediaItem.class);
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1) self).onResultSent(arg1);
        return;
    }
}
