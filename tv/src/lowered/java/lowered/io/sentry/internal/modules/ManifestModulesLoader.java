package lowered.io.sentry.internal.modules;

/** ManifestModulesLoader.java (io.sentry.internal.modules.c) */
public final class ManifestModulesLoader {
    /** Ljava/util/regex/Pattern; */
    public Object d;
    /** Ljava/util/regex/Pattern; */
    public Object e;
    /** Ljava/lang/ClassLoader; */
    public Object f;

    /** <init>(Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.internal.modules.ManifestModulesLoader.class;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        ((api.io.sentry.internal.modules.ManifestModulesLoader) self).$init(o0, arg1);
        return;
    }

    /** <init>(Ljava/lang/ClassLoader;Lio/sentry/ILogger;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.internal.modules.ModulesLoader) self).$init(arg2);
        arg2 = ".*/(.+)!/META-INF/MANIFEST.MF";
        arg2 = api.java.util.regex.Pattern.compile(arg2);
        ((api.io.sentry.internal.modules.ManifestModulesLoader) self).d = arg2;
        arg2 = "(.*?)-(\\d+\\.\\d+.*).jar";
        arg2 = api.java.util.regex.Pattern.compile(arg2);
        ((api.io.sentry.internal.modules.ManifestModulesLoader) self).e = arg2;
        arg1 = api.io.sentry.util.ClassLoaderUtils.a(arg1);
        ((api.io.sentry.internal.modules.ManifestModulesLoader) self).f = arg1;
        return;
    }

    /** b()Ljava/util/Map; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.io.sentry.internal.modules.ManifestModulesLoader) self).e();
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.internal.modules.ManifestModulesLoader$a.class);
                    o3 = api.io.sentry.internal.modules.ManifestModulesLoader$a.a(o2);
                    o2 = api.io.sentry.internal.modules.ManifestModulesLoader$a.b(o2);
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** d(Ljava/lang/String;)Lio/sentry/internal/modules/c$a; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.io.sentry.internal.modules.ManifestModulesLoader) self).e;
                    arg1 = ((api.java.util.regex.Pattern) o1).matcher(arg1);
                    i1 = ((api.java.util.regex.Matcher) arg1).matches();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.java.util.regex.Matcher) arg1).groupCount();
                    i2 = 2;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    o0 = ((api.java.util.regex.Matcher) arg1).group(i0);
                    arg1 = ((api.java.util.regex.Matcher) arg1).group(i2);
                    o1 = api.io.sentry.internal.modules.ManifestModulesLoader$a.$allocate();
                    ((api.io.sentry.internal.modules.ManifestModulesLoader$a) o1).$init(o0, arg1);
                    return o1;
                case 5:
                    return o0;
            }
        }
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 1:
                    try {
                        o1 = ((api.io.sentry.internal.modules.ManifestModulesLoader) self).f;
                        o2 = "META-INF/MANIFEST.MF";
                        o1 = ((api.java.lang.ClassLoader) o1).getResources(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Enumeration) o1).hasMoreElements();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Enumeration) o1).nextElement();
                        o2 = bridge.Runtime.cast(o2, api.java.net.URL.class);
                        o2 = ((api.io.sentry.internal.modules.ManifestModulesLoader) self).f(o2);
                        o2 = ((api.io.sentry.internal.modules.ManifestModulesLoader) self).d(o2);
                        if (o2 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.java.util.List) o0).add(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    o1 = caughtError;
                    o2 = ((api.io.sentry.internal.modules.ModulesLoader) self).a;
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = "Unable to detect modules via manifest files.";
                    ((api.io.sentry.ILogger) o2).b(o3, o4, o1);
                case 7:
                    return o0;
            }
        }
    }

    /** f(Ljava/net/URL;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.net.URL) arg1).$toString();
                    o0 = ((api.io.sentry.internal.modules.ManifestModulesLoader) self).d;
                    arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    i0 = ((api.java.util.regex.Matcher) arg1).matches();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.regex.Matcher) arg1).groupCount();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.util.regex.Matcher) arg1).group(i1);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
