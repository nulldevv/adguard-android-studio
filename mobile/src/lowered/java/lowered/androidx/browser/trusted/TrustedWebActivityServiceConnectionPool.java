package lowered.androidx.browser.trusted;

/** androidx.browser.trusted.TrustedWebActivityServiceConnectionPool */
public final class TrustedWebActivityServiceConnectionPool {
    public static final String TAG = "TWAConnectionPool";
    /** Ljava/util/Map; */
    public Object mConnections;
    /** Landroid/content/Context; */
    public Object mContext;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mConnections = o0;
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mContext = arg1;
        return;
    }

    /** a(Landroidx/browser/trusted/TrustedWebActivityServiceConnectionPool;Landroid/net/Uri;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) arg1).lambda$connect$0(arg2);
        return;
    }

    /** create(Landroid/content/Context;)Landroidx/browser/trusted/TrustedWebActivityServiceConnectionPool; */
    public static Object create(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool.$allocate();
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) o0).$init(arg1);
        return o0;
    }

    /** createServiceIntent(Landroid/content/Context;Landroid/net/Uri;Ljava/util/Set;Z)Landroid/content/Intent; */
    public static Object createServiceIntent(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == null) { block = 20; continue; }
                case 1:
                    i1 = ((api.java.util.Set) arg3).size();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    o1 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o1).$init();
                    ((api.android.content.Intent) o1).setData(arg2);
                    o2 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o1).setAction(o2);
                    o2 = ((api.android.content.Context) arg1).getPackageManager();
                    i3 = 0x10000;
                    o1 = ((api.android.content.pm.PackageManager) o2).queryIntentActivities(o1, i3);
                    o1 = ((api.java.util.List) o1).iterator();
                    o2 = o0;
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.android.content.pm.ResolveInfo.class);
                    o3 = ((api.android.content.pm.ResolveInfo) o3).activityInfo;
                    o3 = ((api.android.content.pm.ActivityInfo) o3).packageName;
                    o4 = ((api.java.util.Set) arg3).iterator();
                case 6:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 4; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.browser.trusted.Token.class);
                    o6 = ((api.android.content.Context) arg1).getPackageManager();
                    i5 = ((api.androidx.browser.trusted.Token) o5).matches(o3, o6);
                    if (i5 == 0) { block = 6; continue; }
                case 8:
                    o2 = o3;
                    block = 4; continue;
                case 9:
                    arg3 = "TWAConnectionPool";
                    if (o2 != null) { block = 13; continue; }
                case 10:
                    if (arg4 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA4 = "No TWA candidates for ";
                    ((api.java.lang.StringBuilder) arg1).append(oA4);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = " have been registered.";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.io.sentry.android.core.w0.f(arg3, arg1);
                case 12:
                    return o0;
                case 13:
                    o1 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o1).$init();
                    ((api.android.content.Intent) o1).setPackage(o2);
                    o3 = "android.support.customtabs.trusted.TRUSTED_WEB_ACTIVITY_SERVICE";
                    ((api.android.content.Intent) o1).setAction(o3);
                    arg1 = ((api.android.content.Context) arg1).getPackageManager();
                    i3 = 0x20000;
                    arg1 = ((api.android.content.pm.PackageManager) arg1).resolveService(o1, i3);
                    if (arg1 != null) { block = 17; continue; }
                case 14:
                    if (arg4 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Could not find TWAService for ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.io.sentry.android.core.w0.f(arg3, arg1);
                case 16:
                    return o0;
                case 17:
                    if (arg4 == 0) { block = 19; continue; }
                case 18:
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    o0 = "Found ";
                    ((api.java.lang.StringBuilder) oA4).append(o0);
                    o0 = ((api.android.content.pm.ResolveInfo) arg1).serviceInfo;
                    o0 = ((api.android.content.pm.ServiceInfo) o0).name;
                    ((api.java.lang.StringBuilder) oA4).append(o0);
                    o0 = " to handle request for ";
                    ((api.java.lang.StringBuilder) oA4).append(o0);
                    ((api.java.lang.StringBuilder) oA4).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA4).$toString();
                    api.android.util.Log.i(arg3, arg2);
                case 19:
                    arg2 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) arg2).$init();
                    arg3 = api.android.content.ComponentName.$allocate();
                    arg1 = ((api.android.content.pm.ResolveInfo) arg1).serviceInfo;
                    arg1 = ((api.android.content.pm.ServiceInfo) arg1).name;
                    ((api.android.content.ComponentName) arg3).$init$3(o2, arg1);
                    ((api.android.content.Intent) arg2).setComponent(arg3);
                    return arg2;
                case 20:
                    return o0;
            }
        }
    }

    /** lambda$connect$0(Landroid/net/Uri;)V */
    public static void lambda$connect$0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mConnections;
        ((api.java.util.Map) o0).remove(arg1);
        return;
    }

    /** connect(Landroid/net/Uri;Ljava/util/Set;Ljava/util/concurrent/Executor;)La6/a; */
    public static Object connect(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mConnections;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.browser.trusted.ConnectionHolder.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.browser.trusted.ConnectionHolder) o0).getServiceWrapper();
                    return arg1;
                case 2:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mContext;
                    i1 = 1;
                    arg2 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).createServiceIntent(o0, arg1, arg2, i1);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "No service exists for scope";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    arg1 = api.androidx.browser.trusted.FutureUtils.immediateFailedFuture(arg1);
                    return arg1;
                case 4:
                    o0 = api.androidx.browser.trusted.ConnectionHolder.$allocate();
                    o1 = api.androidx.browser.trusted.c.$allocate();
                    ((api.androidx.browser.trusted.c) o1).$init(self, arg1);
                    ((api.androidx.browser.trusted.ConnectionHolder) o0).$init(o1);
                    o1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mConnections;
                    ((api.java.util.Map) o1).put(arg1, o0);
                    arg1 = api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask.$allocate();
                    o1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mContext;
                    ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool$BindToServiceAsyncTask) arg1).$init(o1, arg2, o0);
                    iA2 = 0;
                    arg2 = null;
                    arg2 = new api.java.lang.Void[iA2];
                    ((api.android.os.AsyncTask) arg1).executeOnExecutor(arg3, arg2);
                    arg1 = ((api.androidx.browser.trusted.ConnectionHolder) o0).getServiceWrapper();
                    return arg1;
            }
        }
    }

    /** serviceExistsForScope(Landroid/net/Uri;Ljava/util/Set;)Z */
    public static int serviceExistsForScope(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mConnections;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mContext;
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).createServiceIntent(o0, arg1, arg2, i2);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = i2;
                case 5:
                    return i1;
            }
        }
    }

    /** unbindAllConnections()V */
    public static void unbindAllConnections(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mConnections;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.browser.trusted.ConnectionHolder.class);
                    o2 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mContext;
                    ((api.android.content.Context) o2).unbindService(o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnectionPool) self).mConnections;
                    ((api.java.util.Map) o0).clear();
                    return;
            }
        }
    }
}
