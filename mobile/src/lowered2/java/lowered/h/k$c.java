package lowered.h;

/** h.k$c */
public final class k$c {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;
    /** [I */
    public static int[] c;
    /** [I */
    public static int[] d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.storage.LogLevel.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.adguard.android.storage.LogLevel.Default;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i2 = 2;
                case 3:
                    try {
                        o3 = api.com.adguard.android.storage.LogLevel.Debug;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    api.h.k$c.a = o0;
                    o0 = api.C3.i.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 5:
                    try {
                        o3 = api.C3.i.Info;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o3 = api.C3.i.Warn;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    i3 = 3;
                case 8:
                    try {
                        o4 = api.C3.i.Error;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    i4 = 4;
                case 10:
                    try {
                        o5 = api.C3.i.Debug;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    i5 = 5;
                case 12:
                    try {
                        o6 = api.C3.i.Trace;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    api.h.k$c.b = o0;
                    o0 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 14:
                    try {
                        o6 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.INFO;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o6 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.WARN;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o6 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.ERROR;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o6 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.DEBUG;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o6 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.TRACE;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    api.h.k$c.c = o0;
                    o0 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 20:
                    try {
                        o6 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.INFO;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o1 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.WARN;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o1 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.ERROR;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 23:
                    try {
                        o1 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.DEBUG;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        o1 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.TRACE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    api.h.k$c.d = o0;
                    return;
            }
        }
    }
}
