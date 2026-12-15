package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$1) */
public final class MediaBrowserServiceCompat$1 {
    /** Landroidx/media/MediaBrowserServiceCompat; */
    public Object this$0;
    /** Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord; */
    public Object val$connection;
    /** Landroid/os/Bundle; */
    public Object val$notifyChildrenChangedOptions;
    public String val$parentId;
    /** Landroid/os/Bundle; */
    public Object val$subscribeOptions;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat;Ljava/lang/Object;Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$1) self).this$0 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$connection = arg3;
        ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$parentId = arg4;
        ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$subscribeOptions = arg5;
        ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$notifyChildrenChangedOptions = arg6;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) self).$init(arg2);
        return;
    }

    /** onResultSent(Ljava/lang/Object;)V */
    public static void onResultSent(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.androidx.media.MediaBrowserServiceCompat$1) self).onResultSent(arg1);
        return;
    }

    /** onResultSent(Ljava/util/List;)V */
    public static void onResultSent$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).this$0;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mConnections;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$connection;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).callbacks;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacks) o1).asBinder();
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(o1);
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$connection;
                    o2 = "MBServiceCompat";
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    iA1 = api.androidx.media.MediaBrowserServiceCompat.DEBUG;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Not sending onLoadChildren result for connection that has been disconnected. pkg=";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$connection;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o0).pkg;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = " id=";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$parentId;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.android.util.Log.d(o2, arg1);
                case 3:
                    return;
                case 4:
                    i0 = ((api.androidx.media.MediaBrowserServiceCompat$Result) self).getFlags();
                    i0 = i0 & 1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$subscribeOptions;
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat) o0).applyOptions(arg1, o1);
                case 6:
                    try {
                        o0 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$connection;
                        o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o0).callbacks;
                        o1 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$parentId;
                        o3 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$subscribeOptions;
                        o4 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$notifyChildrenChangedOptions;
                        ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacks) o0).onLoadChildren(o1, arg1, o3, o4);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Calling onLoadChildren() failed for id=";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$parentId;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = " package=";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$1) self).val$connection;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o0).pkg;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o2, arg1);
                case 9:
                    return;
            }
        }
    }
}
