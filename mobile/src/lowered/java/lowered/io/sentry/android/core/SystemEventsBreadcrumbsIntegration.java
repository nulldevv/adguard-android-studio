package lowered.io.sentry.android.core;

/** SystemEventsBreadcrumbsIntegration.java (io.sentry.android.core.SystemEventsBreadcrumbsIntegration) */
public final class SystemEventsBreadcrumbsIntegration {
    /** Landroid/content/Context; */
    public Object e;
    /** Lio/sentry/android/core/SystemEventsBreadcrumbsIntegration$a; */
    public Object i;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;
    public boolean l;
    /** Ljava/lang/Object; */
    public Object m;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration.i();
        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).l = i0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).m = o0;
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        o0 = "Context is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).e = arg1;
        arg1 = "Actions list is required";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).k = arg1;
        return;
    }

    /** f(Lio/sentry/android/core/SystemEventsBreadcrumbsIntegration;Lio/sentry/O;Lio/sentry/q2;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) arg1).n(arg2, arg3);
        return;
    }

    /** i()Ljava/util/List; */
    public static Object i() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        o1 = "android.appwidget.action.APPWIDGET_DELETED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.appwidget.action.APPWIDGET_DISABLED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.appwidget.action.APPWIDGET_ENABLED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.appwidget.action.APPWIDGET_HOST_RESTORED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.appwidget.action.APPWIDGET_RESTORED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.appwidget.action.APPWIDGET_UPDATE";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.appwidget.action.APPWIDGET_UPDATE_OPTIONS";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.ACTION_POWER_CONNECTED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.ACTION_POWER_DISCONNECTED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.ACTION_SHUTDOWN";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.AIRPLANE_MODE";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.BATTERY_LOW";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.BATTERY_OKAY";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.BATTERY_CHANGED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.BOOT_COMPLETED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.CAMERA_BUTTON";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.CONFIGURATION_CHANGED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.CONTENT_CHANGED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.DATE_CHANGED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.DEVICE_STORAGE_LOW";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.DEVICE_STORAGE_OK";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.DOCK_EVENT";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.DREAMING_STARTED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.DREAMING_STOPPED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.INPUT_METHOD_CHANGED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.LOCALE_CHANGED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.REBOOT";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.SCREEN_OFF";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.SCREEN_ON";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.TIMEZONE_CHANGED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.TIME_SET";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.os.action.DEVICE_IDLE_MODE_CHANGED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.os.action.POWER_SAVE_MODE_CHANGED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.APP_ERROR";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.BUG_REPORT";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.MEDIA_BAD_REMOVAL";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.MEDIA_MOUNTED";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.MEDIA_UNMOUNTABLE";
        ((api.java.util.List) o0).add(o1);
        o1 = "android.intent.action.MEDIA_UNMOUNTED";
        ((api.java.util.List) o0).add(o1);
        return o0;
    }

    /** n(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).l;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = bridge.Runtime.cast(arg2, api.io.sentry.android.core.SentryAndroidOptions.class);
                        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).p(arg1, arg2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).m;
                    bridge.Runtime.lock(o0);
                    i1 = 1;
                case 1:
                    try {
                        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).l = i1;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    o0 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).i;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).e;
                    ((api.android.content.Context) o1).unregisterReceiver(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).i = o0;
                    o0 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).j;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "SystemEventsBreadcrumbsIntegration remove.";
                    i3 = 0;
                    o3 = null;
                    o3 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                case 5:
                    return;
                case 6:
                    o1 = caughtError;
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    throw (Throwable) o1;
            }
        }
    }

    /** p(Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a.$allocate();
                    ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) o0).$init(arg1, arg2);
                    ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).i = o0;
                    arg1 = api.android.content.IntentFilter.$allocate();
                    ((api.android.content.IntentFilter) arg1).$init();
                    o0 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).k;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.android.content.IntentFilter) arg1).addAction(o1);
                    block = 1; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    try {
                        o1 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).e;
                        o2 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).i;
                        api.io.sentry.android.core.ContextUtils.o(o1, arg2, o2, arg1);
                        arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o1 = api.io.sentry.SentryLevel.DEBUG;
                        o2 = "SystemEventsBreadcrumbsIntegration installed.";
                        o3 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) arg1).c(o1, o2, o3);
                        arg1 = "SystemEventsBreadcrumbs";
                        api.io.sentry.util.IntegrationUtils.a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableSystemEventBreadcrumbs(i0);
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Failed to initialize SystemEventsBreadcrumbsIntegration.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                case 7:
                    return;
            }
        }
    }

    /** v(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Hub is required";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    i0 = (arg2 instanceof api.io.sentry.android.core.SentryAndroidOptions ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.core.SentryAndroidOptions.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = "SentryAndroidOptions is required";
                    o0 = api.io.sentry.util.Objects.c(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.core.SentryAndroidOptions.class);
                    ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).j = o0;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).j;
                    i2 = ((api.io.sentry.android.core.SentryAndroidOptions) o2).isEnableSystemEventBreadcrumbs();
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "SystemEventsBreadcrumbsIntegration enabled: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    o0 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) self).j;
                    i0 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isEnableSystemEventBreadcrumbs();
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg2).getExecutorService();
                        o1 = api.io.sentry.android.core.A0.$allocate();
                        ((api.io.sentry.android.core.A0) o1).$init(self, arg1, arg2);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                case 7:
                    return;
            }
        }
    }
}
