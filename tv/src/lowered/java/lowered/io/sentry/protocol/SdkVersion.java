package lowered.io.sentry.protocol;

/** SdkVersion.java (io.sentry.protocol.p) */
public final class SdkVersion {
    public String e;
    public String i;
    /** Ljava/util/Set; */
    public Object j;
    /** Ljava/util/Set; */
    public Object k;
    /** Ljava/util/Map; */
    public Object l;

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "name is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.io.sentry.protocol.SdkVersion) self).e = arg1;
        arg1 = "version is required.";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.io.sentry.protocol.SdkVersion) self).i = arg1;
        return;
    }

    /** a(Lio/sentry/protocol/p;Ljava/util/Set;)Ljava/util/Set; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SdkVersion) arg1).j = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/p;Ljava/util/Set;)Ljava/util/Set; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SdkVersion) arg1).k = arg2;
        return arg2;
    }

    /** k(Lio/sentry/protocol/p;Ljava/lang/String;Ljava/lang/String;)Lio/sentry/protocol/p; */
    public static Object k(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name is required.";
                    api.io.sentry.util.Objects.c(arg2, o0);
                    o0 = "version is required.";
                    api.io.sentry.util.Objects.c(arg3, o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.protocol.SdkVersion.$allocate();
                    ((api.io.sentry.protocol.SdkVersion) arg1).$init(arg2, arg3);
                    block = 3; continue;
                case 2:
                    ((api.io.sentry.protocol.SdkVersion) arg1).h(arg2);
                    ((api.io.sentry.protocol.SdkVersion) arg1).j(arg3);
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/lang/String;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.SentryIntegrationPackageStorage.c();
        ((api.io.sentry.SentryIntegrationPackageStorage) o0).b(arg1, arg2);
        return;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.protocol.SdkVersion) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.io.sentry.SentryIntegrationPackageStorage.c();
                    o0 = ((api.io.sentry.SentryIntegrationPackageStorage) o0).d();
                case 3:
                    return o0;
            }
        }
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SdkVersion) self).e;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 10; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.io.sentry.protocol.SdkVersion.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.protocol.SdkVersion.class);
                    o2 = ((api.io.sentry.protocol.SdkVersion) self).e;
                    o3 = ((api.io.sentry.protocol.SdkVersion) arg1).e;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.io.sentry.protocol.SdkVersion) self).i;
                    arg1 = ((api.io.sentry.protocol.SdkVersion) arg1).i;
                    iA1 = ((api.java.lang.String) o2).$equals(arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i1;
                case 9:
                    return i0;
                case 10:
                    return i1;
            }
        }
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.protocol.SdkVersion) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.io.sentry.SentryIntegrationPackageStorage.c();
                    o0 = ((api.io.sentry.SentryIntegrationPackageStorage) o0).e();
                case 3:
                    return o0;
            }
        }
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SdkVersion) self).i;
        return o0;
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "name is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.io.sentry.protocol.SdkVersion) self).e = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.protocol.SdkVersion) self).e;
        o1 = ((api.io.sentry.protocol.SdkVersion) self).i;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** i(Ljava/util/Map;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SdkVersion) self).l = arg1;
        return;
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "version is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.io.sentry.protocol.SdkVersion) self).i = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SdkVersion) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "version";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SdkVersion) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = ((api.io.sentry.protocol.SdkVersion) self).f();
                    o1 = ((api.io.sentry.protocol.SdkVersion) self).d();
                    i2 = ((api.java.util.Set) o0).isEmpty();
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    o2 = "packages";
                    o2 = ((api.io.sentry.ObjectWriter) arg1).n(o2);
                    ((api.io.sentry.ObjectWriter) o2).g(arg2, o0);
                case 2:
                    i0 = ((api.java.util.Set) o1).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "integrations";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.SdkVersion) self).l;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.SdkVersion) self).l;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 6; continue;
                case 8:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }
}
