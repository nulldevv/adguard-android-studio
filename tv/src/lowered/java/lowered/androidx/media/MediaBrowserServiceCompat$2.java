package lowered.androidx.media;

/** androidx.media.MediaBrowserServiceCompat$2 */
public final class MediaBrowserServiceCompat$2 {
    /** Landroidx/media/MediaBrowserServiceCompat; */
    public Object this$0;
    /** Landroid/support/v4/os/ResultReceiver; */
    public Object val$receiver;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat;Ljava/lang/Object;Landroid/support/v4/os/ResultReceiver;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$2) self).this$0 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$2) self).val$receiver = arg3;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) self).$init(arg2);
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
                    i0 = ((api.androidx.media.MediaBrowserServiceCompat$Result) self).getFlags();
                    i0 = i0 & 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$2) self).val$receiver;
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    ((api.android.support.v4.os.ResultReceiver) arg1).b(i0, o1);
                    return;
                case 2:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "media_item";
                    ((api.android.os.Bundle) o0).putParcelable(o1, arg1);
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$2) self).val$receiver;
                    i1 = 0;
                    o1 = null;
                    ((api.android.support.v4.os.ResultReceiver) arg1).b(i1, o0);
                    return;
            }
        }
    }

    /** onResultSent(Ljava/lang/Object;)V */
    public static void onResultSent$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.support.v4.media.MediaBrowserCompat$MediaItem.class);
        ((api.androidx.media.MediaBrowserServiceCompat$2) self).onResultSent(arg1);
        return;
    }
}
