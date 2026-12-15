package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi21 {
    /** Landroid/os/Messenger; */
    public Object mMessenger;
    /** Ljava/util/List; */
    public Object mRootExtrasList;
    /** Landroid/service/media/MediaBrowserService; */
    public Object mServiceFwk;
    /** Landroidx/media/MediaBrowserServiceCompat; */
    public Object this$0;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mRootExtrasList = arg1;
        return;
    }

    /** getBrowserRootHints()Landroid/os/Bundle; */
    public static Object getBrowserRootHints(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mMessenger;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mCurConnection;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o0).rootHints;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = api.android.os.Bundle.$allocate();
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mCurConnection;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o0).rootHints;
                    ((api.android.os.Bundle) o1).$init(o0);
                case 6:
                    return o1;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods";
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
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mCurConnection;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o0).browserInfo;
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** notifyChildrenChanged(Landroidx/media/MediaSessionManager$RemoteUserInfo;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).notifyChildrenChangedForCompat(arg1, arg2, arg3);
        return;
    }

    /** notifyChildrenChanged(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChanged$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).notifyChildrenChangedForFramework(arg1, arg2);
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).notifyChildrenChangedForCompat(arg1, arg2);
        return;
    }

    /** notifyChildrenChangedForCompat(Landroidx/media/MediaSessionManager$RemoteUserInfo;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChangedForCompat(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mHandler;
        o1 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$4.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$4) o1).$init(self, arg1, arg2, arg3);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** notifyChildrenChangedForCompat(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChangedForCompat$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mHandler;
        o1 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3) o1).$init(self, arg1, arg2);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** notifyChildrenChangedForCompatOnHandler(Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChangedForCompatOnHandler(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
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
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
                    o1 = ((api.androidx.core.util.Pair) o1).second;
                    o1 = bridge.Runtime.cast(o1, api.android.os.Bundle.class);
                    ((api.androidx.media.MediaBrowserServiceCompat) o2).performLoadChildren(arg2, arg1, o1, arg3);
                    block = 2; continue;
                case 5:
                    return;
            }
        }
    }

    /** notifyChildrenChangedForFramework(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChangedForFramework(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mServiceFwk;
        ((api.android.service.media.MediaBrowserService) arg2).notifyChildrenChanged(arg1);
        return;
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mServiceFwk;
        arg1 = ((api.android.service.media.MediaBrowserService) o0).onBind(arg1);
        return arg1;
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$MediaBrowserServiceApi21.$allocate();
        o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$MediaBrowserServiceApi21) o0).$init(self, o1);
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mServiceFwk = o0;
        ((api.android.service.media.MediaBrowserService) o0).onCreate();
        return;
    }

    /** onGetRoot(Ljava/lang/String;ILandroid/os/Bundle;)Landroidx/media/MediaBrowserServiceCompat$BrowserRoot; */
    public static Object onGetRoot(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0, i8 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = -1;
                    if (arg3 == null) { block = 10; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    o3 = "extra_client_version";
                    i2 = ((api.android.os.BaseBundle) arg3).getInt(o3, i2);
                    if (i2 == 0) { block = 10; continue; }
                case 2:
                    ((api.android.os.Bundle) arg3).remove(o3);
                    o2 = api.android.os.Messenger.$allocate();
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat) o3).mHandler;
                    ((api.android.os.Messenger) o2).$init(o3);
                    ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mMessenger = o2;
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o3 = "extra_service_version";
                    i4 = 2;
                    ((api.android.os.BaseBundle) o2).putInt(o3, i4);
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mMessenger;
                    o3 = ((api.android.os.Messenger) o3).getBinder();
                    o4 = "extra_messenger";
                    api.androidx.core.app.BundleCompat.putBinder(o2, o4, o3);
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat) o3).mSession;
                    if (o3 == null) { block = 7; continue; }
                case 3:
                    o3 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) o3).d();
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    o3 = o0;
                    block = 6; continue;
                case 5:
                    o3 = ((api.android.os.IInterface) o3).asBinder();
                case 6:
                    o4 = "extra_session_binder";
                    api.androidx.core.app.BundleCompat.putBinder(o2, o4, o3);
                    block = 8; continue;
                case 7:
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mRootExtrasList;
                    ((api.java.util.List) o3).add(o2);
                case 8:
                    o3 = "extra_calling_pid";
                    i1 = ((api.android.os.BaseBundle) arg3).getInt(o3, i1);
                    ((api.android.os.Bundle) arg3).remove(o3);
                case 9:
                    i7 = i1;
                    block = 11; continue;
                case 10:
                    o2 = o0;
                    block = 9; continue;
                case 11:
                    o1 = api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord.$allocate();
                    o5 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
                    i10 = 0;
                    o10 = null;
                    o4 = o1;
                    o6 = arg1;
                    i8 = arg2;
                    o9 = arg3;
                    ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o4).$init(o5, o6, i7, i8, o9, o10);
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
                    ((api.androidx.media.MediaBrowserServiceCompat) o3).mCurConnection = o1;
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat) o3).onGetRoot(arg1, arg2, arg3);
                    oA2 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
                    ((api.androidx.media.MediaBrowserServiceCompat) oA2).mCurConnection = o0;
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    return o0;
                case 13:
                    arg3 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).mMessenger;
                    if (arg3 == null) { block = 15; continue; }
                case 14:
                    oA2 = ((api.androidx.media.MediaBrowserServiceCompat) oA2).mPendingConnections;
                    ((api.java.util.ArrayList) oA2).add(o1);
                case 15:
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$BrowserRoot) arg1).getExtras();
                    block = 19; continue;
                case 17:
                    oA2 = ((api.androidx.media.MediaBrowserServiceCompat$BrowserRoot) arg1).getExtras();
                    if (oA2 == null) { block = 19; continue; }
                case 18:
                    oA2 = ((api.androidx.media.MediaBrowserServiceCompat$BrowserRoot) arg1).getExtras();
                    ((api.android.os.Bundle) o2).putAll(oA2);
                case 19:
                    oA2 = api.androidx.media.MediaBrowserServiceCompat$BrowserRoot.$allocate();
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$BrowserRoot) arg1).getRootId();
                    ((api.androidx.media.MediaBrowserServiceCompat$BrowserRoot) oA2).$init(arg1, o2);
                    return oA2;
            }
        }
    }

    /** onLoadChildren(Ljava/lang/String;Landroidx/media/MediaBrowserServiceCompat$ResultWrapper;)V */
    public static void onLoadChildren(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$2) o0).$init(self, arg1, arg2);
        arg2 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
        o1 = ((api.androidx.media.MediaBrowserServiceCompat) arg2).mConnectionFromFwk;
        ((api.androidx.media.MediaBrowserServiceCompat) arg2).mCurConnection = o1;
        ((api.androidx.media.MediaBrowserServiceCompat) arg2).onLoadChildren(arg1, o0);
        arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
        iA2 = 0;
        arg2 = null;
        ((api.androidx.media.MediaBrowserServiceCompat) arg1).mCurConnection = arg2;
        return;
    }

    /** setSessionToken(Landroid/support/v4/media/session/MediaSessionCompat$Token;)V */
    public static void setSessionToken(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) self).this$0;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mHandler;
        o1 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1) o1).$init(self, arg1);
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) o0).postOrRun(o1);
        return;
    }
}
