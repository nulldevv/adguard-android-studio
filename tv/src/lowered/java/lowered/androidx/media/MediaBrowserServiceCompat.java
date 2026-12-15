package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat) */
public abstract class MediaBrowserServiceCompat {
    public static final boolean DEBUG = false;
    public static final float EPSILON = 0x1.4f8b580000000p-17f;
    public static final String KEY_MEDIA_ITEM = "media_item";
    public static final String KEY_SEARCH_RESULTS = "search_results";
    public static final int RESULT_ERROR = -1;
    public static final int RESULT_FLAG_ON_LOAD_ITEM_NOT_IMPLEMENTED = 2;
    public static final int RESULT_FLAG_ON_SEARCH_NOT_IMPLEMENTED = 4;
    public static final int RESULT_FLAG_OPTION_NOT_HANDLED = 1;
    public static final int RESULT_OK = 0;
    public static final int RESULT_PROGRESS_UPDATE = 1;
    public static final String SERVICE_INTERFACE = "android.media.browse.MediaBrowserService";
    public static final String TAG = "MBServiceCompat";
    /** Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord; */
    public Object mConnectionFromFwk;
    /** Landroidx/collection/ArrayMap; */
    public Object mConnections;
    /** Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord; */
    public Object mCurConnection;
    /** Landroidx/media/MediaBrowserServiceCompat$ServiceHandler; */
    public Object mHandler;
    /** Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImpl; */
    public Object mImpl;
    /** Ljava/util/ArrayList; */
    public Object mPendingConnections;
    /** Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public Object mSession;

    /** onGetRoot(Ljava/lang/String;ILandroid/os/Bundle;)Landroidx/media/MediaBrowserServiceCompat$BrowserRoot; */
    public abstract Object onGetRoot(String arg1, int arg2, Object arg3);

    /** onLoadChildren(Ljava/lang/String;Landroidx/media/MediaBrowserServiceCompat$Result;)V */
    public abstract void onLoadChildren$(String arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "MBServiceCompat";
        i1 = 3;
        i0 = api.android.util.Log.isLoggable(o0, i1);
        api.androidx.media.MediaBrowserServiceCompat.DEBUG = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        ((api.android.app.Service) self).$init();
        o7 = api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord.$allocate();
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o2 = "android.media.session.MediaController";
        i3 = -1;
        i4 = -1;
        o0 = o7;
        o1 = self;
        ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o0).$init(o1, o2, i3, i4, o5, o6);
        ((api.androidx.media.MediaBrowserServiceCompat) self).mConnectionFromFwk = o7;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.media.MediaBrowserServiceCompat) self).mPendingConnections = o0;
        o0 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o0).$init();
        ((api.androidx.media.MediaBrowserServiceCompat) self).mConnections = o0;
        o0 = api.androidx.media.MediaBrowserServiceCompat$ServiceHandler.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) o0).$init(self);
        ((api.androidx.media.MediaBrowserServiceCompat) self).mHandler = o0;
        return;
    }

    /** addSubscription(Ljava/lang/String;Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord;Landroid/os/IBinder;Landroid/os/Bundle;)V */
    public static void addSubscription(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) arg2).subscriptions;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 2:
                    o1 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.util.Pair.class);
                    o3 = ((api.androidx.core.util.Pair) o2).first;
                    if (arg3 != o3) { block = 3; continue; }
                case 5:
                    o2 = ((api.androidx.core.util.Pair) o2).second;
                    o2 = bridge.Runtime.cast(o2, api.android.os.Bundle.class);
                    i2 = api.androidx.media.MediaBrowserCompatUtils.areSameOptions(arg4, o2);
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    return;
                case 7:
                    o1 = api.androidx.core.util.Pair.$allocate();
                    ((api.androidx.core.util.Pair) o1).$init(arg3, arg4);
                    ((api.java.util.List) o0).add(o1);
                    arg3 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) arg2).subscriptions;
                    ((api.java.util.HashMap) arg3).put(arg1, o0);
                    iA3 = 0;
                    arg3 = null;
                    ((api.androidx.media.MediaBrowserServiceCompat) self).performLoadChildren(arg1, arg2, arg4, arg3);
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg2;
                    ((api.androidx.media.MediaBrowserServiceCompat) self).onSubscribe(arg1, arg4);
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg3;
                    return;
            }
        }
    }

    /** applyOptions(Ljava/util/List;Landroid/os/Bundle;)Ljava/util/List; */
    public static Object applyOptions(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = "android.media.browse.extra.PAGE";
                    i1 = -1;
                    i0 = ((api.android.os.BaseBundle) arg2).getInt(o0, i1);
                    o2 = "android.media.browse.extra.PAGE_SIZE";
                    iA2 = ((api.android.os.BaseBundle) arg2).getInt(o2, i1);
                    if (i0 != i1) { block = 5; continue; }
                case 3:
                    if (iA2 != i1) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    i1 = iA2 * i0;
                    i2 = i1 + iA2;
                    if (i0 < 0) { block = 12; continue; }
                case 6:
                    i0 = 1;
                    if (iA2 < i0) { block = 12; continue; }
                case 7:
                    iA2 = ((api.java.util.List) arg1).size();
                    if (i1 < iA2) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    iA2 = ((api.java.util.List) arg1).size();
                    if (i2 <= iA2) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.util.List) arg1).size();
                case 11:
                    arg1 = ((api.java.util.List) arg1).subList(i1, i2);
                    return arg1;
                case 12:
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
            }
        }
    }

    /** attachToBaseContext(Landroid/content/Context;)V */
    public static void attachToBaseContext(Object self, Object arg1) throws Throwable {
        ((api.android.content.ContextWrapper) self).attachBaseContext(arg1);
        return;
    }

    /** dump(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void dump(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        return;
    }

    /** getBrowserRootHints()Landroid/os/Bundle; */
    public static Object getBrowserRootHints(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat) self).mImpl;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl) o0).getBrowserRootHints();
        return o0;
    }

    /** getCurrentBrowserInfo()Landroidx/media/MediaSessionManager$RemoteUserInfo; */
    public static Object getCurrentBrowserInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat) self).mImpl;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl) o0).getCurrentBrowserInfo();
        return o0;
    }

    /** getSessionToken()Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public static Object getSessionToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat) self).mSession;
        return o0;
    }

    /** isValidPackage(Ljava/lang/String;I)Z */
    public static int isValidPackage(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.android.content.Context) self).getPackageManager();
                    oA2 = ((api.android.content.pm.PackageManager) o1).getPackagesForUid(arg2);
                    i1 = java.lang.reflect.Array.getLength(oA2);
                    i2 = i0;
                case 3:
                    if (i2 >= i1) { block = 7; continue; }
                case 4:
                    o3 = ((Object[]) oA2)[i2];
                    i3 = ((api.java.lang.String) o3).$equals(arg1);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    return i0;
            }
        }
    }

    /** notifyChildrenChanged(Landroidx/media/MediaSessionManager$RemoteUserInfo;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) self).mImpl;
                    ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl) o0).notifyChildrenChanged(arg1, arg2, arg3);
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "options cannot be null in notifyChildrenChanged";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "parentId cannot be null in notifyChildrenChanged";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "remoteUserInfo cannot be null in notifyChildrenChanged";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** notifyChildrenChanged(Ljava/lang/String;)V */
    public static void notifyChildrenChanged$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) self).mImpl;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl) o0).notifyChildrenChanged(arg1, o1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "parentId cannot be null in notifyChildrenChanged";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** notifyChildrenChanged(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void notifyChildrenChanged$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) self).mImpl;
                    ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl) o0).notifyChildrenChanged(arg1, arg2);
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "options cannot be null in notifyChildrenChanged";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "parentId cannot be null in notifyChildrenChanged";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat) self).mImpl;
        arg1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl) o0).onBind(arg1);
        return arg1;
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.app.Service) self).$parent$onCreate();
        o0 = api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi28.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi28) o0).$init(self);
        ((api.androidx.media.MediaBrowserServiceCompat) self).mImpl = o0;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl) o0).onCreate();
        return;
    }

    /** onCustomAction(Ljava/lang/String;Landroid/os/Bundle;Landroidx/media/MediaBrowserServiceCompat$Result;)V */
    public static void onCustomAction(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) arg3).sendError(arg1);
        return;
    }

    /** onLoadChildren(Ljava/lang/String;Landroidx/media/MediaBrowserServiceCompat$Result;Landroid/os/Bundle;)V */
    public static void onLoadChildren(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA3 = 0;
        iA3 = 1;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) arg2).setFlags(iA3);
        ((api.androidx.media.MediaBrowserServiceCompat) self).onLoadChildren(arg1, arg2);
        return;
    }

    /** onLoadItem(Ljava/lang/String;Landroidx/media/MediaBrowserServiceCompat$Result;)V */
    public static void onLoadItem(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 2;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) arg2).setFlags(iA1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) arg2).sendResult(arg1);
        return;
    }

    /** onSearch(Ljava/lang/String;Landroid/os/Bundle;Landroidx/media/MediaBrowserServiceCompat$Result;)V */
    public static void onSearch(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 4;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) arg3).setFlags(iA1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.media.MediaBrowserServiceCompat$Result) arg3).sendResult(arg1);
        return;
    }

    /** onSubscribe(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onSubscribe(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** onUnsubscribe(Ljava/lang/String;)V */
    public static void onUnsubscribe(Object self, Object arg1) throws Throwable {
        return;
    }

    /** performCustomAction(Ljava/lang/String;Landroid/os/Bundle;Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord;Landroid/support/v4/os/ResultReceiver;)V */
    public static void performCustomAction(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.media.MediaBrowserServiceCompat$4.$allocate();
                    ((api.androidx.media.MediaBrowserServiceCompat$4) o0).$init(self, arg1, arg4);
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg3;
                    ((api.androidx.media.MediaBrowserServiceCompat) self).onCustomAction(arg1, arg2, o0);
                    iA3 = 0;
                    arg3 = null;
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg3;
                    iA3 = ((api.androidx.media.MediaBrowserServiceCompat$Result) o0).isDone();
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg3 = api.java.lang.IllegalStateException.$allocate();
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    o0 = "onCustomAction must call detach() or sendResult() or sendError() before returning for action=";
                    ((api.java.lang.StringBuilder) arg4).append(o0);
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    arg1 = " extras=";
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    ((api.java.lang.StringBuilder) arg4).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.java.lang.IllegalStateException) arg3).$init(arg1);
                    throw (Throwable) arg3;
            }
        }
    }

    /** performLoadChildren(Ljava/lang/String;Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord;Landroid/os/Bundle;Landroid/os/Bundle;)V */
    public static void performLoadChildren(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = api.androidx.media.MediaBrowserServiceCompat$1.$allocate();
                    o0 = o7;
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg1;
                    o5 = arg3;
                    o6 = arg4;
                    ((api.androidx.media.MediaBrowserServiceCompat$1) o0).$init(o1, o2, o3, o4, o5, o6);
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg2;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.media.MediaBrowserServiceCompat) self).onLoadChildren(arg1, o7);
                    block = 3; continue;
                case 2:
                    ((api.androidx.media.MediaBrowserServiceCompat) self).onLoadChildren(arg1, o7, arg3);
                case 3:
                    iA3 = 0;
                    arg3 = null;
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg3;
                    iA3 = ((api.androidx.media.MediaBrowserServiceCompat$Result) o7).isDone();
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg3 = api.java.lang.IllegalStateException.$allocate();
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    o0 = "onLoadChildren must call detach() or sendResult() before returning for package=";
                    ((api.java.lang.StringBuilder) arg4).append(o0);
                    arg2 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) arg2).pkg;
                    ((api.java.lang.StringBuilder) arg4).append(arg2);
                    arg2 = " id=";
                    ((api.java.lang.StringBuilder) arg4).append(arg2);
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.java.lang.IllegalStateException) arg3).$init(arg1);
                    throw (Throwable) arg3;
            }
        }
    }

    /** performLoadItem(Ljava/lang/String;Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord;Landroid/support/v4/os/ResultReceiver;)V */
    public static void performLoadItem(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.media.MediaBrowserServiceCompat$2.$allocate();
                    ((api.androidx.media.MediaBrowserServiceCompat$2) o0).$init(self, arg1, arg3);
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg2;
                    ((api.androidx.media.MediaBrowserServiceCompat) self).onLoadItem(arg1, o0);
                    iA2 = 0;
                    arg2 = null;
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg2;
                    iA2 = ((api.androidx.media.MediaBrowserServiceCompat$Result) o0).isDone();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "onLoadItem must call detach() or sendResult() before returning for id=";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** performSearch(Ljava/lang/String;Landroid/os/Bundle;Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord;Landroid/support/v4/os/ResultReceiver;)V */
    public static void performSearch(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.media.MediaBrowserServiceCompat$3.$allocate();
                    ((api.androidx.media.MediaBrowserServiceCompat$3) o0).$init(self, arg1, arg4);
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg3;
                    ((api.androidx.media.MediaBrowserServiceCompat) self).onSearch(arg1, arg2, o0);
                    iA2 = 0;
                    arg2 = null;
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg2;
                    iA2 = ((api.androidx.media.MediaBrowserServiceCompat$Result) o0).isDone();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "onSearch must call detach() or sendResult() before returning for query=";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** removeSubscription(Ljava/lang/String;Landroidx/media/MediaBrowserServiceCompat$ConnectionRecord;Landroid/os/IBinder;)Z */
    public static int removeSubscription(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg3 != null) { block = 6; continue; }
                case 1:
                    try {
                        arg3 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) arg2).subscriptions;
                        arg3 = ((api.java.util.HashMap) arg3).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    i0 = i1;
                case 4:
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg2;
                    ((api.androidx.media.MediaBrowserServiceCompat) self).onUnsubscribe(arg1);
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = o2;
                    return i0;
                case 5:
                    arg3 = caughtError;
                    block = 14; continue;
                case 6:
                    try {
                        o3 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) arg2).subscriptions;
                        o3 = ((api.java.util.HashMap) o3).get(arg1);
                        o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                        if (o3 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.java.util.List) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        i5 = ((api.java.util.Iterator) o4).hasNext();
                        if (i5 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o5 = ((api.java.util.Iterator) o4).next();
                        o5 = bridge.Runtime.cast(o5, api.androidx.core.util.Pair.class);
                        o5 = ((api.androidx.core.util.Pair) o5).first;
                        if (arg3 != o5) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        ((api.java.util.Iterator) o4).remove();
                        i0 = i1;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        iA3 = ((api.java.util.List) o3).size();
                        if (iA3 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        arg3 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) arg2).subscriptions;
                        ((api.java.util.HashMap) arg3).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    block = 4; continue;
                case 14:
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = arg2;
                    ((api.androidx.media.MediaBrowserServiceCompat) self).onUnsubscribe(arg1);
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mCurConnection = o2;
                    throw (Throwable) arg3;
            }
        }
    }

    /** setSessionToken(Landroid/support/v4/media/session/MediaSessionCompat$Token;)V */
    public static void setSessionToken(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) self).mSession;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    ((api.androidx.media.MediaBrowserServiceCompat) self).mSession = arg1;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) self).mImpl;
                    ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl) o0).setSessionToken(arg1);
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "The session token has already been set";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Session token may not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
