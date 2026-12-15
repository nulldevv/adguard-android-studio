package lowered.androidx.core.app;

/** NotificationManagerCompat.java (androidx.core.app.NotificationManagerCompat$SideChannelManager) */
public final class NotificationManagerCompat$SideChannelManager {
    public static final int MSG_QUEUE_TASK = 0;
    public static final int MSG_RETRY_LISTENER_QUEUE = 3;
    public static final int MSG_SERVICE_CONNECTED = 1;
    public static final int MSG_SERVICE_DISCONNECTED = 2;
    /** Ljava/util/Set; */
    public Object mCachedEnabledPackages;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/os/Handler; */
    public Object mHandler;
    /** Landroid/os/HandlerThread; */
    public Object mHandlerThread;
    /** Ljava/util/Map; */
    public Object mRecordMap;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mRecordMap = o0;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mCachedEnabledPackages = o0;
        ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mContext = arg1;
        arg1 = api.android.os.HandlerThread.$allocate();
        o0 = "NotificationManagerCompat";
        ((api.android.os.HandlerThread) arg1).$init(o0);
        ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mHandlerThread = arg1;
        ((api.java.lang.Thread) arg1).start();
        o0 = api.android.os.Handler.$allocate();
        arg1 = ((api.android.os.HandlerThread) arg1).getLooper();
        ((api.android.os.Handler) o0).$init(arg1, self);
        ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mHandler = o0;
        return;
    }

    /** ensureServiceBound(Landroidx/core/app/NotificationManagerCompat$SideChannelManager$ListenerRecord;)Z */
    public static int ensureServiceBound(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).bound;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";
                    ((api.android.content.Intent) o0).$init(o1);
                    o1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).componentName;
                    o0 = ((api.android.content.Intent) o0).setComponent(o1);
                    o1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mContext;
                    i2 = 33;
                    i0 = ((api.android.content.Context) o1).bindService(o0, self, i2);
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).bound = i0;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).retryCount = i0;
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unable to bind to listener ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).componentName;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "NotifManCompat";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, o0);
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mContext;
                    ((api.android.content.Context) o0).unbindService(self);
                case 5:
                    iA1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).bound;
                    return iA1;
            }
        }
    }

    /** ensureServiceUnbound(Landroidx/core/app/NotificationManagerCompat$SideChannelManager$ListenerRecord;)V */
    public static void ensureServiceUnbound(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).bound;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mContext;
                    ((api.android.content.Context) o0).unbindService(self);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).bound = i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).service = o0;
                    return;
            }
        }
    }

    /** handleQueueTask(Landroidx/core/app/NotificationManagerCompat$Task;)V */
    public static void handleQueueTask(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).updateListenerMap();
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mRecordMap;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord.class);
                    o2 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) o1).taskQueue;
                    ((api.java.util.ArrayDeque) o2).add(arg1);
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).processListenerQueue(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** handleRetryListenerQueue(Landroid/content/ComponentName;)V */
    public static void handleRetryListenerQueue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mRecordMap;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).processListenerQueue(arg1);
                case 2:
                    return;
            }
        }
    }

    /** handleServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V */
    public static void handleServiceConnected(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mRecordMap;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.android.support.v4.app.INotificationSideChannel$a.asInterface(arg2);
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).service = arg2;
                    iA2 = 0;
                    arg2 = null;
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).retryCount = iA2;
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).processListenerQueue(arg1);
                case 2:
                    return;
            }
        }
    }

    /** handleServiceDisconnected(Landroid/content/ComponentName;)V */
    public static void handleServiceDisconnected(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mRecordMap;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).ensureServiceUnbound(arg1);
                case 2:
                    return;
            }
        }
    }

    /** processListenerQueue(Landroidx/core/app/NotificationManagerCompat$SideChannelManager$ListenerRecord;)V */
    public static void processListenerQueue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "NotifManCompat";
                    i1 = 3;
                    i2 = api.android.util.Log.isLoggable(o0, i1);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Processing component ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).componentName;
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o3 = ", ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).taskQueue;
                    i3 = ((api.java.util.ArrayDeque) o3).size();
                    ((api.java.lang.StringBuilder) o2).append(i3);
                    o3 = " queued tasks";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.android.util.Log.d(o0, o2);
                case 2:
                    o2 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).taskQueue;
                    i2 = ((api.java.util.ArrayDeque) o2).isEmpty();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i2 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).ensureServiceBound(arg1);
                    if (i2 == 0) { block = 20; continue; }
                case 5:
                    o2 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).service;
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    block = 20; continue;
                case 7:
                    o2 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).taskQueue;
                    o2 = ((api.java.util.ArrayDeque) o2).peek();
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.app.NotificationManagerCompat$Task.class);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    block = 17; continue;
                case 9:
                    try {
                        i3 = api.android.util.Log.isLoggable(o0, i1);
                        if (i3 == 0) { block = 12; continue; }
                    } catch (caught.api.android.os.DeadObjectException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Sending task ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        api.android.util.Log.d(o0, o3);
                        block = 12; continue;
                    } catch (caught.api.android.os.DeadObjectException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o1 = caughtError;
                        block = 14; continue;
                    } catch (caught.api.android.os.DeadObjectException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        o3 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).service;
                        ((api.androidx.core.app.NotificationManagerCompat$Task) o2).send(o3);
                        o2 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).taskQueue;
                        ((api.java.util.ArrayDeque) o2).remove();
                    } catch (caught.api.android.os.DeadObjectException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    block = 7; continue;
                case 14:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "RemoteException communicating with ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).componentName;
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o0, o2, o1);
                    block = 17; continue;
                case 15:
                    i1 = api.android.util.Log.isLoggable(o0, i1);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Remote service has died: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).componentName;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.d(o0, o1);
                case 17:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).taskQueue;
                    i0 = ((api.java.util.ArrayDeque) o0).isEmpty();
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).scheduleListenerRetry(arg1);
                case 19:
                    return;
                case 20:
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).scheduleListenerRetry(arg1);
                    return;
            }
        }
    }

    /** scheduleListenerRetry(Landroidx/core/app/NotificationManagerCompat$SideChannelManager$ListenerRecord;)V */
    public static void scheduleListenerRetry(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mHandler;
                    o1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).componentName;
                    i2 = 3;
                    i0 = ((api.android.os.Handler) o0).hasMessages(i2, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).retryCount;
                    i1 = i0 + 1;
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).retryCount = i1;
                    i3 = 6;
                    o4 = "NotifManCompat";
                    if (i1 <= i3) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Giving up on delivering ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).taskQueue;
                    i1 = ((api.java.util.ArrayDeque) o1).size();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " tasks to ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).componentName;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " after ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).retryCount;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " retries";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o4, o0);
                    arg1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).taskQueue;
                    ((api.java.util.ArrayDeque) arg1).clear();
                    return;
                case 4:
                    i1 = 1;
                    i0 = i1 << i0;
                    i0 = i0 * 1000;
                    i1 = api.android.util.Log.isLoggable(o4, i2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Scheduling retry for ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o3 = " ms";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.d(o4, o1);
                case 6:
                    o1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mHandler;
                    arg1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) arg1).componentName;
                    arg1 = ((api.android.os.Handler) o1).obtainMessage(i2, arg1);
                    o1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mHandler;
                    l2 = (long) i0;
                    ((api.android.os.Handler) o1).sendMessageDelayed(arg1, l2);
                    return;
            }
        }
    }

    /** updateListenerMap()V */
    public static void updateListenerMap(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mContext;
                    o0 = api.androidx.core.app.NotificationManagerCompat.getEnabledListenerPackages(o0);
                    o1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mCachedEnabledPackages;
                    i1 = ((api.java.util.Set) o0).$equals(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mCachedEnabledPackages = o0;
                    o1 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mContext;
                    o1 = ((api.android.content.Context) o1).getPackageManager();
                    o2 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o2).$init();
                    o3 = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";
                    o2 = ((api.android.content.Intent) o2).setAction(o3);
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.android.content.pm.PackageManager) o1).queryIntentServices(o2, i3);
                    o2 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o2).$init();
                    o1 = ((api.java.util.List) o1).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    o4 = "NotifManCompat";
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.android.content.pm.ResolveInfo.class);
                    o5 = ((api.android.content.pm.ResolveInfo) o3).serviceInfo;
                    o5 = ((api.android.content.pm.ServiceInfo) o5).packageName;
                    i5 = ((api.java.util.Set) o0).contains(o5);
                    if (i5 != 0) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    o5 = api.android.content.ComponentName.$allocate();
                    o6 = ((api.android.content.pm.ResolveInfo) o3).serviceInfo;
                    o7 = ((api.android.content.pm.ServiceInfo) o6).packageName;
                    o6 = ((api.android.content.pm.ServiceInfo) o6).name;
                    ((api.android.content.ComponentName) o5).$init$3(o7, o6);
                    o3 = ((api.android.content.pm.ResolveInfo) o3).serviceInfo;
                    o3 = ((api.android.content.pm.ServiceInfo) o3).permission;
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o6 = "Permission present on component ";
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append$2(o5);
                    o5 = ", not adding listener record.";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o4, o3);
                    block = 3; continue;
                case 8:
                    ((api.java.util.Set) o2).add(o5);
                    block = 3; continue;
                case 9:
                    o0 = ((api.java.util.Set) o2).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 3;
                    if (i1 == 0) { block = 15; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.content.ComponentName.class);
                    o5 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mRecordMap;
                    i5 = ((api.java.util.Map) o5).containsKey(o1);
                    if (i5 != 0) { block = 10; continue; }
                case 12:
                    i3 = api.android.util.Log.isLoggable(o4, i3);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "Adding listener record for ";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.android.util.Log.d(o4, o3);
                case 14:
                    o3 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mRecordMap;
                    o5 = api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord.$allocate();
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord) o5).$init(o1);
                    ((api.java.util.Map) o3).put(o1, o5);
                    block = 10; continue;
                case 15:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mRecordMap;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 16:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 21; continue; }
                case 17:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o1).getKey();
                    i5 = ((api.java.util.Set) o2).contains(o5);
                    if (i5 != 0) { block = 16; continue; }
                case 18:
                    i5 = api.android.util.Log.isLoggable(o4, i3);
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Removing listener record for ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = ((api.java.util.Map$Entry) o1).getKey();
                    ((api.java.lang.StringBuilder) o5).append$2(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.android.util.Log.d(o4, o5);
                case 20:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.NotificationManagerCompat$SideChannelManager$ListenerRecord.class);
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).ensureServiceUnbound(o1);
                    ((api.java.util.Iterator) o0).remove();
                    block = 16; continue;
                case 21:
                    return;
            }
        }
    }

    /** handleMessage(Landroid/os/Message;)Z */
    public static int handleMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.os.Message) arg1).what;
                    i1 = 1;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i2 = 2;
                    if (i0 == i2) { block = 6; continue; }
                case 3:
                    i2 = 3;
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 5:
                    arg1 = ((api.android.os.Message) arg1).obj;
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ComponentName.class);
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).handleRetryListenerQueue(arg1);
                    return i1;
                case 6:
                    arg1 = ((api.android.os.Message) arg1).obj;
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ComponentName.class);
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).handleServiceDisconnected(arg1);
                    return i1;
                case 7:
                    arg1 = ((api.android.os.Message) arg1).obj;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.app.NotificationManagerCompat$ServiceConnectedEvent.class);
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$ServiceConnectedEvent) arg1).componentName;
                    arg1 = ((api.androidx.core.app.NotificationManagerCompat$ServiceConnectedEvent) arg1).iBinder;
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).handleServiceConnected(o0, arg1);
                    return i1;
                case 8:
                    arg1 = ((api.android.os.Message) arg1).obj;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.app.NotificationManagerCompat$Task.class);
                    ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).handleQueueTask(arg1);
                    return i1;
            }
        }
    }

    /** onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V */
    public static void onServiceConnected(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o1 = "NotifManCompat";
                    i0 = api.android.util.Log.isLoggable(o1, i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Connected to service ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mHandler;
                    o1 = api.androidx.core.app.NotificationManagerCompat$ServiceConnectedEvent.$allocate();
                    ((api.androidx.core.app.NotificationManagerCompat$ServiceConnectedEvent) o1).$init(arg1, arg2);
                    iA1 = 1;
                    arg1 = ((api.android.os.Handler) o0).obtainMessage(iA1, o1);
                    ((api.android.os.Message) arg1).sendToTarget();
                    return;
            }
        }
    }

    /** onServiceDisconnected(Landroid/content/ComponentName;)V */
    public static void onServiceDisconnected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o1 = "NotifManCompat";
                    i0 = api.android.util.Log.isLoggable(o1, i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Disconnected from service ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mHandler;
                    i1 = 2;
                    arg1 = ((api.android.os.Handler) o0).obtainMessage(i1, arg1);
                    ((api.android.os.Message) arg1).sendToTarget();
                    return;
            }
        }
    }

    /** queueTask(Landroidx/core/app/NotificationManagerCompat$Task;)V */
    public static void queueTask(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) self).mHandler;
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.os.Handler) o0).obtainMessage(i1, arg1);
        ((api.android.os.Message) arg1).sendToTarget();
        return;
    }
}
