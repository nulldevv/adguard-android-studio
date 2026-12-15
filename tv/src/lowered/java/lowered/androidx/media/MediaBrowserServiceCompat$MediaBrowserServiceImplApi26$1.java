package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1) */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1 {
    /** Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi26; */
    public Object this$1;
    /** Landroid/os/Bundle; */
    public Object val$options;
    /** Landroidx/media/MediaBrowserServiceCompat$ResultWrapper; */
    public Object val$resultWrapper;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi26;Ljava/lang/Object;Landroidx/media/MediaBrowserServiceCompat$ResultWrapper;Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1) self).this$1 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1) self).val$resultWrapper = arg3;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1) self).val$options = arg4;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) self).$init(arg2);
        return;
    }

    /** detach()V */
    public static void detach(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1) self).val$resultWrapper;
        ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) o0).detach();
        return;
    }

    /** onResultSent(Ljava/lang/Object;)V */
    public static void onResultSent(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1) self).onResultSent(arg1);
        return;
    }

    /** onResultSent(Ljava/util/List;)V */
    public static void onResultSent$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1) self).val$resultWrapper;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) arg1).sendResult(o0);
                    return;
                case 2:
                    i0 = ((api.androidx.media.MediaBrowserServiceCompat$Result) self).getFlags();
                    i0 = i0 & 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1) self).this$1;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) o0).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1) self).val$options;
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat) o0).applyOptions(arg1, o1);
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.android.support.v4.media.MediaBrowserCompat$MediaItem.class);
                    o2 = api.android.os.Parcel.obtain();
                    i3 = 0;
                    o3 = null;
                    ((api.android.support.v4.media.MediaBrowserCompat$MediaItem) o1).writeToParcel(o2, i3);
                    ((api.java.util.List) o0).add(o2);
                    block = 5; continue;
                case 7:
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1) self).val$resultWrapper;
                    ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) arg1).sendResult(o0);
                    return;
            }
        }
    }
}
