package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi26 {
    /** Landroidx/media/MediaBrowserServiceCompat; */
    public Object this$0;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) self).this$0 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23) self).$init(arg1);
        return;
    }

    /** getBrowserRootHints()Landroid/os/Bundle; */
    public static Object getBrowserRootHints(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) self).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mCurConnection;
                    if (o1 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mConnectionFromFwk;
                    if (o1 != o0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mServiceFwk;
                    o0 = ((api.android.service.media.MediaBrowserService) o0).getBrowserRootHints();
                    return o0;
                case 3:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).rootHints;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    o0 = api.android.os.Bundle.$allocate();
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) self).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat) o1).mCurConnection;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).rootHints;
                    ((api.android.os.Bundle) o0).$init(o1);
                case 6:
                    return o0;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** notifyChildrenChangedForFramework(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChangedForFramework(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mServiceFwk;
                    ((api.android.service.media.MediaBrowserService) o0).notifyChildrenChanged(arg1, arg2);
                    block = 3; continue;
                case 2:
                    ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).$parent$notifyChildrenChangedForFramework(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.$allocate();
        o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) self).this$0;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26) o0).$init(self, o1);
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mServiceFwk = o0;
        ((api.android.service.media.MediaBrowserService) o0).onCreate();
        return;
    }

    /** onLoadChildren(Ljava/lang/String;Landroidx/media/MediaBrowserServiceCompat$ResultWrapper;Landroid/os/Bundle;)V */
    public static void onLoadChildren(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1) o0).$init(self, arg1, arg2, arg3);
        arg2 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) self).this$0;
        o1 = ((api.androidx.media.MediaBrowserServiceCompat) arg2).mConnectionFromFwk;
        ((api.androidx.media.MediaBrowserServiceCompat) arg2).mCurConnection = o1;
        ((api.androidx.media.MediaBrowserServiceCompat) arg2).onLoadChildren(arg1, o0, arg3);
        arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26) self).this$0;
        iA2 = 0;
        arg2 = null;
        ((api.androidx.media.MediaBrowserServiceCompat) arg1).mCurConnection = arg2;
        return;
    }
}
