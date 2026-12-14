package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.Loader */
public final class Loader {
    public static boolean HAS_GET_CLASS_LOADER_PERMISSION;
    public static final String IGNORE_TCL_PROPERTY_NAME = "logback.ignoreTCL";
    public static final String TSTR = "Caught Exception while in Loader.getResource. This may be innocuous.";
    public static boolean ignoreTCL;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "logback.ignoreTCL";
                    i1 = 0;
                    o1 = null;
                    o0 = api.ch.qos.logback.core.util.OptionHelper.getSystemProperty(o0, o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Boolean.valueOf(o0);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    api.ch.qos.logback.core.util.Loader.ignoreTCL = i0;
                case 2:
                    o0 = api.ch.qos.logback.core.util.Loader$1.$allocate();
                    ((api.ch.qos.logback.core.util.Loader$1) o0).$init();
                    o0 = api.java.security.AccessController.doPrivileged(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    api.ch.qos.logback.core.util.Loader.HAS_GET_CLASS_LOADER_PERMISSION = i0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getClassLoaderAsPrivileged(Ljava/lang/Class;)Ljava/lang/ClassLoader; */
    public static Object getClassLoaderAsPrivileged(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.ch.qos.logback.core.util.Loader.HAS_GET_CLASS_LOADER_PERMISSION;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.ch.qos.logback.core.util.Loader$2.$allocate();
                    ((api.ch.qos.logback.core.util.Loader$2) o0).$init(arg1);
                    arg1 = api.java.security.AccessController.doPrivileged(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.ClassLoader.class);
                    return arg1;
            }
        }
    }

    /** getClassLoaderOfClass(Ljava/lang/Class;)Ljava/lang/ClassLoader; */
    public static Object getClassLoaderOfClass(Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getClassLoader();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.ClassLoader.getSystemClassLoader();
                case 2:
                    return arg1;
            }
        }
    }

    /** getClassLoaderOfObject(Ljava/lang/Object;)Ljava/lang/ClassLoader; */
    public static Object getClassLoaderOfObject(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.ch.qos.logback.core.util.Loader.getClassLoaderOfClass(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "Argument cannot be null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getResource(Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/net/URL; */
    public static Object getResource(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.lang.ClassLoader) arg2).getResource(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getResourceBySelfClassLoader(Ljava/lang/String;)Ljava/net/URL; */
    public static Object getResourceBySelfClassLoader(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.util.Loader.class;
        o0 = api.ch.qos.logback.core.util.Loader.getClassLoaderOfClass(o0);
        arg1 = api.ch.qos.logback.core.util.Loader.getResource(arg1, o0);
        return arg1;
    }

    /** getResourceOccurrenceCount(Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/util/Set; */
    public static Object getResourceOccurrenceCount(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    arg1 = ((api.java.lang.ClassLoader) arg2).getResources(arg1);
                case 1:
                    iA1 = ((api.java.util.Enumeration) arg1).hasMoreElements();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Enumeration) arg1).nextElement();
                    arg2 = bridge.Runtime.cast(arg2, api.java.net.URL.class);
                    ((api.java.util.Set) o0).add(arg2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** getTCL()Ljava/lang/ClassLoader; */
    public static Object getTCL() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Thread.currentThread();
        o0 = ((api.java.lang.Thread) o0).getContextClassLoader();
        return o0;
    }

    /** loadClass(Ljava/lang/String;)Ljava/lang/Class; */
    public static Object loadClass(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.ch.qos.logback.core.util.Loader.ignoreTCL;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Class.forName(arg1);
                    return arg1;
                case 2:
                    try {
                        o0 = api.ch.qos.logback.core.util.Loader.getTCL();
                        arg1 = ((api.java.lang.ClassLoader) o0).loadClass(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = api.java.lang.Class.forName(arg1);
                    return arg1;
            }
        }
    }

    /** loadClass(Ljava/lang/String;Lch/qos/logback/core/Context;)Ljava/lang/Class; */
    public static Object loadClass$2(Object arg1, Object arg2) throws Throwable {
        arg2 = api.ch.qos.logback.core.util.Loader.getClassLoaderOfObject(arg2);
        arg1 = ((api.java.lang.ClassLoader) arg2).loadClass(arg1);
        return arg1;
    }
}
