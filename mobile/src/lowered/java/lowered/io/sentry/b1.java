package lowered.io.sentry;

/** io.sentry.b1 */
public final class b1 {
    /** Ljava/net/URL; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;

    /** <init>(Ljava/lang/String;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = "url is required";
                    api.io.sentry.util.p.c(arg1, o0);
                    o0 = "headers is required";
                    api.io.sentry.util.p.c(arg2, o0);
                case 1:
                    try {
                        arg1 = api.java.net.URI.create(arg1);
                        arg1 = ((api.java.net.URI) arg1).toURL();
                        ((api.io.sentry.b1) self).a = arg1;
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.io.sentry.b1) self).b = arg2;
                    return;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Failed to compose the Sentry\'s server URL.";
                    ((api.java.lang.IllegalArgumentException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.b1) self).b;
        return o0;
    }

    /** b()Ljava/net/URL; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.b1) self).a;
        return o0;
    }
}
