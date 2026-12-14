package lowered.ch.qos.logback.core.android;

/** ch.qos.logback.core.android.SystemPropertiesProxy */
public final class SystemPropertiesProxy {
    /** Lch/qos/logback/core/android/SystemPropertiesProxy; */
    public static Object SINGLETON;
    /** Ljava/lang/Class; */
    public Object SystemProperties;
    /** Ljava/lang/reflect/Method; */
    public Object getBoolean;
    /** Ljava/lang/reflect/Method; */
    public Object getString;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.ch.qos.logback.core.android.SystemPropertiesProxy.$allocate();
        i1 = 0;
        o1 = null;
        ((api.ch.qos.logback.core.android.SystemPropertiesProxy) o0).$init(o1);
        api.ch.qos.logback.core.android.SystemPropertiesProxy.SINGLETON = o0;
        return;
    }

    /** <init>(Ljava/lang/ClassLoader;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                case 1:
                    try {
                        ((api.ch.qos.logback.core.android.SystemPropertiesProxy) self).setClassLoader(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }

    /** getInstance()Lch/qos/logback/core/android/SystemPropertiesProxy; */
    public static Object getInstance() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.android.SystemPropertiesProxy.SINGLETON;
        return o0;
    }

    /** get(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object get(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.SystemPropertiesProxy) self).SystemProperties;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    o2 = ((api.ch.qos.logback.core.android.SystemPropertiesProxy) self).getString;
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    try {
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                        arg1 = ((api.java.lang.reflect.Method) o2).invoke(o0, arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    o1 = arg1;
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    block = 11; continue;
                case 6:
                    if (o1 == null) { block = 10; continue; }
                case 7:
                    iA1 = ((api.java.lang.String) o1).length();
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg2 = o1;
                case 10:
                    return arg2;
                case 11:
                    throw (Throwable) arg1;
                case 12:
                    return o1;
            }
        }
    }

    /** getBoolean(Ljava/lang/String;Z)Ljava/lang/Boolean; */
    public static Object getBoolean(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.SystemPropertiesProxy) self).SystemProperties;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.android.SystemPropertiesProxy) self).getBoolean;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = api.java.lang.Boolean.valueOf(arg2);
                case 4:
                    try {
                        o1 = ((api.ch.qos.logback.core.android.SystemPropertiesProxy) self).getBoolean;
                        o2 = ((api.ch.qos.logback.core.android.SystemPropertiesProxy) self).SystemProperties;
                        oA2 = api.java.lang.Boolean.valueOf(arg2);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) oA2};
                        arg1 = ((api.java.lang.reflect.Method) o1).invoke(o2, arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    o0 = arg1;
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    block = 8; continue;
                case 7:
                    return o0;
                case 8:
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.lang.Boolean.valueOf(arg2);
                    return arg1;
            }
        }
    }

    /** setClassLoader(Ljava/lang/ClassLoader;)V */
    public static void setClassLoader(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) self).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getClassLoader();
                case 2:
                    o0 = "android.os.SystemProperties";
                    arg1 = ((api.java.lang.ClassLoader) arg1).loadClass(o0);
                    ((api.ch.qos.logback.core.android.SystemPropertiesProxy) self).SystemProperties = arg1;
                    o0 = "get";
                    o1 = api.java.lang.String.class;
                    o2 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o1};
                    arg1 = ((api.java.lang.Class) arg1).getMethod(o0, o2);
                    ((api.ch.qos.logback.core.android.SystemPropertiesProxy) self).getString = arg1;
                    arg1 = ((api.ch.qos.logback.core.android.SystemPropertiesProxy) self).SystemProperties;
                    o0 = api.java.lang.Boolean.TYPE;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o0};
                    o1 = "getBoolean";
                    arg1 = ((api.java.lang.Class) arg1).getMethod(o1, o0);
                    ((api.ch.qos.logback.core.android.SystemPropertiesProxy) self).getBoolean = arg1;
                    return;
            }
        }
    }
}
