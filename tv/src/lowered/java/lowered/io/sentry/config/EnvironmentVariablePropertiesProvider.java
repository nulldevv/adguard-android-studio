package lowered.io.sentry.config;

/** EnvironmentVariablePropertiesProvider.java (io.sentry.config.d) */
public final class EnvironmentVariablePropertiesProvider {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)Ljava/util/Map; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = ((api.io.sentry.config.EnvironmentVariablePropertiesProvider) self).g(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "_";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    o1 = api.java.lang.System.getenv();
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = ((api.java.lang.String) o3).startsWith(arg1);
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o4 = "\"";
                    o2 = api.io.sentry.util.StringUtils.g(o2, o4);
                    if (o2 == null) { block = 1; continue; }
                case 4:
                    i4 = ((api.java.lang.String) arg1).length();
                    o3 = ((api.java.lang.String) o3).substring(i4);
                    o4 = api.java.util.Locale.ROOT;
                    o3 = ((api.java.lang.String) o3).toLowerCase(o4);
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "SENTRY_";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ".";
        o2 = "_";
        arg1 = ((api.java.lang.String) arg1).replace(o1, o2);
        o1 = "-";
        arg1 = ((api.java.lang.String) arg1).replace(o1, o2);
        o1 = api.java.util.Locale.ROOT;
        arg1 = ((api.java.lang.String) arg1).toUpperCase(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** getProperty(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.io.sentry.config.EnvironmentVariablePropertiesProvider) self).g(arg1);
        arg1 = api.java.lang.System.getenv(arg1);
        o0 = "\"";
        arg1 = api.io.sentry.util.StringUtils.g(arg1, o0);
        return arg1;
    }
}
