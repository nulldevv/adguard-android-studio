package lowered.androidx.media;

/** androidx.media.MediaBrowserServiceCompat$4 */
public final class MediaBrowserServiceCompat$4 {
    /** Landroidx/media/MediaBrowserServiceCompat; */
    public Object this$0;
    /** Landroid/support/v4/os/ResultReceiver; */
    public Object val$receiver;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat;Ljava/lang/Object;Landroid/support/v4/os/ResultReceiver;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$4) self).this$0 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$4) self).val$receiver = arg3;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) self).$init(arg2);
        return;
    }

    /** onErrorSent(Landroid/os/Bundle;)V */
    public static void onErrorSent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$4) self).val$receiver;
        i1 = -1;
        ((api.android.support.v4.os.ResultReceiver) o0).b(i1, arg1);
        return;
    }

    /** onProgressUpdateSent(Landroid/os/Bundle;)V */
    public static void onProgressUpdateSent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$4) self).val$receiver;
        i1 = 1;
        ((api.android.support.v4.os.ResultReceiver) o0).b(i1, arg1);
        return;
    }

    /** onResultSent(Landroid/os/Bundle;)V */
    public static void onResultSent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$4) self).val$receiver;
        i1 = 0;
        o1 = null;
        ((api.android.support.v4.os.ResultReceiver) o0).b(i1, arg1);
        return;
    }

    /** onResultSent(Ljava/lang/Object;)V */
    public static void onResultSent$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
        ((api.androidx.media.MediaBrowserServiceCompat$4) self).onResultSent(arg1);
        return;
    }
}
