package lowered.io.sentry.android.core.internal.debugmeta;

/** AssetsDebugMetaLoader.java (io.sentry.android.core.internal.debugmeta.a) */
public final class AssetsDebugMetaLoader {
    /** Landroid/content/Context; */
    public Object a;
    /** Lio/sentry/ILogger; */
    public Object b;

    /** <init>(Landroid/content/Context;Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        ((api.io.sentry.android.core.internal.debugmeta.AssetsDebugMetaLoader) self).a = arg1;
        ((api.io.sentry.android.core.internal.debugmeta.AssetsDebugMetaLoader) self).b = arg2;
        return;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.debugmeta.AssetsDebugMetaLoader) self).a;
                    o0 = ((api.android.content.Context) o0).getAssets();
                case 1:
                    try {
                        o1 = api.java.io.BufferedInputStream.$allocate();
                        o2 = api.io.sentry.util.DebugMetaPropertiesApplier.a;
                        o0 = ((api.android.content.res.AssetManager) o0).open(o2);
                        ((api.java.io.BufferedInputStream) o1).$init(o0);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o0 = api.java.util.Properties.$allocate();
                        ((api.java.util.Properties) o0).$init();
                        ((api.java.util.Properties) o0).load(o1);
                        o0 = api.java.util.Collections.singletonList(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return o0;
                case 5:
                    o0 = caughtError;
                    block = 14; continue;
                case 6:
                    o0 = caughtError;
                    block = 15; continue;
                case 7:
                    o0 = caughtError;
                    block = 16; continue;
                case 8:
                    o0 = caughtError;
                case 9:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 13; continue;
                case 11:
                    o1 = caughtError;
                case 12:
                    try {
                        ((api.java.lang.Throwable) o0).addSuppressed(o1);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        throw (Throwable) o0;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    o1 = ((api.io.sentry.android.core.internal.debugmeta.AssetsDebugMetaLoader) self).b;
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = api.io.sentry.util.DebugMetaPropertiesApplier.a;
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o4 = "%s file is malformed.";
                    ((api.io.sentry.ILogger) o1).a(o2, o0, o4, o3);
                    block = 17; continue;
                case 15:
                    o1 = ((api.io.sentry.android.core.internal.debugmeta.AssetsDebugMetaLoader) self).b;
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error getting Proguard UUIDs.";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                    block = 17; continue;
                case 16:
                    o1 = ((api.io.sentry.android.core.internal.debugmeta.AssetsDebugMetaLoader) self).b;
                    o2 = api.io.sentry.SentryLevel.INFO;
                    o3 = api.io.sentry.util.DebugMetaPropertiesApplier.a;
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o4 = "%s file was not found.";
                    ((api.io.sentry.ILogger) o1).a(o2, o0, o4, o3);
                case 17:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }
}
