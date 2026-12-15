package lowered.io.sentry.android.core;

/** DeviceInfoUtil.java (io.sentry.android.core.a0) */
public final class DeviceInfoUtil {
    /** Lio/sentry/android/core/a0; */
    public static volatile Object h;
    /** Landroid/content/Context; */
    public Object a;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object b;
    /** Lio/sentry/android/core/T; */
    public Object c;
    /** Ljava/lang/Boolean; */
    public Object d;
    /** Lio/sentry/android/core/W$a; */
    public Object e;
    /** Lio/sentry/protocol/l; */
    public Object f;
    /** Ljava/lang/Long; */
    public Object g;

    /** <init>(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.io.sentry.android.core.DeviceInfoUtil) self).a = arg1;
                    ((api.io.sentry.android.core.DeviceInfoUtil) self).b = arg2;
                    o0 = api.io.sentry.android.core.BuildInfoProvider.$allocate();
                    o1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    ((api.io.sentry.android.core.BuildInfoProvider) o0).$init(o1);
                    ((api.io.sentry.android.core.DeviceInfoUtil) self).c = o0;
                    o1 = api.io.sentry.android.core.internal.util.CpuInfoUtils.a();
                    ((api.io.sentry.android.core.internal.util.CpuInfoUtils) o1).c();
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).t();
                    ((api.io.sentry.android.core.DeviceInfoUtil) self).f = o1;
                    o1 = ((api.io.sentry.android.core.BuildInfoProvider) o0).f();
                    ((api.io.sentry.android.core.DeviceInfoUtil) self).d = o1;
                    o1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.android.core.ContextUtils.q(arg1, o1, o0);
                    ((api.io.sentry.android.core.DeviceInfoUtil) self).e = o0;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg1 = api.io.sentry.android.core.ContextUtils.i(arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    lA1 = ((api.android.app.ActivityManager$MemoryInfo) arg1).totalMem;
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    ((api.io.sentry.android.core.DeviceInfoUtil) self).g = arg1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.io.sentry.android.core.DeviceInfoUtil) self).g = arg1;
                case 3:
                    return;
            }
        }
    }

    /** c(Landroid/content/Intent;Lio/sentry/q2;)Ljava/lang/Float; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "level";
                        i2 = -1;
                        i1 = ((api.android.content.Intent) arg1).getIntExtra(o1, i2);
                        o3 = "scale";
                        iA0 = ((api.android.content.Intent) arg1).getIntExtra(o3, i2);
                        if (i1 == i2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        if (iA0 != i2) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i1 = Float.floatToRawIntBits((float) i1);
                        iA0 = Float.floatToRawIntBits((float) iA0);
                        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(iA0));
                        iA0 = 0x42c80000;
                        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(iA0));
                        arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    block = 8; continue;
                case 7:
                    return o0;
                case 8:
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error getting device battery level.";
                    ((api.io.sentry.ILogger) arg2).b(o1, o2, arg1);
                    return o0;
            }
        }
    }

    /** i(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/a0; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.DeviceInfoUtil.h;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = api.io.sentry.android.core.DeviceInfoUtil.class;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.io.sentry.android.core.DeviceInfoUtil.h;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.io.sentry.android.core.DeviceInfoUtil.$allocate();
                        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
                        ((api.io.sentry.android.core.DeviceInfoUtil) o1).$init(arg1, arg2);
                        api.io.sentry.android.core.DeviceInfoUtil.h = o1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.io.sentry.android.core.DeviceInfoUtil.h;
                    return arg1;
            }
        }
    }

    /** r(Landroid/content/Intent;Lio/sentry/q2;)Ljava/lang/Boolean; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "plugged";
                        i1 = -1;
                        iA0 = ((api.android.content.Intent) arg1).getIntExtra(o0, i1);
                        i0 = 1;
                        if (iA0 == i0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 1:
                    try {
                        i1 = 2;
                        if (iA0 != i1) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i0 = 0;
                        o0 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = api.java.lang.Boolean.valueOf(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Error getting device charging state.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** a(ZZ)Lio/sentry/protocol/e; */
    public static Object a(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.Device.$allocate();
                    ((api.io.sentry.protocol.Device) o0).$init();
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    i1 = ((api.io.sentry.SentryOptions) o1).isSendDefaultPii();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).a;
                    o1 = api.io.sentry.android.core.ContextUtils.e(o1);
                    ((api.io.sentry.protocol.Device) o0).g0(o1);
                case 2:
                    o1 = api.android.os.Build.MANUFACTURER;
                    ((api.io.sentry.protocol.Device) o0).c0(o1);
                    o1 = api.android.os.Build.BRAND;
                    ((api.io.sentry.protocol.Device) o0).Q(o1);
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o1 = api.io.sentry.android.core.ContextUtils.g(o1);
                    ((api.io.sentry.protocol.Device) o0).V(o1);
                    o1 = api.android.os.Build.MODEL;
                    ((api.io.sentry.protocol.Device) o0).e0(o1);
                    o1 = api.android.os.Build.ID;
                    ((api.io.sentry.protocol.Device) o0).f0(o1);
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).c;
                    o1 = api.io.sentry.android.core.ContextUtils.d(o1);
                    ((api.io.sentry.protocol.Device) o0).M(o1);
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).k();
                    ((api.io.sentry.protocol.Device) o0).i0(o1);
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).d;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.protocol.Device) o0).p0(o1);
                case 4:
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).a;
                    o2 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o1 = api.io.sentry.android.core.ContextUtils.f(o1, o2);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    i2 = ((api.android.util.DisplayMetrics) o1).widthPixels;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.io.sentry.protocol.Device) o0).o0(o2);
                    i2 = ((api.android.util.DisplayMetrics) o1).heightPixels;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.io.sentry.protocol.Device) o0).n0(o2);
                    i2 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o1).density);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    ((api.io.sentry.protocol.Device) o0).l0(o2);
                    i1 = ((api.android.util.DisplayMetrics) o1).densityDpi;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.io.sentry.protocol.Device) o0).m0(o1);
                case 6:
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).e();
                    ((api.io.sentry.protocol.Device) o0).P(o1);
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).m();
                    ((api.io.sentry.protocol.Device) o0).r0(o1);
                    o1 = ((api.io.sentry.protocol.Device) o0).J();
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).f();
                    ((api.io.sentry.protocol.Device) o0).Y(o1);
                case 8:
                    o1 = api.java.util.Locale.getDefault();
                    o2 = ((api.io.sentry.protocol.Device) o0).K();
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    o2 = ((api.java.util.Locale) o1).getLanguage();
                    ((api.io.sentry.protocol.Device) o0).Z(o2);
                case 10:
                    o2 = ((api.io.sentry.protocol.Device) o0).L();
                    if (o2 != null) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Locale) o1).$toString();
                    ((api.io.sentry.protocol.Device) o0).a0(o1);
                case 12:
                    o1 = api.io.sentry.android.core.internal.util.CpuInfoUtils.a();
                    o1 = ((api.io.sentry.android.core.internal.util.CpuInfoUtils) o1).c();
                    i2 = ((api.java.util.List) o1).isEmpty();
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    o2 = api.java.util.Collections.max(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Integer) o2).doubleValue());
                    o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                    ((api.io.sentry.protocol.Device) o0).k0(o2);
                    i1 = ((api.java.util.List) o1).size();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.io.sentry.protocol.Device) o0).j0(o1);
                case 14:
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).g;
                    ((api.io.sentry.protocol.Device) o0).d0(o1);
                    if (arg1 == 0) { block = 17; continue; }
                case 15:
                    oA1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    arg1 = ((api.io.sentry.android.core.SentryAndroidOptions) oA1).isCollectAdditionalContext();
                    if (arg1 == 0) { block = 17; continue; }
                case 16:
                    ((api.io.sentry.android.core.DeviceInfoUtil) self).u(o0, arg2);
                case 17:
                    return o0;
            }
        }
    }

    /** b()Landroid/content/Intent; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).a;
        o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).c;
        o2 = api.android.content.IntentFilter.$allocate();
        o3 = "android.intent.action.BATTERY_CHANGED";
        ((api.android.content.IntentFilter) o2).$init(o3);
        i3 = 0;
        o3 = null;
        o0 = api.io.sentry.android.core.ContextUtils.p(o0, o1, o3, o2);
        return o0;
    }

    /** d(Landroid/content/Intent;)Ljava/lang/Float; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "temperature";
                        i1 = -1;
                        iA1 = ((api.android.content.Intent) arg1).getIntExtra(o0, i1);
                        if (iA1 == i1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        iA1 = Float.floatToRawIntBits((float) iA1);
                        i0 = 0x41200000;
                        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
                        arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error getting battery temperature.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** e()Ljava/util/Date; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        l0 = api.java.lang.System.currentTimeMillis();
                        l2 = api.android.os.SystemClock.elapsedRealtime();
                        l0 = l0 - l2;
                        o0 = api.io.sentry.DateUtils.d(l0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    i3 = 0;
                    o3 = null;
                    o3 = new api.java.lang.Object[i3];
                    o4 = "Error getting the device\'s boot time.";
                    ((api.io.sentry.ILogger) o1).a(o2, o0, o4, o3);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).a;
                        o0 = api.io.sentry.android.core.Installation.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error getting installationId.";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** g(Ljava/io/File;)Ljava/io/File; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).a;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.android.content.Context) o0).getExternalFilesDirs(o1);
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 14; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    block = 4; continue;
                case 3:
                    arg1 = o1;
                case 4:
                    i3 = java.lang.reflect.Array.getLength(o0);
                case 5:
                    if (i2 >= i3) { block = 15; continue; }
                case 6:
                    o4 = ((Object[]) o0)[i2];
                    if (o4 != null) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    if (arg1 == null) { block = 13; continue; }
                case 9:
                    i5 = ((api.java.lang.String) arg1).isEmpty();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    block = 13; continue;
                case 11:
                    o5 = ((api.java.io.File) o4).getAbsolutePath();
                    i5 = ((api.java.lang.String) o5).contains(arg1);
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 13:
                    return o4;
                case 14:
                    arg1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.INFO;
                    o3 = "Not possible to read getExternalFilesDirs";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(o0, o3, o2);
                case 15:
                    return o1;
            }
        }
    }

    /** h(Ljava/io/File;)Landroid/os/StatFs; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).s();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).g(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = api.android.os.StatFs.$allocate();
                    arg1 = ((api.java.io.File) arg1).getPath();
                    ((api.android.os.StatFs) o0).$init(arg1);
                    return o0;
                case 3:
                    arg1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.INFO;
                    o3 = "Not possible to read external files directory";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(o0, o3, o2);
                    return o1;
                case 4:
                    arg1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.INFO;
                    o3 = "External storage is not mounted or emulated.";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(o0, o3, o2);
                    return o1;
            }
        }
    }

    /** j()Lio/sentry/protocol/l; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).f;
        return o0;
    }

    /** k()Lio/sentry/protocol/e$b; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).a;
                        o1 = ((api.android.content.Context) o1).getResources();
                        o1 = ((api.android.content.res.Resources) o1).getConfiguration();
                        i1 = ((api.android.content.res.Configuration) o1).orientation;
                        o1 = api.io.sentry.android.core.internal.util.DeviceOrientations.a(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o1 != null) { block = 8; continue; }
                case 3:
                    try {
                        o2 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                        o3 = api.io.sentry.SentryLevel.INFO;
                        o4 = "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)";
                        i5 = 0;
                        o5 = null;
                        o5 = new api.java.lang.Object[i5];
                        ((api.io.sentry.ILogger) o2).c(o3, o4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return o0;
                case 5:
                    o0 = caughtError;
                    block = 7; continue;
                case 6:
                    o1 = caughtError;
                    o6 = o1;
                    o1 = o0;
                    o0 = o6;
                case 7:
                    o2 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = "Error getting device orientation.";
                    ((api.io.sentry.ILogger) o2).b(o3, o4, o0);
                case 8:
                    return o1;
            }
        }
    }

    /** l()Lio/sentry/android/core/W$a; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).e;
        return o0;
    }

    /** m()Ljava/util/TimeZone; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).c;
                    i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    i1 = 24;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).a;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    o0 = ((api.android.content.res.Configuration) o0).getLocales();
                    i1 = ((api.android.os.LocaleList) o0).isEmpty();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.android.os.LocaleList) o0).get(i1);
                    o0 = api.java.util.Calendar.getInstance$2(o0);
                    o0 = ((api.java.util.Calendar) o0).getTimeZone();
                    return o0;
                case 3:
                    o0 = api.java.util.Calendar.getInstance();
                    o0 = ((api.java.util.Calendar) o0).getTimeZone();
                    return o0;
            }
        }
    }

    /** n(Landroid/os/StatFs;)Ljava/lang/Long; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        l0 = ((api.android.os.StatFs) arg1).getBlockSizeLong();
                        l2 = ((api.android.os.StatFs) arg1).getBlockCountLong();
                        l2 = l2 * l0;
                        arg1 = api.java.lang.Long.valueOf(l2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error getting total external storage amount.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** o(Landroid/os/StatFs;)Ljava/lang/Long; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        l0 = ((api.android.os.StatFs) arg1).getBlockSizeLong();
                        l2 = ((api.android.os.StatFs) arg1).getBlockCountLong();
                        l2 = l2 * l0;
                        arg1 = api.java.lang.Long.valueOf(l2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error getting total internal storage amount.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** p(Landroid/os/StatFs;)Ljava/lang/Long; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        l0 = ((api.android.os.StatFs) arg1).getBlockSizeLong();
                        l2 = ((api.android.os.StatFs) arg1).getAvailableBlocksLong();
                        l2 = l2 * l0;
                        arg1 = api.java.lang.Long.valueOf(l2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error getting unused external storage amount.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** q(Landroid/os/StatFs;)Ljava/lang/Long; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        l0 = ((api.android.os.StatFs) arg1).getBlockSizeLong();
                        l2 = ((api.android.os.StatFs) arg1).getAvailableBlocksLong();
                        l2 = l2 * l0;
                        arg1 = api.java.lang.Long.valueOf(l2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error getting unused internal storage amount.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Environment.getExternalStorageState();
                    o1 = "mounted";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = "mounted_ro";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = api.android.os.Environment.isExternalStorageEmulated();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** t()Lio/sentry/protocol/l; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.OperatingSystem.$allocate();
                    ((api.io.sentry.protocol.OperatingSystem) o0).$init();
                    o1 = "Android";
                    ((api.io.sentry.protocol.OperatingSystem) o0).j(o1);
                    o1 = api.android.os.Build$VERSION.RELEASE;
                    ((api.io.sentry.protocol.OperatingSystem) o0).m(o1);
                    o1 = api.android.os.Build.DISPLAY;
                    ((api.io.sentry.protocol.OperatingSystem) o0).h(o1);
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o1 = api.io.sentry.android.core.ContextUtils.h(o1);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.protocol.OperatingSystem) o0).i(o1);
                case 2:
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    i1 = ((api.io.sentry.android.core.SentryAndroidOptions) o1).isEnableRootCheck();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.io.sentry.android.core.internal.util.RootChecker.$allocate();
                    o2 = ((api.io.sentry.android.core.DeviceInfoUtil) self).a;
                    o3 = ((api.io.sentry.android.core.DeviceInfoUtil) self).c;
                    o4 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o4 = ((api.io.sentry.SentryOptions) o4).getLogger();
                    ((api.io.sentry.android.core.internal.util.RootChecker) o1).$init(o2, o3, o4);
                    i1 = ((api.io.sentry.android.core.internal.util.RootChecker) o1).e();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.io.sentry.protocol.OperatingSystem) o0).k(o1);
                case 4:
                    return o0;
            }
        }
    }

    /** u(Lio/sentry/protocol/e;Z)V */
    public static void u(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o1 = api.io.sentry.android.core.DeviceInfoUtil.c(o0, o1);
                    ((api.io.sentry.protocol.Device) arg1).N(o1);
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o1 = api.io.sentry.android.core.DeviceInfoUtil.r(o0, o1);
                    ((api.io.sentry.protocol.Device) arg1).R(o1);
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).d(o0);
                    ((api.io.sentry.protocol.Device) arg1).O(o0);
                case 2:
                    o0 = api.io.sentry.android.core.DeviceInfoUtil$a.a;
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getConnectionStatusProvider();
                    o1 = ((api.io.sentry.IConnectionStatusProvider) o1).b();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    o0 = o2;
                    block = 7; continue;
                case 5:
                    o0 = api.java.lang.Boolean.TRUE;
                    block = 7; continue;
                case 6:
                    o0 = api.java.lang.Boolean.FALSE;
                case 7:
                    ((api.io.sentry.protocol.Device) arg1).h0(o0);
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).a;
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o0 = api.io.sentry.android.core.ContextUtils.i(o0, o1);
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    l3 = ((api.android.app.ActivityManager$MemoryInfo) o0).availMem;
                    oA2 = api.java.lang.Long.valueOf(l3);
                    ((api.io.sentry.protocol.Device) arg1).W(oA2);
                    arg2 = ((api.android.app.ActivityManager$MemoryInfo) o0).lowMemory;
                    oA2 = api.java.lang.Boolean.valueOf(arg2);
                    ((api.io.sentry.protocol.Device) arg1).b0(oA2);
                case 10:
                    oA2 = ((api.io.sentry.android.core.DeviceInfoUtil) self).a;
                    oA2 = ((api.android.content.Context) oA2).getExternalFilesDir(o2);
                    if (oA2 == null) { block = 12; continue; }
                case 11:
                    o0 = api.android.os.StatFs.$allocate();
                    o1 = ((api.java.io.File) oA2).getPath();
                    ((api.android.os.StatFs) o0).$init(o1);
                    o1 = ((api.io.sentry.android.core.DeviceInfoUtil) self).o(o0);
                    ((api.io.sentry.protocol.Device) arg1).q0(o1);
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).q(o0);
                    ((api.io.sentry.protocol.Device) arg1).X(o0);
                case 12:
                    oA2 = ((api.io.sentry.android.core.DeviceInfoUtil) self).h(oA2);
                    if (oA2 == null) { block = 14; continue; }
                case 13:
                    o0 = ((api.io.sentry.android.core.DeviceInfoUtil) self).n(oA2);
                    ((api.io.sentry.protocol.Device) arg1).U(o0);
                    oA2 = ((api.io.sentry.android.core.DeviceInfoUtil) self).p(oA2);
                    ((api.io.sentry.protocol.Device) arg1).T(oA2);
                case 14:
                    oA2 = ((api.io.sentry.protocol.Device) arg1).I();
                    if (oA2 != null) { block = 16; continue; }
                case 15:
                    oA2 = ((api.io.sentry.android.core.DeviceInfoUtil) self).b;
                    oA2 = ((api.io.sentry.SentryOptions) oA2).getConnectionStatusProvider();
                    oA2 = ((api.io.sentry.IConnectionStatusProvider) oA2).a();
                    ((api.io.sentry.protocol.Device) arg1).S(oA2);
                case 16:
                    return;
            }
        }
    }
}
