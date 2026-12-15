package lowered.o9;

/** LoggerFactory.java (o9.d) */
public final class LoggerFactory {
    public static volatile int a;
    /** Lq9/k; */
    public static Object b;
    /** Lq9/g; */
    public static Object c;
    public static boolean d;
    /** [Ljava/lang/String; */
    public static String[] e;
    public static String f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.q9.SubstituteLoggerFactory.$allocate();
        ((api.q9.SubstituteLoggerFactory) o0).$init();
        api.o9.LoggerFactory.b = o0;
        o0 = api.q9.NOPLoggerFactory.$allocate();
        ((api.q9.NOPLoggerFactory) o0).$init();
        api.o9.LoggerFactory.c = o0;
        o0 = "slf4j.detectLoggerNameMismatch";
        i0 = api.q9.Util.f(o0);
        api.o9.LoggerFactory.d = i0;
        o0 = "1.6";
        o1 = "1.7";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        api.o9.LoggerFactory.e = o0;
        o0 = "org/slf4j/impl/StaticLoggerBinder.class";
        api.o9.LoggerFactory.f = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()V */
    public static void a() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = api.o9.LoggerFactory.l();
                        if (i0 != 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        o0 = api.o9.LoggerFactory.f();
                        api.o9.LoggerFactory.t(o0);
                        block = 7; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        block = 18; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        i0 = 0;
                        o0 = null;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        api.r9.a.c();
                        i1 = 3;
                        api.o9.LoggerFactory.a = i1;
                        api.o9.LoggerFactory.s(o0);
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    api.o9.LoggerFactory.p();
                    block = 16; continue;
                case 9:
                    try {
                        api.o9.LoggerFactory.e(o0);
                        o1 = api.java.lang.IllegalStateException.$allocate();
                        o2 = "Unexpected initialization failure";
                        ((api.java.lang.IllegalStateException) o1).$init(o2, o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.java.lang.Throwable) o0).getMessage();
                        if (o1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    try {
                        o2 = "org.slf4j.impl.StaticLoggerBinder.getSingleton()";
                        i1 = ((api.java.lang.String) o1).contains(o2);
                        if (i1 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 12:
                    try {
                        i1 = 2;
                        api.o9.LoggerFactory.a = i1;
                        o1 = "slf4j-api 1.6.x (or later) is incompatible with this binding.";
                        api.q9.Util.c(o1);
                        o1 = "Your binding is version 1.5.5 or earlier.";
                        api.q9.Util.c(o1);
                        o1 = "Upgrade your binding to version 1.6.x.";
                        api.q9.Util.c(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 13:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 14:
                    try {
                        o1 = ((api.java.lang.Throwable) o0).getMessage();
                        i1 = api.o9.LoggerFactory.m(o1);
                        if (i1 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 15:
                    try {
                        i0 = 4;
                        api.o9.LoggerFactory.a = i0;
                        o0 = "Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".";
                        api.q9.Util.c(o0);
                        o0 = "Defaulting to no-operation (NOP) logger implementation";
                        api.q9.Util.c(o0);
                        o0 = "See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.";
                        api.q9.Util.c(o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 16:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 17:
                    try {
                        api.o9.LoggerFactory.e(o0);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 18:
                    api.o9.LoggerFactory.p();
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Lp9/d;I)V */
    public static void b(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p9.SubstituteLoggingEvent) arg1).a();
                    i0 = ((api.q9.SubstituteLogger) o0).c();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.o9.LoggerFactory.c(arg2);
                    block = 5; continue;
                case 2:
                    arg1 = ((api.p9.SubstituteLoggingEvent) arg1).a();
                    iA0 = ((api.q9.SubstituteLogger) arg1).d();
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    api.o9.LoggerFactory.d();
                case 5:
                    return;
            }
        }
    }

    /** c(I)V */
    public static void c(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "A number (";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA0 = ") of logging calls during the initialization phase have been intercepted and are";
        ((api.java.lang.StringBuilder) o0).append(oA0);
        oA0 = ((api.java.lang.StringBuilder) o0).$toString();
        api.q9.Util.c(oA0);
        oA0 = "now being replayed. These are subject to the filtering rules of the underlying logging system.";
        api.q9.Util.c(oA0);
        oA0 = "See also http://www.slf4j.org/codes.html#replay";
        api.q9.Util.c(oA0);
        return;
    }

    /** d()V */
    public static void d() throws Throwable {
        Object o0 = null;
        o0 = "The following set of substitute loggers may have been accessed";
        api.q9.Util.c(o0);
        o0 = "during the initialization phase. Logging calls during this";
        api.q9.Util.c(o0);
        o0 = "phase were not honored. However, subsequent logging calls to these";
        api.q9.Util.c(o0);
        o0 = "loggers will work as normally expected.";
        api.q9.Util.c(o0);
        o0 = "See also http://www.slf4j.org/codes.html#substituteLogger";
        api.q9.Util.c(o0);
        return;
    }

    /** e(Ljava/lang/Throwable;)V */
    public static void e(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 2;
        api.o9.LoggerFactory.a = i0;
        o0 = "Failed to instantiate SLF4J LoggerFactory";
        api.q9.Util.d(o0, arg1);
        return;
    }

    /** f()Ljava/util/Set; */
    public static Object f() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                case 1:
                    try {
                        o1 = api.o9.LoggerFactory.class;
                        o1 = ((api.java.lang.Class) o1).getClassLoader();
                        if (o1 != null) { block = 4; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.o9.LoggerFactory.f;
                        o1 = api.java.lang.ClassLoader.getSystemResources(o1);
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = api.o9.LoggerFactory.f;
                        o1 = ((api.java.lang.ClassLoader) o1).getResources(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        i2 = ((api.java.util.Enumeration) o1).hasMoreElements();
                        if (i2 == 0) { block = 9; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.java.util.Enumeration) o1).nextElement();
                        o2 = bridge.Runtime.cast(o2, api.java.net.URL.class);
                        ((api.java.util.Set) o0).add(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    block = 5; continue;
                case 8:
                    o2 = "Error getting resources from path";
                    api.q9.Util.d(o2, o1);
                case 9:
                    return o0;
            }
        }
    }

    /** g()V */
    public static void g() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o9.LoggerFactory.b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.q9.SubstituteLoggerFactory) o0).d();
                        o1 = ((api.q9.SubstituteLoggerFactory) o0).c();
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.q9.SubstituteLogger.class);
                        o3 = ((api.q9.SubstituteLogger) o2).getName();
                        o3 = api.o9.LoggerFactory.j(o3);
                        ((api.q9.SubstituteLogger) o2).g(o3);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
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
                    throw (Throwable) o1;
            }
        }
    }

    /** h()Lo9/a; */
    public static Object h() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.o9.LoggerFactory.a;
                    i1 = 1;
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    o0 = api.o9.LoggerFactory.class;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        i2 = api.o9.LoggerFactory.a;
                        if (i2 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        api.o9.LoggerFactory.a = i1;
                        api.o9.LoggerFactory.o();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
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
                    throw (Throwable) o1;
                case 8:
                    i0 = api.o9.LoggerFactory.a;
                    if (i0 == i1) { block = 16; continue; }
                case 9:
                    i1 = 2;
                    if (i0 == i1) { block = 15; continue; }
                case 10:
                    i1 = 3;
                    if (i0 == i1) { block = 14; continue; }
                case 11:
                    i1 = 4;
                    if (i0 != i1) { block = 13; continue; }
                case 12:
                    o0 = api.o9.LoggerFactory.c;
                    return o0;
                case 13:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Unreachable code";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 14:
                    o0 = api.r9.a.c();
                    o0 = ((api.r9.a) o0).a();
                    return o0;
                case 15:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 16:
                    o0 = api.o9.LoggerFactory.b;
                    return o0;
            }
        }
    }

    /** i(Ljava/lang/Class;)Lo9/c; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getName();
                    o0 = api.o9.LoggerFactory.j(o0);
                    i1 = api.o9.LoggerFactory.d;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o1 = api.q9.Util.a();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    iA0 = api.o9.LoggerFactory.n(arg1, o1);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.o9.Logger) o0).getName();
                    o1 = ((api.java.lang.Class) o1).getName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o1};
                    o1 = "Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".";
                    arg1 = api.java.lang.String.format(o1, arg1);
                    api.q9.Util.c(arg1);
                    arg1 = "See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation";
                    api.q9.Util.c(arg1);
                case 4:
                    return o0;
            }
        }
    }

    /** j(Ljava/lang/String;)Lo9/c; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.o9.LoggerFactory.h();
        arg1 = ((api.o9.ILoggerFactory) o0).getLogger(arg1);
        return arg1;
    }

    /** k(Ljava/util/Set;)Z */
    public static int k(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.java.util.Set) arg1).size();
                    i0 = 1;
                    if (iA0 <= i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** l()Z */
    public static int l() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "java.vendor.url";
                    o0 = api.q9.Util.g(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o0 = ((api.java.lang.String) o0).toLowerCase();
                    o1 = "android";
                    i0 = ((api.java.lang.String) o0).contains(o1);
                    return i0;
            }
        }
    }

    /** m(Ljava/lang/String;)Z */
    public static int m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = "org/slf4j/impl/StaticLoggerBinder";
                    i1 = ((api.java.lang.String) arg1).contains(o1);
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o1 = "org.slf4j.impl.StaticLoggerBinder";
                    iA0 = ((api.java.lang.String) arg1).contains(o1);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** n(Ljava/lang/Class;Ljava/lang/Class;)Z */
    public static int n(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.lang.Class) arg2).isAssignableFrom(arg1);
        iA0 = iA0 ^ 1;
        return iA0;
    }

    /** o()V */
    public static void o() throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.o9.LoggerFactory.a();
                    i0 = api.o9.LoggerFactory.a;
                    i1 = 3;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    api.o9.LoggerFactory.u();
                case 2:
                    return;
            }
        }
    }

    /** p()V */
    public static void p() throws Throwable {
        Object o0 = null;
        api.o9.LoggerFactory.g();
        api.o9.LoggerFactory.q();
        o0 = api.o9.LoggerFactory.b;
        ((api.q9.SubstituteLoggerFactory) o0).a();
        return;
    }

    /** q()V */
    public static void q() throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o9.LoggerFactory.b;
                    o0 = ((api.q9.SubstituteLoggerFactory) o0).b();
                    i1 = ((api.java.util.concurrent.LinkedBlockingQueue) o0).size();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 128;
                    ((api.java.util.ArrayList) o2).$init(i3);
                    i4 = 0;
                    o4 = null;
                case 1:
                    i5 = ((api.java.util.concurrent.LinkedBlockingQueue) o0).drainTo(o2, i3);
                    if (i5 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o5 = ((api.java.util.List) o2).iterator();
                case 4:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 8; continue; }
                case 5:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.p9.SubstituteLoggingEvent.class);
                    api.o9.LoggerFactory.r(o6);
                    i7 = i4 + 1;
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    api.o9.LoggerFactory.b(o6, i1);
                case 7:
                    i4 = i7;
                    block = 4; continue;
                case 8:
                    ((api.java.util.List) o2).clear();
                    block = 1; continue;
            }
        }
    }

    /** r(Lp9/d;)V */
    public static void r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.p9.SubstituteLoggingEvent) arg1).a();
                    o1 = ((api.q9.SubstituteLogger) o0).getName();
                    i2 = ((api.q9.SubstituteLogger) o0).e();
                    if (i2 != 0) { block = 9; continue; }
                case 3:
                    i2 = ((api.q9.SubstituteLogger) o0).d();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    i2 = ((api.q9.SubstituteLogger) o0).c();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    ((api.q9.SubstituteLogger) o0).f(arg1);
                    block = 8; continue;
                case 7:
                    api.q9.Util.c(o1);
                case 8:
                    return;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Delegate logger cannot be null at this state.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** s(Ljava/util/Set;)V */
    public static void s(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = api.o9.LoggerFactory.k(arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Actual binding is of type [";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = api.r9.a.c();
                    o0 = ((api.r9.a) o0).b();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.q9.Util.c(arg1);
                case 3:
                    return;
            }
        }
    }

    /** t(Ljava/util/Set;)V */
    public static void t(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.o9.LoggerFactory.k(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = "Class path contains multiple SLF4J bindings.";
                    api.q9.Util.c(o0);
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.net.URL.class);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Found binding in [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.q9.Util.c(o0);
                    block = 2; continue;
                case 4:
                    arg1 = "See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.";
                    api.q9.Util.c(arg1);
                case 5:
                    return;
            }
        }
    }

    /** u()V */
    public static void u() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.r9.a.d;
                        o1 = api.o9.LoggerFactory.e;
                        i2 = java.lang.reflect.Array.getLength(o1);
                        i3 = 0;
                        o3 = null;
                        i4 = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    try {
                        if (i3 >= i2) { block = 6; continue; }
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o5 = ((Object[]) o1)[i3];
                        i5 = ((api.java.lang.String) o0).startsWith(o5);
                        if (i5 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i4 = 1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i3 = i3 + 1;
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        if (i4 != 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "The requested version ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = " by your slf4j binding is not compatible with ";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = api.o9.LoggerFactory.e;
                        o0 = api.java.util.Arrays.asList(o0);
                        o0 = ((api.java.lang.Object) o0).$toString();
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        api.q9.Util.c(o0);
                        o0 = "See http://www.slf4j.org/codes.html#version_mismatch for further details.";
                        api.q9.Util.c(o0);
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = "Unexpected problem occured during version sanity check";
                    api.q9.Util.d(o1, o0);
                case 10:
                    return;
            }
        }
    }
}
