package lowered.h;

/** h.k */
public final class k {
    /** Lh/k$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** Ls3/d; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h.k$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h.k$a) o0).$init(o1);
        api.h.k.d = o0;
        o0 = api.F2.q.a;
        o1 = "DnsProxy log";
        o1 = ((api.F2.q) o0).a(o1);
        api.h.k.e = o1;
        o1 = "Native log";
        o0 = ((api.F2.q) o0).a(o1);
        api.h.k.f = o0;
        return;
    }

    /** <init>(Ls3/a;Ls3/d;LF2/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "loggerFactory";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.F2.o) self).$init(arg1, arg3);
        ((api.h.k) self).c = arg2;
        return;
    }

    /** c(ILjava/lang/String;)V */
    public static void c(int arg1, Object arg2) throws Throwable {
        api.h.k.g(arg1, arg2);
        return;
    }

    /** d(ILjava/lang/String;)V */
    public static void d(int arg1, Object arg2) throws Throwable {
        api.h.k.h(arg1, arg2);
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
                    o0 = api.h.k$b.a;
                    oA0 = ((api.java.util.List) o0).get(arg1);
                    oA0 = bridge.Runtime.cast(oA0, api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.class);
                    o0 = api.h.k$c.c;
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
                    oA0 = api.h.k.e;
                    api.kotlin.jvm.internal.p.c(arg2);
                    ((api.F2.n) oA0).trace(arg2);
                    block = 11; continue;
                case 7:
                    oA0 = api.h.k.e;
                    api.kotlin.jvm.internal.p.c(arg2);
                    ((api.F2.n) oA0).debug(arg2);
                    block = 11; continue;
                case 8:
                    oA0 = api.h.k.e;
                    api.kotlin.jvm.internal.p.c(arg2);
                    ((api.F2.n) oA0).error(arg2);
                    block = 11; continue;
                case 9:
                    oA0 = api.h.k.e;
                    api.kotlin.jvm.internal.p.c(arg2);
                    ((api.F2.n) oA0).warn(arg2);
                    block = 11; continue;
                case 10:
                    oA0 = api.h.k.e;
                    api.kotlin.jvm.internal.p.c(arg2);
                    ((api.F2.n) oA0).info(arg2);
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
                    o0 = api.h.k$b.b;
                    oA0 = ((api.java.util.List) o0).get(arg1);
                    oA0 = bridge.Runtime.cast(oA0, api.com.adguard.corelibs.logger.NativeLoggerLogLevel.class);
                    o0 = api.h.k$c.d;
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
                    oA0 = api.h.k.f;
                    api.kotlin.jvm.internal.p.c(arg2);
                    ((api.F2.n) oA0).trace(arg2);
                    block = 11; continue;
                case 7:
                    oA0 = api.h.k.f;
                    api.kotlin.jvm.internal.p.c(arg2);
                    ((api.F2.n) oA0).debug(arg2);
                    block = 11; continue;
                case 8:
                    oA0 = api.h.k.f;
                    api.kotlin.jvm.internal.p.c(arg2);
                    ((api.F2.n) oA0).error(arg2);
                    block = 11; continue;
                case 9:
                    oA0 = api.h.k.f;
                    api.kotlin.jvm.internal.p.c(arg2);
                    ((api.F2.n) oA0).warn(arg2);
                    block = 11; continue;
                case 10:
                    oA0 = api.h.k.f;
                    api.kotlin.jvm.internal.p.c(arg2);
                    ((api.F2.n) oA0).info(arg2);
                case 11:
                    return;
            }
        }
    }

    /** b(LF2/i;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "logLevel";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.F2.o) self).$parent$b(arg1);
                    o0 = api.h.k$c.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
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
                    arg1 = api.t4.v.$allocate();
                    o0 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.TRACE;
                    o1 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.TRACE;
                    ((api.t4.v) arg1).$init(o0, o1);
                    block = 11; continue;
                case 6:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.t4.v.$allocate();
                    o0 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.DEBUG;
                    o1 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.DEBUG;
                    ((api.t4.v) arg1).$init(o0, o1);
                    block = 11; continue;
                case 8:
                    arg1 = api.t4.v.$allocate();
                    o0 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.ERROR;
                    o1 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.ERROR;
                    ((api.t4.v) arg1).$init(o0, o1);
                    block = 11; continue;
                case 9:
                    arg1 = api.t4.v.$allocate();
                    o0 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.WARN;
                    o1 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.WARN;
                    ((api.t4.v) arg1).$init(o0, o1);
                    block = 11; continue;
                case 10:
                    arg1 = api.t4.v.$allocate();
                    o0 = api.com.adguard.corelibs.logger.NativeLoggerLogLevel.INFO;
                    o1 = api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.INFO;
                    ((api.t4.v) arg1).$init(o0, o1);
                case 11:
                    o0 = ((api.t4.v) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.corelibs.logger.NativeLoggerLogLevel.class);
                    arg1 = ((api.t4.v) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.dnslibs.proxy.DnsProxy$LogLevel.class);
                    api.com.adguard.dnslibs.proxy.DnsProxy.setLogLevel(arg1);
                    arg1 = api.h.i.$allocate();
                    ((api.h.i) arg1).$init();
                    api.com.adguard.dnslibs.proxy.DnsProxy.setLoggingCallback(arg1);
                    api.com.adguard.corelibs.logger.NativeLogger.setDefaultLogLevel(o0);
                    arg1 = api.h.j.$allocate();
                    ((api.h.j) arg1).$init();
                    api.com.adguard.corelibs.logger.NativeLogger.setCallback(arg1);
                    return;
            }
        }
    }

    /** e()Lo3/c; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.k) self).c;
                    o0 = ((api.o3.a) o0).e();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o2 = "log";
                    o0 = ((api.o3.c) o0).b(o2);
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o2 = ((api.h.k) self).c;
                    i2 = ((api.o3.a) o2).r(o0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.h.k) self).c;
                    ((api.o3.a) o2).n(o0);
                case 4:
                    o2 = ((api.h.k) self).c;
                    i2 = ((api.o3.a) o2).r(o0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = o0;
                case 6:
                    return o1;
            }
        }
    }

    /** f(Lcom/adguard/android/storage/LogLevel;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "logLevel";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.h.k$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = api.F2.i.Debug;
                    block = 5; continue;
                case 3:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.F2.i.Info;
                case 5:
                    ((api.h.k) self).b(arg1);
                    return;
            }
        }
    }
}
