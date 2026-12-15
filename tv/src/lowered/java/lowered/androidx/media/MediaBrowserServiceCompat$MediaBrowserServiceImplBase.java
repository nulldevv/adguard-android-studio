package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplBase {
    /** Landroid/os/Messenger; */
    public Object mMessenger;
    /** Landroidx/media/MediaBrowserServiceCompat; */
    public Object this$0;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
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
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) self).this$0;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mCurConnection;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o0).rootHints;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    block = 4; continue;
                case 3:
                    o0 = api.android.os.Bundle.$allocate();
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) self).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat) o1).mCurConnection;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).rootHints;
                    ((api.android.os.Bundle) o0).$init(o1);
                case 4:
                    return o0;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getCurrentBrowserInfo()Landroidx/media/MediaSessionManager$RemoteUserInfo; */
    public static Object getCurrentBrowserInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) self).this$0;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mCurConnection;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o0).browserInfo;
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** notifyChildrenChanged(Landroidx/media/MediaSessionManager$RemoteUserInfo;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) self).this$0;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mHandler;
        o1 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3) o1).$init(self, arg1, arg2, arg3);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** notifyChildrenChanged(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChanged$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) self).this$0;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mHandler;
        o1 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$2.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$2) o1).$init(self, arg1, arg2);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** notifyChildrenChangedOnHandler(Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChangedOnHandler(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) arg1).subscriptions;
                    o0 = ((api.java.util.HashMap) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.java.util.List) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Pair.class);
                    o2 = ((api.androidx.core.util.Pair) o1).second;
                    o2 = bridge.Runtime.cast(o2, api.android.os.Bundle.class);
                    i2 = api.androidx.media.MediaBrowserCompatUtils.hasDuplicatedItems(arg3, o2);
                    if (i2 == 0) { block = 2; continue; }
                case 4:
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) self).this$0;
                    o1 = ((api.androidx.core.util.Pair) o1).second;
                    o1 = bridge.Runtime.cast(o1, api.android.os.Bundle.class);
                    ((api.androidx.media.MediaBrowserServiceCompat) o2).performLoadChildren(arg2, arg1, o1, arg3);
                    block = 2; continue;
                case 5:
                    return;
            }
        }
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android.media.browse.MediaBrowserService";
                    arg1 = ((api.android.content.Intent) arg1).getAction();
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) self).mMessenger;
                    arg1 = ((api.android.os.Messenger) arg1).getBinder();
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.os.Messenger.$allocate();
        o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) self).this$0;
        o1 = ((api.androidx.media.MediaBrowserServiceCompat) o1).mHandler;
        ((api.android.os.Messenger) o0).$init(o1);
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) self).mMessenger = o0;
        return;
    }

    /** setSessionToken(Landroid/support/v4/media/session/MediaSessionCompat$Token;)V */
    public static void setSessionToken(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) self).this$0;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mHandler;
        o1 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$1.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$1) o1).$init(self, arg1);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }
}
