package lowered.ch.qos.logback.core.joran.spi;

/** ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry */
public final class DefaultNestedComponentRegistry {
    /** Ljava/util/Map; */
    public Object defaultComponentMap;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry) self).defaultComponentMap = o0;
        return;
    }

    /** oneShotFind(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Class; */
    public static Object oneShotFind(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.joran.spi.HostClassAndPropertyDouble.$allocate();
        ((api.ch.qos.logback.core.joran.spi.HostClassAndPropertyDouble) o0).$init(arg1, arg2);
        arg1 = ((api.ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry) self).defaultComponentMap;
        arg1 = ((api.java.util.Map) arg1).get(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
        return arg1;
    }

    /** add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V */
    public static void add(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.ch.qos.logback.core.joran.spi.HostClassAndPropertyDouble.$allocate();
        o1 = api.java.util.Locale.US;
        arg2 = ((api.java.lang.String) arg2).toLowerCase(o1);
        ((api.ch.qos.logback.core.joran.spi.HostClassAndPropertyDouble) o0).$init(arg1, arg2);
        arg1 = ((api.ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry) self).defaultComponentMap;
        ((api.java.util.Map) arg1).put(o0, arg3);
        return;
    }

    /** findDefaultComponentType(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Class; */
    public static Object findDefaultComponentType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Locale.US;
                    arg2 = ((api.java.lang.String) arg2).toLowerCase(o0);
                case 1:
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    o0 = ((api.ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry) self).oneShotFind(arg1, arg2);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg1 = ((api.java.lang.Class) arg1).getSuperclass();
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
