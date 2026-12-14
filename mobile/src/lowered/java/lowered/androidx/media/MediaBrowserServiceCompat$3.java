package lowered.androidx.media;

/** androidx.media.MediaBrowserServiceCompat$3 */
public final class MediaBrowserServiceCompat$3 {
    /** Landroidx/media/MediaBrowserServiceCompat; */
    public Object this$0;
    /** Landroid/support/v4/os/ResultReceiver; */
    public Object val$receiver;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat;Ljava/lang/Object;Landroid/support/v4/os/ResultReceiver;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$3) self).this$0 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$3) self).val$receiver = arg3;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) self).$init(arg2);
        return;
    }

    /** onResultSent(Ljava/lang/Object;)V */
    public static void onResultSent(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.androidx.media.MediaBrowserServiceCompat$3) self).onResultSent(arg1);
        return;
    }

    /** onResultSent(Ljava/util/List;)V */
    public static void onResultSent$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.media.MediaBrowserServiceCompat$Result) self).getFlags();
                    i0 = i0 & 4;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    i1 = 0;
                    o1 = null;
                    o2 = new api.android.support.v4.media.MediaBrowserCompat$MediaItem[i1];
                    arg1 = ((api.java.util.List) arg1).toArray(o2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Parcelable[].class);
                    o2 = "search_results";
                    ((api.android.os.Bundle) o0).putParcelableArray(o2, arg1);
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$3) self).val$receiver;
                    ((api.android.support.v4.os.ResultReceiver) arg1).b(i1, o0);
                    return;
                case 4:
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$3) self).val$receiver;
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    ((api.android.support.v4.os.ResultReceiver) arg1).b(i0, o1);
                    return;
            }
        }
    }
}
