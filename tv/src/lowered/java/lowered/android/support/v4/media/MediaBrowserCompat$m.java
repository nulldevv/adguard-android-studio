package lowered.android.support.v4.media;

/** android.support.v4.media.MediaBrowserCompat$m */
public final class MediaBrowserCompat$m {
    /** Landroid/media/browse/MediaBrowser$SubscriptionCallback; */
    public Object a;
    /** Landroid/os/IBinder; */
    public Object b;
    /** Ljava/lang/ref/WeakReference; */
    public Object c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.os.Binder.$allocate();
        ((api.android.os.Binder) o0).$init();
        ((api.android.support.v4.media.MediaBrowserCompat$m) self).b = o0;
        o0 = api.android.support.v4.media.MediaBrowserCompat$m$b.$allocate();
        ((api.android.support.v4.media.MediaBrowserCompat$m$b) o0).$init(self);
        ((api.android.support.v4.media.MediaBrowserCompat$m) self).a = o0;
        return;
    }

    /** a(Ljava/lang/String;Ljava/util/List;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** b(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        return;
    }

    /** c(Ljava/lang/String;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        return;
    }

    /** d(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }
}
