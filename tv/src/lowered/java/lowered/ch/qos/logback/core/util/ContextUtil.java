package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.ContextUtil */
public final class ContextUtil {

    /** <init>(Lch/qos/logback/core/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).setContext(arg1);
        return;
    }

    /** getFilenameCollisionMap(Lch/qos/logback/core/Context;)Ljava/util/Map; */
    public static Object getFilenameCollisionMap(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = "FA_FILENAME_COLLISION_MAP";
                    arg1 = ((api.ch.qos.logback.core.Context) arg1).getObject(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    return arg1;
            }
        }
    }

    /** getFilenamePatternCollisionMap(Lch/qos/logback/core/Context;)Ljava/util/Map; */
    public static Object getFilenamePatternCollisionMap(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = "RFA_FILENAME_PATTERN_COLLISION_MAP";
                    arg1 = ((api.ch.qos.logback.core.Context) arg1).getObject(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    return arg1;
            }
        }
    }

    /** addHostNameAsProperty()V */
    public static void addHostNameAsProperty(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
        o1 = "HOSTNAME";
        o2 = "localhost";
        ((api.ch.qos.logback.core.Context) o0).putProperty(o1, o2);
        return;
    }

    /** addProperties(Ljava/util/Properties;)V */
    public static void addProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.util.Properties) arg1).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o3 = ((api.java.util.Properties) arg1).getProperty(o1);
                    ((api.ch.qos.logback.core.Context) o2).putProperty(o1, o3);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }
}
