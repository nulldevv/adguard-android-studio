package lowered.io.sentry.metrics;

/** io.sentry.metrics.a */
public final class a {
    /** Ljava/nio/charset/Charset; */
    public static Object b;
    /** Ljava/util/Map; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.metrics.a.b = o0;
        return;
    }

    /** <init>(Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.metrics.a) self).a = arg1;
        return;
    }

    /** a()[B */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.io.sentry.metrics.a) self).a;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Long.class);
                    l3 = ((api.java.lang.Long) o3).longValue();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map.class);
                    o2 = ((api.java.util.Map) o2).values();
                    api.io.sentry.metrics.h.a(l3, o2, o0);
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.io.sentry.metrics.a.b;
                    o0 = ((api.java.lang.String) o0).getBytes(o1);
                    return o0;
            }
        }
    }
}
