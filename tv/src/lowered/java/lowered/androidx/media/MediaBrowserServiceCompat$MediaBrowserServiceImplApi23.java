package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23) */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi23 {
    /** Landroidx/media/MediaBrowserServiceCompat; */
    public Object this$0;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23) self).this$0 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).$init(arg1);
        return;
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23.$allocate();
        o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23) self).this$0;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23) o0).$init(self, o1);
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mServiceFwk = o0;
        ((api.android.service.media.MediaBrowserService) o0).onCreate();
        return;
    }

    /** onLoadItem(Ljava/lang/String;Landroidx/media/MediaBrowserServiceCompat$ResultWrapper;)V */
    public static void onLoadItem(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1) o0).$init(self, arg1, arg2);
        arg2 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23) self).this$0;
        o1 = ((api.androidx.media.MediaBrowserServiceCompat) arg2).mConnectionFromFwk;
        ((api.androidx.media.MediaBrowserServiceCompat) arg2).mCurConnection = o1;
        ((api.androidx.media.MediaBrowserServiceCompat) arg2).onLoadItem(arg1, o0);
        arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23) self).this$0;
        iA2 = 0;
        arg2 = null;
        ((api.androidx.media.MediaBrowserServiceCompat) arg1).mCurConnection = arg2;
        return;
    }
}
