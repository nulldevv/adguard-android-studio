package lowered.ch.qos.logback.classic.spi;

/** ch.qos.logback.classic.spi.PackagingDataCalculator */
public final class PackagingDataCalculator {
    /** [Lch/qos/logback/classic/spi/StackTraceElementProxy; */
    public static Object[] STEP_ARRAY_TEMPLATE;
    /** Ljava/util/HashMap; */
    public Object cache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.ch.qos.logback.classic.spi.StackTraceElementProxy[i0];
        api.ch.qos.logback.classic.spi.PackagingDataCalculator.STEP_ARRAY_TEMPLATE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).cache = o0;
        return;
    }

    /** bestEffortLoadClass(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class; */
    public static Object bestEffortLoadClass(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).loadClass(arg1, arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.java.lang.Thread.currentThread();
                    o1 = ((api.java.lang.Thread) o1).getContextClassLoader();
                    if (o1 == arg1) { block = 4; continue; }
                case 3:
                    o0 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).loadClass(o1, arg2);
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    try {
                        arg1 = api.java.lang.Class.forName(arg2);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    arg2 = caughtError;
                    ((api.java.lang.Throwable) arg2).printStackTrace();
                case 10:
                    return arg1;
            }
        }
    }

    /** computeBySTEP(Lch/qos/logback/classic/spi/StackTraceElementProxy;Ljava/lang/ClassLoader;)Lch/qos/logback/classic/spi/ClassPackagingData; */
    public static Object computeBySTEP(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) arg1).ste;
                    arg1 = ((api.java.lang.StackTraceElement) arg1).getClassName();
                    o0 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).cache;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.classic.spi.ClassPackagingData.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg2 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).bestEffortLoadClass(arg2, arg1);
                    o0 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).getImplementationVersion(arg2);
                    arg2 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).getCodeLocation(arg2);
                    o1 = api.ch.qos.logback.classic.spi.ClassPackagingData.$allocate();
                    i2 = 0;
                    o2 = null;
                    ((api.ch.qos.logback.classic.spi.ClassPackagingData) o1).$init(arg2, o0, i2);
                    arg2 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).cache;
                    ((api.java.util.HashMap) arg2).put(arg1, o1);
                    return o1;
            }
        }
    }

    /** getCodeLocation(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object getCodeLocation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    try {
                        arg1 = ((api.java.lang.Class) arg1).getProtectionDomain();
                        arg1 = ((api.java.security.ProtectionDomain) arg1).getCodeSource();
                        if (arg1 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.java.security.CodeSource) arg1).getLocation();
                        if (arg1 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.java.net.URL) arg1).$toString();
                        i0 = 47;
                        o0 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).getCodeLocation(arg1, i0);
                        if (o0 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        return o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i0 = 92;
                        arg1 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).getCodeLocation(arg1, i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    arg1 = "na";
                    return arg1;
            }
        }
    }

    /** getCodeLocation(Ljava/lang/String;C)Ljava/lang/String; */
    public static Object getCodeLocation$2(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).lastIndexOf(arg2);
                    i1 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).isFolder(i0, arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = i0 + -1;
                    arg2 = ((api.java.lang.String) arg1).lastIndexOf(arg2, i0);
                    arg2 = arg2 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(arg2);
                    return arg1;
                case 2:
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getImplementationVersion(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object getImplementationVersion(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "na";
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = ((api.java.lang.Class) arg1).getPackage();
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    arg1 = ((api.java.lang.Package) arg1).getImplementationVersion();
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    return arg1;
                case 6:
                    return o0;
            }
        }
    }

    /** isFolder(ILjava/lang/String;)Z */
    public static int isFolder(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == i0) { block = 3; continue; }
                case 1:
                    i0 = 1;
                    arg1 = arg1 + i0;
                    iA2 = ((api.java.lang.String) arg2).length();
                    if (arg1 != iA2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** loadClass(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class; */
    public static Object loadClass(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    try {
                        arg1 = ((api.java.lang.ClassLoader) arg1).loadClass(arg2);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                case 5:
                    return o0;
            }
        }
    }

    /** populateFrames([Lch/qos/logback/classic/spi/StackTraceElementProxy;)V */
    public static void populateFrames(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Throwable.$allocate();
                    o1 = "local stack reference";
                    ((api.java.lang.Throwable) o0).$init(o1);
                    o0 = ((api.java.lang.Throwable) o0).getStackTrace();
                    i0 = api.ch.qos.logback.classic.spi.STEUtil.findNumberOfCommonFrames(o0, arg1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 - i0;
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = 0;
                    o3 = null;
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    i4 = i1 + i2;
                    o4 = ((Object[]) arg1)[i4];
                    o3 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).computeBySTEP(o4, o3);
                    ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) o4).setClassPackagingData(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).populateUncommonFrames(i0, arg1, o3);
                    return;
            }
        }
    }

    /** populateUncommonFrames(I[Lch/qos/logback/classic/spi/StackTraceElementProxy;Ljava/lang/ClassLoader;)V */
    public static void populateUncommonFrames(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i0 = i0 - arg1;
                    arg1 = 0;
                    oA1 = null;
                case 1:
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    o1 = ((Object[]) arg2)[arg1];
                    o2 = ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).computeBySTEP(o1, arg3);
                    ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) o1).setClassPackagingData(o2);
                    arg1 = arg1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** calculate(Lch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void calculate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getStackTraceElementProxyArray();
                    ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).populateFrames(o0);
                    o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getSuppressed();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i2];
                    o3 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) o3).getStackTraceElementProxyArray();
                    ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) self).populateFrames(o3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    arg1 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getCause();
                    block = 0; continue;
                case 6:
                    return;
            }
        }
    }
}
