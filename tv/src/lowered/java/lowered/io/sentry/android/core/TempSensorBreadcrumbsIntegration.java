package lowered.io.sentry.android.core;

/** TempSensorBreadcrumbsIntegration.java (io.sentry.android.core.TempSensorBreadcrumbsIntegration) */
public final class TempSensorBreadcrumbsIntegration {
    /** Landroid/content/Context; */
    public Object e;
    /** Lio/sentry/O; */
    public Object i;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object j;
    /** Landroid/hardware/SensorManager; */
    public Object k;
    public boolean l;
    /** Ljava/lang/Object; */
    public Object m;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).l = i0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).m = o0;
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        o0 = "Context is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).e = arg1;
        return;
    }

    /** f(Lio/sentry/android/core/TempSensorBreadcrumbsIntegration;Lio/sentry/q2;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) arg1).i(arg2);
        return;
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
                    o0 = ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).m;
                    bridge.Runtime.lock(o0);
                    i1 = 1;
                case 1:
                    try {
                        ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).l = i1;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    o0 = ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).k;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    ((api.android.hardware.SensorManager) o0).unregisterListener(self);
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).k = o0;
                    o0 = ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).j;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "TempSensorBreadcrumbsIntegration removed.";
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

    /** i(Lio/sentry/q2;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).l;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).m(arg1);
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

    /** m(Lio/sentry/q2;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).e;
                        o2 = "sensor";
                        o1 = ((api.android.content.Context) o1).getSystemService(o2);
                        o1 = bridge.Runtime.cast(o1, api.android.hardware.SensorManager.class);
                        ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).k = o1;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = 13;
                        o1 = ((api.android.hardware.SensorManager) o1).getDefaultSensor(i2);
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).k;
                        i3 = 3;
                        ((api.android.hardware.SensorManager) o2).registerListener(self, o1, i3);
                        o1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o2 = api.io.sentry.SentryLevel.DEBUG;
                        o3 = "TempSensorBreadcrumbsIntegration installed.";
                        o4 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                        o1 = "TempSensorBreadcrumbs";
                        api.io.sentry.util.IntegrationUtils.a(o1);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o2 = api.io.sentry.SentryLevel.INFO;
                        o3 = "TYPE_AMBIENT_TEMPERATURE is not available.";
                        o4 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o2 = api.io.sentry.SentryLevel.INFO;
                        o3 = "SENSOR_SERVICE is not available.";
                        o4 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Failed to init. the SENSOR_SERVICE.";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg1).a(o2, o1, o3, o0);
                case 9:
                    return;
            }
        }
    }

    /** onAccuracyChanged(Landroid/hardware/Sensor;I)V */
    public static void onAccuracyChanged(Object self, Object arg1, int arg2) throws Throwable {
        return;
    }

    /** onSensorChanged(Landroid/hardware/SensorEvent;)V */
    public static void onSensorChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.hardware.SensorEvent) arg1).values;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
                    i2 = 0;
                    o2 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).i;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = api.io.sentry.Breadcrumb.$allocate();
                    ((api.io.sentry.Breadcrumb) o0).$init();
                    o2 = "system";
                    ((api.io.sentry.Breadcrumb) o0).q(o2);
                    o2 = "device.event";
                    ((api.io.sentry.Breadcrumb) o0).m(o2);
                    o2 = "action";
                    o3 = "TYPE_AMBIENT_TEMPERATURE";
                    ((api.io.sentry.Breadcrumb) o0).n(o2, o3);
                    i2 = ((api.android.hardware.SensorEvent) arg1).accuracy;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = "accuracy";
                    ((api.io.sentry.Breadcrumb) o0).n(o3, o2);
                    l2 = ((api.android.hardware.SensorEvent) arg1).timestamp;
                    o2 = api.java.lang.Long.valueOf(l2);
                    o3 = "timestamp";
                    ((api.io.sentry.Breadcrumb) o0).n(o3, o2);
                    o2 = api.io.sentry.SentryLevel.INFO;
                    ((api.io.sentry.Breadcrumb) o0).o(o2);
                    o2 = ((api.android.hardware.SensorEvent) arg1).values;
                    i1 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    o2 = "degree";
                    ((api.io.sentry.Breadcrumb) o0).n(o2, o1);
                    o1 = api.io.sentry.Hint.$allocate();
                    ((api.io.sentry.Hint) o1).$init();
                    o2 = "android:sensorEvent";
                    ((api.io.sentry.Hint) o1).k(o2, arg1);
                    arg1 = ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).i;
                    ((api.io.sentry.IHub) arg1).h(o0, o1);
                case 6:
                    return;
            }
        }
    }

    /** u(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Hub is required";
                    arg1 = api.io.sentry.util.Objects.c(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.IHub.class);
                    ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).i = arg1;
                    iA1 = (arg2 instanceof api.io.sentry.android.core.SentryAndroidOptions ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.SentryAndroidOptions.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    o0 = "SentryAndroidOptions is required";
                    arg1 = api.io.sentry.util.Objects.c(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.SentryAndroidOptions.class);
                    ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).j = arg1;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).j;
                    i1 = ((api.io.sentry.android.core.SentryAndroidOptions) o1).isEnableSystemEventBreadcrumbs();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "enableSystemEventsBreadcrumbs enabled: %s";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    arg1 = ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) self).j;
                    iA1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).isEnableSystemEventBreadcrumbs();
                    if (iA1 == 0) { block = 7; continue; }
                case 4:
                    try {
                        arg1 = ((api.io.sentry.SentryOptions) arg2).getExecutorService();
                        o0 = api.io.sentry.android.core.C0.$allocate();
                        ((api.io.sentry.android.core.C0) o0).$init(self, arg2);
                        ((api.io.sentry.ISentryExecutorService) arg1).submit(o0);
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
                    o1 = "Failed to start TempSensorBreadcrumbsIntegration on executor thread.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                case 7:
                    return;
            }
        }
    }
}
