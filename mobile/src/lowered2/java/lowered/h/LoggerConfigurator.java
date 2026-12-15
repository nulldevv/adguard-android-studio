package lowered.h;

/** LoggerConfigurator.kt (h.k) */
public final class LoggerConfigurator {
    /** Lh/k$a; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** LC3/n; */
    public static Object f;
    /** Lp4/d; */
    public Object fsAdapter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h.LoggerConfigurator$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h.LoggerConfigurator$a) o0).$init(o1);
        api.h.LoggerConfigurator.d = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = "DnsProxy log";
        o1 = ((api.C3.LoggerFactory) o0).a(o1);
        api.h.LoggerConfigurator.e = o1;
        o1 = "Native log";
        o0 = ((api.C3.LoggerFactory) o0).a(o1);
        api.h.LoggerConfigurator.f = o0;
        return;
    }

    /** <init>(Lp4/a;Lp4/d;LC3/f;)V */
    public static void initialize(Object self, Object storage, Object fsAdapter, Object loggerFactory) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "loggerFactory";
        api.kotlin.jvm.internal.Intrinsics.g(loggerFactory, o0);
        ((api.C3.LoggerConfigurator) self).$init(storage, loggerFactory);
        ((api.h.LoggerConfigurator) self).fsAdapter = fsAdapter;
        return;
    }

    /** c(ILjava/lang/String;)V */
    public static void c(int arg1, Object arg2) throws Throwable {
        api.h.LoggerConfigurator.g(arg1, arg2);
        return;
    }

    /** d(ILjava/lang/String;)V */
    public static void d(int arg1, Object arg2) throws Throwable {
        api.h.LoggerConfigurator.h(arg1, arg2);
        return;
    }

    /** g(ILjava/lang/String;)V */
    public static void g(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.h.LoggerConfigurator$b.a;
                    oA0 = ((api.java.util.List) o0).get(arg1);
                    oA0 = bridge.Runtime.cast(oA0, api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.class);
                    o0 = api.h.LoggerConfigurator$c.c;
                    arg1 = ((api.java.lang.Enum) oA0).ordinal();
                    arg1 = ((int[]) o0)[arg1];
                    i0 = 1;
                    if (arg1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (arg1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (arg1 == i0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    oA0 = api.h.LoggerConfigurator.e;
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.C3.Logger) oA0).trace(arg2);
                    block = 11; continue;
                case 7:
                    oA0 = api.h.LoggerConfigurator.e;
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.C3.Logger) oA0).debug(arg2);
                    block = 11; continue;
                case 8:
                    oA0 = api.h.LoggerConfigurator.e;
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.C3.Logger) oA0).error(arg2);
                    block = 11; continue;
                case 9:
                    oA0 = api.h.LoggerConfigurator.e;
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.C3.Logger) oA0).warn(arg2);
                    block = 11; continue;
                case 10:
                    oA0 = api.h.LoggerConfigurator.e;
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.C3.Logger) oA0).info(arg2);
                case 11:
                    return;
            }
        }
    }

    /** h(ILjava/lang/String;)V */
    public static void h(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.h.LoggerConfigurator$b.b;
                    oA0 = ((api.java.util.List) o0).get(arg1);
                    oA0 = bridge.Runtime.cast(oA0, api.com.adguard.corelibs.logger.NativeLoggerLogLevel.class);
                    o0 = api.h.LoggerConfigurator$c.d;
                    arg1 = ((api.java.lang.Enum) oA0).ordinal();
                    arg1 = ((int[]) o0)[arg1];
                    i0 = 1;
                    if (arg1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (arg1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (arg1 == i0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    oA0 = api.h.LoggerConfigurator.f;
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.C3.Logger) oA0).trace(arg2);
                    block = 11; continue;
                case 7:
                    oA0 = api.h.LoggerConfigurator.f;
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.C3.Logger) oA0).debug(arg2);
                    block = 11; continue;
                case 8:
                    oA0 = api.h.LoggerConfigurator.f;
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.C3.Logger) oA0).error(arg2);
                    block = 11; continue;
                case 9:
                    oA0 = api.h.LoggerConfigurator.f;
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.C3.Logger) oA0).warn(arg2);
                    block = 11; continue;
                case 10:
                    oA0 = api.h.LoggerConfigurator.f;
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.C3.Logger) oA0).info(arg2);
                case 11:
                    return;
            }
        }
    }

    /** b(LC3/i;)V */
    public static void b(Object self, Object logLevel) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "logLevel";
                    api.kotlin.jvm.internal.Intrinsics.g(logLevel, o0);
                    ((api.C3.LoggerConfigurator) self).$parent$b(logLevel);
                    o0 = api.h.LoggerConfigurator$c.b;
                    iA1 = ((api.java.lang.Enum) logLevel).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (iA1 != i0) { block = 6; continue; }
                case 5:
                    logLevel = api.x5.Tuple2.$allocate();
                    o0 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.TRACE;
                    o1 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.TRACE;
                    ((api.x5.Tuple2) logLevel).$init(o0, o1);
                    block = 11; continue;
                case 6:
                    logLevel = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) logLevel).$init();
                    throw (Throwable) logLevel;
                case 7:
                    logLevel = api.x5.Tuple2.$allocate();
                    o0 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.DEBUG;
                    o1 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.DEBUG;
                    ((api.x5.Tuple2) logLevel).$init(o0, o1);
                    block = 11; continue;
                case 8:
                    logLevel = api.x5.Tuple2.$allocate();
                    o0 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.ERROR;
                    o1 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.ERROR;
                    ((api.x5.Tuple2) logLevel).$init(o0, o1);
                    block = 11; continue;
                case 9:
                    logLevel = api.x5.Tuple2.$allocate();
                    o0 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.WARN;
                    o1 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.WARN;
                    ((api.x5.Tuple2) logLevel).$init(o0, o1);
                    block = 11; continue;
                case 10:
                    logLevel = api.x5.Tuple2.$allocate();
                    o0 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.INFO;
                    o1 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.INFO;
                    ((api.x5.Tuple2) logLevel).$init(o0, o1);
                case 11:
                    o0 = ((api.x5.Tuple2) logLevel).a();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.corelibs.logger.NativeLoggerLogLevel.class);
                    logLevel = ((api.x5.Tuple2) logLevel).b();
                    logLevel = bridge.Runtime.cast(logLevel, api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.class);
                    api.com.adguard.dnslibs.proxy.DnsProxy.setLogLevel(logLevel);
                    logLevel = api.h.i.$allocate();
                    ((api.h.i) logLevel).$init();
                    api.com.adguard.dnslibs.proxy.DnsProxy.setLoggingCallback(logLevel);
                    api.com.adguard.corelibs.logger.NativeLogger.setDefaultLogLevel(o0);
                    logLevel = api.h.j.$allocate();
                    ((api.h.j) logLevel).$init();
                    api.com.adguard.corelibs.logger.NativeLogger.setCallback(logLevel);
                    return;
            }
        }
    }

    /** e()Ll4/e; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.LoggerConfigurator) self).fsAdapter;
                    o0 = ((api.l4.FileSystemAdapter) o0).d();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o2 = "log";
                    o0 = ((api.l4.Url) o0).b(o2);
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o2 = ((api.h.LoggerConfigurator) self).fsAdapter;
                    i2 = ((api.l4.FileSystemAdapter) o2).o(o0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.h.LoggerConfigurator) self).fsAdapter;
                    ((api.l4.FileSystemAdapter) o2).f(o0);
                case 4:
                    o2 = ((api.h.LoggerConfigurator) self).fsAdapter;
                    i2 = ((api.l4.FileSystemAdapter) o2).o(o0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = o0;
                case 6:
                    return o1;
            }
        }
    }

    /** f(Lcom/adguard/android/storage/LogLevel;)V */
    public static void f(Object self, Object logLevel) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "logLevel";
                    api.kotlin.jvm.internal.Intrinsics.g(logLevel, o0);
                    o0 = api.h.LoggerConfigurator$c.a;
                    iA1 = ((api.java.lang.Enum) logLevel).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    logLevel = api.C3.LogLevel.Debug;
                    block = 5; continue;
                case 3:
                    logLevel = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) logLevel).$init();
                    throw (Throwable) logLevel;
                case 4:
                    logLevel = api.C3.LogLevel.Info;
                case 5:
                    ((api.h.LoggerConfigurator) self).b(logLevel);
                    return;
            }
        }
    }
}
