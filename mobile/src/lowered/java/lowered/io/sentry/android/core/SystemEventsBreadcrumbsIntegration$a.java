package lowered.io.sentry.android.core;

/** SystemEventsBreadcrumbsIntegration.java (io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) */
public final class SystemEventsBreadcrumbsIntegration$a {
    /** Lio/sentry/O; */
    public Object a;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object b;
    /** Lio/sentry/android/core/internal/util/g; */
    public Object c;

    /** <init>(Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i4 = 0;
        long l2 = 0L;
        ((api.android.content.BroadcastReceiver) self).$init();
        o0 = api.io.sentry.android.core.internal.util.Debouncer.$allocate();
        o1 = api.io.sentry.android.core.internal.util.AndroidCurrentDateProvider.b();
        l2 = 60000L;
        i4 = 0;
        o4 = null;
        ((api.io.sentry.android.core.internal.util.Debouncer) o0).$init(o1, l2, i4);
        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) self).c = o0;
        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) self).a = arg1;
        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) self).b = arg2;
        return;
    }

    /** a(Lio/sentry/android/core/SystemEventsBreadcrumbsIntegration$a;JLandroid/content/Intent;Ljava/lang/String;Z)V */
    public static void a(Object arg1, long arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) arg1).c(arg2, arg3, arg4, arg5);
        return;
    }

    /** b(JLandroid/content/Intent;Ljava/lang/String;Z)Lio/sentry/e; */
    public static Object b(Object self, long arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null, oA2 = null, oA5 = null;
        int iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Breadcrumb.$allocate();
                    ((api.io.sentry.Breadcrumb) o0).$init(arg1);
                    oA1 = "system";
                    ((api.io.sentry.Breadcrumb) o0).q(oA1);
                    oA1 = "device.event";
                    ((api.io.sentry.Breadcrumb) o0).m(oA1);
                    oA1 = api.io.sentry.util.StringUtils.e(arg3);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    oA2 = "action";
                    ((api.io.sentry.Breadcrumb) o0).n(oA2, oA1);
                case 2:
                    if (arg4 == 0) { block = 7; continue; }
                case 3:
                    oA1 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) self).b;
                    oA1 = api.io.sentry.android.core.DeviceInfoUtil.c(arg2, oA1);
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    oA2 = "level";
                    ((api.io.sentry.Breadcrumb) o0).n(oA2, oA1);
                case 5:
                    oA1 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) self).b;
                    oA1 = api.io.sentry.android.core.DeviceInfoUtil.r(arg2, oA1);
                    if (oA1 == null) { block = 17; continue; }
                case 6:
                    oA2 = "charging";
                    ((api.io.sentry.Breadcrumb) o0).n(oA2, oA1);
                    block = 17; continue;
                case 7:
                    oA1 = ((api.android.content.Intent) arg2).getExtras();
                    oA2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) oA2).$init();
                    if (oA1 == null) { block = 17; continue; }
                case 8:
                    iA3 = ((api.android.os.BaseBundle) oA1).isEmpty();
                    if (iA3 != 0) { block = 17; continue; }
                case 9:
                    arg2 = ((api.android.os.BaseBundle) oA1).keySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 10:
                    arg4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (arg4 == 0) { block = 16; continue; }
                case 11:
                    oA5 = ((api.java.util.Iterator) arg2).next();
                    oA5 = bridge.Runtime.cast(oA5, api.java.lang.String.class);
                case 12:
                    try {
                        o1 = ((api.android.os.BaseBundle) oA1).get(oA5);
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        o1 = ((api.java.lang.Object) o1).$toString();
                        ((api.java.util.Map) oA2).put(oA5, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 10; continue;
                case 15:
                    o1 = caughtError;
                    o2 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = "%s key of the %s action threw an error.";
                    oA5 = new api.java.lang.Object[] {(api.java.lang.Object) oA5, (api.java.lang.Object) arg3};
                    ((api.io.sentry.ILogger) o2).a(o3, o1, o4, oA5);
                    block = 10; continue;
                case 16:
                    oA1 = "extras";
                    ((api.io.sentry.Breadcrumb) o0).n(oA1, oA2);
                case 17:
                    oA1 = api.io.sentry.SentryLevel.INFO;
                    ((api.io.sentry.Breadcrumb) o0).o(oA1);
                    return o0;
            }
        }
    }

    /** c(JLandroid/content/Intent;Ljava/lang/String;Z)V */
    public static void c(Object self, long arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object oA1 = null, oA2 = null;
        oA1 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) self).b(arg1, arg2, arg3, arg4);
        oA2 = api.io.sentry.Hint.$allocate();
        ((api.io.sentry.Hint) oA2).$init();
        arg3 = "android:intent";
        ((api.io.sentry.Hint) oA2).k(arg3, arg2);
        arg2 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) self).a;
        ((api.io.sentry.IHub) arg2).h(oA1, oA2);
        return;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i6 = 0, iA1 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o5 = ((api.android.content.Intent) arg2).getAction();
                    arg1 = "android.intent.action.BATTERY_CHANGED";
                    i6 = ((api.java.lang.String) arg1).$equals(o5);
                    if (i6 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) self).c;
                    iA1 = ((api.io.sentry.android.core.internal.util.Debouncer) arg1).a();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    l2 = api.java.lang.System.currentTimeMillis();
                case 4:
                    try {
                        arg1 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) self).b;
                        arg1 = ((api.io.sentry.SentryOptions) arg1).getExecutorService();
                        o7 = api.io.sentry.android.core.B0.$allocate();
                        o0 = o7;
                        o1 = self;
                        o4 = arg2;
                        ((api.io.sentry.android.core.B0) o0).$init(o1, l2, o4, o5, i6);
                        ((api.io.sentry.ISentryExecutorService) arg1).submit(o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Failed to submit system event breadcrumb action.";
                    ((api.io.sentry.ILogger) arg2).a(o0, arg1, o2, o1);
                case 7:
                    return;
            }
        }
    }
}
