package lowered.io.sentry.util;

/** DebugMetaPropertiesApplier.java (io.sentry.util.c) */
public final class DebugMetaPropertiesApplier {
    public static String a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/q2;Ljava/util/List;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getBundleIds();
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Properties.class);
                    o1 = "io.sentry.bundle-ids";
                    o0 = ((api.java.util.Properties) o0).getProperty(o1);
                    o1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Bundle IDs found: %s";
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                    if (o0 == null) { block = 2; continue; }
                case 4:
                    o1 = ",";
                    i2 = -1;
                    o0 = ((api.java.lang.String) o0).split(o1, i2);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (i2 >= i1) { block = 2; continue; }
                case 6:
                    o3 = ((Object[]) o0)[i2];
                    ((api.io.sentry.SentryOptions) arg1).addBundleId(o3);
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** b(Lio/sentry/q2;Ljava/util/List;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getProguardUuid();
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Properties.class);
                    o0 = api.io.sentry.util.DebugMetaPropertiesApplier.d(o0);
                    if (o0 == null) { block = 2; continue; }
                case 4:
                    arg2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "Proguard UUID found: %s";
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.io.sentry.ILogger) arg2).c(o1, o2, o3);
                    ((api.io.sentry.SentryOptions) arg1).setProguardUuid(o0);
                case 5:
                    return;
            }
        }
    }

    /** c(Lio/sentry/q2;Ljava/util/List;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    api.io.sentry.util.DebugMetaPropertiesApplier.a(arg1, arg2);
                    api.io.sentry.util.DebugMetaPropertiesApplier.b(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** d(Ljava/util/Properties;)Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "io.sentry.ProguardUuids";
        arg1 = ((api.java.util.Properties) arg1).getProperty(o0);
        return arg1;
    }
}
