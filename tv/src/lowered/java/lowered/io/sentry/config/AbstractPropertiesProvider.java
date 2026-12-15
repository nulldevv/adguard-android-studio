package lowered.io.sentry.config;

/** AbstractPropertiesProvider.java (io.sentry.config.a) */
public final class AbstractPropertiesProvider {
    public String a;
    /** Ljava/util/Properties; */
    public Object b;

    /** <init>(Ljava/lang/String;Ljava/util/Properties;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "prefix is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.io.sentry.config.AbstractPropertiesProvider) self).a = arg1;
        arg1 = "properties are required";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Properties.class);
        ((api.io.sentry.config.AbstractPropertiesProvider) self).b = arg1;
        return;
    }

    /** <init>(Ljava/util/Properties;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "";
        ((api.io.sentry.config.AbstractPropertiesProvider) self).$init(o0, arg1);
        return;
    }

    /** a(Ljava/lang/String;)Ljava/util/Map; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.io.sentry.config.AbstractPropertiesProvider) self).a;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ".";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.io.sentry.config.AbstractPropertiesProvider) self).b;
                    o1 = ((api.java.util.Properties) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    o3 = ((api.java.util.Map$Entry) o2).getValue();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = ((api.java.lang.String) o3).startsWith(arg1);
                    if (i4 == 0) { block = 1; continue; }
                case 5:
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o4 = "\"";
                    o2 = api.io.sentry.util.StringUtils.g(o2, o4);
                    i4 = ((api.java.lang.String) arg1).length();
                    o3 = ((api.java.lang.String) o3).substring(i4);
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** getProperty(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.io.sentry.config.AbstractPropertiesProvider) self).b;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = ((api.io.sentry.config.AbstractPropertiesProvider) self).a;
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        arg1 = ((api.java.util.Properties) o0).getProperty(arg1);
        o0 = "\"";
        arg1 = api.io.sentry.util.StringUtils.g(arg1, o0);
        return arg1;
    }
}
