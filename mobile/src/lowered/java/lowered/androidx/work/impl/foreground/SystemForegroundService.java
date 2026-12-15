package lowered.androidx.work.impl.foreground;

/** SystemForegroundService.java (androidx.work.impl.foreground.SystemForegroundService) */
public final class SystemForegroundService {
    public static String TAG;
    /** Landroidx/work/impl/foreground/SystemForegroundService; */
    public static Object sForegroundService;
    /** Landroidx/work/impl/foreground/SystemForegroundDispatcher; */
    public Object mDispatcher;
    /** Landroid/os/Handler; */
    public Object mHandler;
    public boolean mIsShutdown;
    /** Landroid/app/NotificationManager; */
    public Object mNotificationManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "SystemFgService";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.foreground.SystemForegroundService.TAG = o0;
        i0 = 0;
        o0 = null;
        api.androidx.work.impl.foreground.SystemForegroundService.sForegroundService = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.lifecycle.LifecycleService) self).$init();
        return;
    }

    /** access$000()Ljava/lang/String; */
    public static Object access$000() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.foreground.SystemForegroundService.TAG;
        return o0;
    }

    /** getInstance()Landroidx/work/impl/foreground/SystemForegroundService; */
    public static Object getInstance() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.foreground.SystemForegroundService.sForegroundService;
        return o0;
    }

    /** initializeDispatcher()V */
    public static void initializeDispatcher(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.os.Handler.$allocate();
        o1 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) o0).$init(o1);
        ((api.androidx.work.impl.foreground.SystemForegroundService) self).mHandler = o0;
        o0 = ((api.android.content.Context) self).getApplicationContext();
        o1 = "notification";
        o0 = ((api.android.content.Context) o0).getSystemService(o1);
        o0 = bridge.Runtime.cast(o0, api.android.app.NotificationManager.class);
        ((api.androidx.work.impl.foreground.SystemForegroundService) self).mNotificationManager = o0;
        o0 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.$allocate();
        o1 = ((api.android.content.Context) self).getApplicationContext();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) o0).$init(o1);
        ((api.androidx.work.impl.foreground.SystemForegroundService) self).mDispatcher = o0;
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) o0).setCallback(self);
        return;
    }

    /** cancelNotification(I)V */
    public static void cancelNotification(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.foreground.SystemForegroundService) self).mHandler;
        o1 = api.androidx.work.impl.foreground.SystemForegroundService$3.$allocate();
        ((api.androidx.work.impl.foreground.SystemForegroundService$3) o1).$init(self, arg1);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** notify(ILandroid/app/Notification;)V */
    public static void $notify(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.foreground.SystemForegroundService) self).mHandler;
        o1 = api.androidx.work.impl.foreground.SystemForegroundService$2.$allocate();
        ((api.androidx.work.impl.foreground.SystemForegroundService$2) o1).$init(self, arg1, arg2);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        ((api.androidx.lifecycle.LifecycleService) self).$parent$onCreate();
        api.androidx.work.impl.foreground.SystemForegroundService.sForegroundService = self;
        ((api.androidx.work.impl.foreground.SystemForegroundService) self).initializeDispatcher();
        return;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.lifecycle.LifecycleService) self).$parent$onDestroy();
        o0 = ((api.androidx.work.impl.foreground.SystemForegroundService) self).mDispatcher;
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) o0).onDestroy();
        return;
    }

    /** onStartCommand(Landroid/content/Intent;II)I */
    public static int onStartCommand(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.lifecycle.LifecycleService) self).$parent$onStartCommand(arg1, arg2, arg3);
                    arg2 = ((api.androidx.work.impl.foreground.SystemForegroundService) self).mIsShutdown;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = api.androidx.work.Logger.get();
                    oA3 = api.androidx.work.impl.foreground.SystemForegroundService.TAG;
                    o0 = "Re-initializing SystemForegroundService after a request to shut-down.";
                    ((api.androidx.work.Logger) oA2).info(oA3, o0);
                    oA2 = ((api.androidx.work.impl.foreground.SystemForegroundService) self).mDispatcher;
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) oA2).onDestroy();
                    ((api.androidx.work.impl.foreground.SystemForegroundService) self).initializeDispatcher();
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.work.impl.foreground.SystemForegroundService) self).mIsShutdown = arg2;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    oA2 = ((api.androidx.work.impl.foreground.SystemForegroundService) self).mDispatcher;
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) oA2).onStartCommand(arg1);
                case 4:
                    iA1 = 3;
                    return iA1;
            }
        }
    }

    /** startForeground(IILandroid/app/Notification;)V */
    public static void startForeground(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.foreground.SystemForegroundService) self).mHandler;
        o1 = api.androidx.work.impl.foreground.SystemForegroundService$1.$allocate();
        ((api.androidx.work.impl.foreground.SystemForegroundService$1) o1).$init(self, arg1, arg3, arg2);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = 1;
        ((api.androidx.work.impl.foreground.SystemForegroundService) self).mIsShutdown = i0;
        o1 = api.androidx.work.Logger.get();
        o2 = api.androidx.work.impl.foreground.SystemForegroundService.TAG;
        o3 = "All commands completed.";
        ((api.androidx.work.Logger) o1).debug(o2, o3);
        ((api.android.app.Service) self).stopForeground(i0);
        i0 = 0;
        o0 = null;
        api.androidx.work.impl.foreground.SystemForegroundService.sForegroundService = o0;
        ((api.android.app.Service) self).stopSelf();
        return;
    }
}
