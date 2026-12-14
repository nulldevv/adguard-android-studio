package lowered.android.support.v4.media;

/** android.support.v4.media.MediaBrowserCompat */
public final class MediaBrowserCompat {
    public static boolean b;
    /** Landroid/support/v4/media/MediaBrowserCompat$e; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "MediaBrowserCompat";
        i1 = 3;
        i0 = api.android.util.Log.isLoggable(o0, i1);
        api.android.support.v4.media.MediaBrowserCompat.b = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/content/ComponentName;Landroid/support/v4/media/MediaBrowserCompat$b;Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.support.v4.media.MediaBrowserCompat$h.$allocate();
        ((api.android.support.v4.media.MediaBrowserCompat$h) o0).$init(arg1, arg2, arg3, arg4);
        ((api.android.support.v4.media.MediaBrowserCompat) self).a = o0;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "MediaBrowserCompat";
        o1 = "Connecting to a MediaBrowserService.";
        api.android.util.Log.d(o0, o1);
        o0 = ((api.android.support.v4.media.MediaBrowserCompat) self).a;
        ((api.android.support.v4.media.MediaBrowserCompat$e) o0).f();
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.MediaBrowserCompat) self).a;
        ((api.android.support.v4.media.MediaBrowserCompat$e) o0).e();
        return;
    }

    /** c()Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.MediaBrowserCompat) self).a;
        o0 = ((api.android.support.v4.media.MediaBrowserCompat$e) o0).a();
        return o0;
    }
}
