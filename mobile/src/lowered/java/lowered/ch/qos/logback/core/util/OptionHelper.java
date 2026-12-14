package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.OptionHelper */
public final class OptionHelper {
    public static final String DELIM_DEFAULT = ":-";
    public static final int DELIM_DEFAULT_LEN = 2;
    public static final String DELIM_START = "${";
    public static final int DELIM_START_LEN = 2;
    public static final char DELIM_STOP = 125;
    public static final int DELIM_STOP_LEN = 1;
    public static final String _IS_UNDEFINED = "_IS_UNDEFINED";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** extractDefaultReplacement(Ljava/lang/String;)[Ljava/lang/String; */
    public static Object extractDefaultReplacement(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = new api.java.lang.String[i0];
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o1)[i2] = arg1;
                    o3 = ":-";
                    i3 = ((api.java.lang.String) arg1).indexOf(o3);
                    i4 = -1;
                    if (i3 == i4) { block = 4; continue; }
                case 3:
                    o4 = ((api.java.lang.String) arg1).substring(i2, i3);
                    ((Object[]) o1)[i2] = o4;
                    i3 = i3 + i0;
                    arg1 = ((api.java.lang.String) arg1).substring(i3);
                    i0 = 1;
                    ((Object[]) o1)[i0] = arg1;
                case 4:
                    return o1;
            }
        }
    }

    /** getAndroidSystemProperty(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getAndroidSystemProperty(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.ch.qos.logback.core.android.SystemPropertiesProxy.getInstance();
                        arg1 = ((api.ch.qos.logback.core.android.SystemPropertiesProxy) o1).get(arg1, o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    return o0;
            }
        }
    }

    /** getEnv(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getEnv(Object arg1) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.java.lang.System.getenv(arg1);
                    } catch (caught.api.java.lang.SecurityException error) {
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

    /** getSystemProperties()Ljava/util/Properties; */
    public static Object getSystemProperties() throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.System.getProperties();
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.util.Properties.$allocate();
                    ((api.java.util.Properties) o0).$init();
                    return o0;
            }
        }
    }

    /** getSystemProperty(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getSystemProperty(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.System.getProperty(arg1);
                        if (o0 != null) { block = 2; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o0 = api.ch.qos.logback.core.util.OptionHelper.getAndroidSystemProperty(arg1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getSystemProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object getSystemProperty$2(Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.java.lang.System.getProperty(arg1, arg2);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    return arg2;
            }
        }
    }

    /** instantiateByClassName(Ljava/lang/String;Ljava/lang/Class;Lch/qos/logback/core/Context;)Ljava/lang/Object; */
    public static Object instantiateByClassName(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = api.ch.qos.logback.core.util.Loader.getClassLoaderOfObject(arg3);
        arg1 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName$2(arg1, arg2, arg3);
        return arg1;
    }

    /** instantiateByClassName(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/lang/Object; */
    public static Object instantiateByClassName$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassNameAndParameter(arg1, arg2, arg3, o0, o0);
        return arg1;
    }

    /** instantiateByClassNameAndParameter(Ljava/lang/String;Ljava/lang/Class;Lch/qos/logback/core/Context;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object instantiateByClassNameAndParameter(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg3 = api.ch.qos.logback.core.util.Loader.getClassLoaderOfObject(arg3);
        arg1 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassNameAndParameter(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** instantiateByClassNameAndParameter(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/ClassLoader;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object instantiateByClassNameAndParameter$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) arg1).$getClass();
                case 1:
                    try {
                        arg3 = ((api.java.lang.ClassLoader) arg3).loadClass(arg1);
                        i0 = ((api.java.lang.Class) arg2).isAssignableFrom(arg3);
                        if (i0 == 0) { block = 7; continue; }
                    } catch (caught.api.ch.qos.logback.core.util.IncompatibleClassException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        if (arg4 != null) { block = 6; continue; }
                    } catch (caught.api.ch.qos.logback.core.util.IncompatibleClassException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        iA1 = 0;
                        arg2 = null;
                        arg3 = ((api.java.lang.Class) arg3).getConstructor(arg2);
                        arg1 = ((api.java.lang.reflect.Constructor) arg3).newInstance(arg2);
                        return arg1;
                    } catch (caught.api.ch.qos.logback.core.util.IncompatibleClassException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg2 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.ch.qos.logback.core.util.IncompatibleClassException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.ch.qos.logback.core.util.IncompatibleClassException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        arg2 = new api.java.lang.Class[] {(api.java.lang.Class) arg4};
                        arg2 = ((api.java.lang.Class) arg3).getConstructor(arg2);
                        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg5};
                        arg1 = ((api.java.lang.reflect.Constructor) arg2).newInstance(arg3);
                        return arg1;
                    } catch (caught.api.ch.qos.logback.core.util.IncompatibleClassException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        arg4 = api.ch.qos.logback.core.util.IncompatibleClassException.$allocate();
                        ((api.ch.qos.logback.core.util.IncompatibleClassException) arg4).$init(arg2, arg3);
                        throw (Throwable) arg4;
                    } catch (caught.api.ch.qos.logback.core.util.IncompatibleClassException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    arg3 = api.ch.qos.logback.core.util.DynamicClassLoadingException.$allocate();
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    arg5 = "Failed to instantiate type ";
                    ((api.java.lang.StringBuilder) arg4).append(arg5);
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.ch.qos.logback.core.util.DynamicClassLoadingException) arg3).$init(arg1, arg2);
                    throw (Throwable) arg3;
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** isEmpty(Ljava/lang/String;)Z */
    public static int isEmpty(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = "";
                    iA0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** propertyLookup(Ljava/lang/String;Lch/qos/logback/core/spi/PropertyContainer;Lch/qos/logback/core/spi/PropertyContainer;)Ljava/lang/String; */
    public static Object propertyLookup(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.ch.qos.logback.core.spi.PropertyContainer) arg2).getProperty(arg1);
                    if (arg2 != null) { block = 3; continue; }
                case 1:
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.ch.qos.logback.core.spi.PropertyContainer) arg3).getProperty(arg1);
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg2 = null;
                    arg2 = api.ch.qos.logback.core.util.OptionHelper.getSystemProperty(arg1, arg2);
                case 5:
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    arg2 = api.ch.qos.logback.core.util.OptionHelper.getEnv(arg1);
                case 7:
                    return arg2;
            }
        }
    }

    /** setSystemProperties(Lch/qos/logback/core/spi/ContextAware;Ljava/util/Properties;)V */
    public static void setSystemProperties(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Properties) arg2).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.java.util.Properties) arg2).getProperty(o1);
                    api.ch.qos.logback.core.util.OptionHelper.setSystemProperty(arg1, o1, o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** setSystemProperty(Lch/qos/logback/core/spi/ContextAware;Ljava/lang/String;Ljava/lang/String;)V */
    public static void setSystemProperty(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        api.java.lang.System.setProperty(arg2, arg3);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = caughtError;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to set system property [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "]";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAware) arg1).addError(arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** substVars(Ljava/lang/String;Lch/qos/logback/core/spi/PropertyContainer;)Ljava/lang/String; */
    public static Object substVars(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.ch.qos.logback.core.util.OptionHelper.substVars(arg1, arg2, o0);
        return arg1;
    }

    /** substVars(Ljava/lang/String;Lch/qos/logback/core/spi/PropertyContainer;Lch/qos/logback/core/spi/PropertyContainer;)Ljava/lang/String; */
    public static Object substVars$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.ch.qos.logback.core.subst.NodeToStringTransformer.substituteVariable(arg1, arg2, arg3);
                    } catch (caught.api.ch.qos.logback.core.spi.ScanException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg2 = caughtError;
                    arg3 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to parse input [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg3).$init(arg1, arg2);
                    throw (Throwable) arg3;
            }
        }
    }

    /** toBoolean(Ljava/lang/String;Z)Z */
    public static int toBoolean(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    o0 = "true";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    o0 = "false";
                    iA0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 6:
                    return arg2;
            }
        }
    }
}
