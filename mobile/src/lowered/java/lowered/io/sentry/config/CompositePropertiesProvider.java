package lowered.io.sentry.config;

/** CompositePropertiesProvider.java (io.sentry.config.c) */
public final class CompositePropertiesProvider {
    /** Ljava/util/List; */
    public Object a;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.config.CompositePropertiesProvider) self).a = arg1;
        return;
    }

    /** a(Ljava/lang/String;)Ljava/util/Map; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    o1 = ((api.io.sentry.config.CompositePropertiesProvider) self).a;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.config.PropertiesProvider.class);
                    o2 = ((api.io.sentry.config.PropertiesProvider) o2).a(arg1);
                    ((api.java.util.Map) o0).putAll(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** getProperty(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.config.CompositePropertiesProvider) self).a;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.config.PropertiesProvider.class);
                    o1 = ((api.io.sentry.config.PropertiesProvider) o1).getProperty(arg1);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
