package lowered.io.sentry.android.core.internal.modules;

/** AssetsModulesLoader.java (io.sentry.android.core.internal.modules.a) */
public final class AssetsModulesLoader {
    /** Landroid/content/Context; */
    public Object d;

    /** <init>(Landroid/content/Context;Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.internal.modules.ModulesLoader) self).$init(arg2);
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        ((api.io.sentry.android.core.internal.modules.AssetsModulesLoader) self).d = arg1;
        return;
    }

    /** b()Ljava/util/Map; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sentry-external-modules.txt";
                    o1 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o1).$init();
                case 1:
                    try {
                        o2 = ((api.io.sentry.android.core.internal.modules.AssetsModulesLoader) self).d;
                        o2 = ((api.android.content.Context) o2).getAssets();
                        o2 = ((api.android.content.res.AssetManager) o2).open(o0);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.io.sentry.internal.modules.ModulesLoader) self).c(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    if (o2 == null) { block = 7; continue; }
                case 4:
                    try {
                        ((api.java.io.InputStream) o2).close();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    block = 14; continue;
                case 7:
                    return o3;
                case 8:
                    o3 = caughtError;
                    if (o2 == null) { block = 13; continue; }
                case 9:
                    try {
                        ((api.java.io.InputStream) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 13; continue;
                case 11:
                    o2 = caughtError;
                case 12:
                    try {
                        ((api.java.lang.Throwable) o3).addSuppressed(o2);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        throw (Throwable) o3;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    o2 = ((api.io.sentry.internal.modules.ModulesLoader) self).a;
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = "Error extracting modules.";
                    ((api.io.sentry.ILogger) o2).b(o3, o4, o0);
                    block = 16; continue;
                case 15:
                    o2 = ((api.io.sentry.internal.modules.ModulesLoader) self).a;
                    o3 = api.io.sentry.SentryLevel.INFO;
                    o4 = "%s file was not found.";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.io.sentry.ILogger) o2).c(o3, o4, o0);
                case 16:
                    return o1;
            }
        }
    }
}
