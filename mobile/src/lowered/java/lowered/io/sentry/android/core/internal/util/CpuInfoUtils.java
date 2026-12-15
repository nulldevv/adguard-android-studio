package lowered.io.sentry.android.core.internal.util;

/** CpuInfoUtils.java (io.sentry.android.core.internal.util.f) */
public final class CpuInfoUtils {
    /** Lio/sentry/android/core/internal/util/f; */
    public static Object b;
    /** Ljava/util/List; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.internal.util.CpuInfoUtils.$allocate();
        ((api.io.sentry.android.core.internal.util.CpuInfoUtils) o0).$init();
        api.io.sentry.android.core.internal.util.CpuInfoUtils.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.io.sentry.android.core.internal.util.CpuInfoUtils) self).a = o0;
        return;
    }

    /** a()Lio/sentry/android/core/internal/util/f; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.internal.util.CpuInfoUtils.b;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = "/sys/devices/system/cpu";
        return o0;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l3 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.io.sentry.android.core.internal.util.CpuInfoUtils) self).a;
                        i0 = ((api.java.util.List) o0).isEmpty();
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.io.sentry.android.core.internal.util.CpuInfoUtils) self).a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 4:
                    o0 = caughtError;
                    block = 23; continue;
                case 5:
                    try {
                        o0 = api.java.io.File.$allocate();
                        o1 = ((api.io.sentry.android.core.internal.util.CpuInfoUtils) self).b();
                        ((api.java.io.File) o0).$init(o1);
                        o0 = ((api.java.io.File) o0).listFiles();
                        if (o0 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o0).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 8:
                    try {
                        i1 = java.lang.reflect.Array.getLength(o0);
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        if (i2 >= i1) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o3 = ((Object[]) o0)[i2];
                        o4 = ((api.java.io.File) o3).getName();
                        o5 = "cpu[0-9]+";
                        i4 = ((api.java.lang.String) o4).matches(o5);
                        if (i4 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o4 = api.java.io.File.$allocate();
                        o5 = "cpufreq/cpuinfo_max_freq";
                        ((api.java.io.File) o4).$init(o3, o5);
                        i3 = ((api.java.io.File) o4).exists();
                        if (i3 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        i3 = ((api.java.io.File) o4).canRead();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    if (i3 != 0) { block = 16; continue; }
                case 15:
                    block = 20; continue;
                case 16:
                    try {
                        o3 = api.io.sentry.util.FileUtils.c(o4);
                        if (o3 != null) { block = 18; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 17:
                    try {
                        block = 20; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 18:
                    try {
                        o3 = ((api.java.lang.String) o3).trim();
                        l3 = api.java.lang.Long.parseLong(o3);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 19:
                    try {
                        o5 = ((api.io.sentry.android.core.internal.util.CpuInfoUtils) self).a;
                        l6 = 1000L;
                        l3 = l3 / l6;
                        i3 = (int) l3;
                        o3 = api.java.lang.Integer.valueOf(i3);
                        ((api.java.util.List) o5).add(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 20:
                    try {
                        i2 = i2 + 1;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 21:
                    try {
                        o0 = ((api.io.sentry.android.core.internal.util.CpuInfoUtils) self).a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 22:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 23:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
