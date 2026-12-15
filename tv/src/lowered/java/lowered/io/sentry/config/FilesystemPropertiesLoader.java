package lowered.io.sentry.config;

/** FilesystemPropertiesLoader.java (io.sentry.config.e) */
public final class FilesystemPropertiesLoader {
    public String a;
    /** Lio/sentry/ILogger; */
    public Object b;

    /** <init>(Ljava/lang/String;Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.config.FilesystemPropertiesLoader) self).a = arg1;
        ((api.io.sentry.config.FilesystemPropertiesLoader) self).b = arg2;
        return;
    }

    /** a()Ljava/util/Properties; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.io.File.$allocate();
                        o2 = ((api.io.sentry.config.FilesystemPropertiesLoader) self).a;
                        ((api.java.io.File) o1).$init(o2);
                        i2 = ((api.java.io.File) o1).isFile();
                        if (i2 == 0) { block = 14; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.io.File) o1).canRead();
                        if (i2 == 0) { block = 14; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o2 = api.java.io.BufferedInputStream.$allocate();
                        o3 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o3).$init(o1);
                        ((api.java.io.BufferedInputStream) o2).$init(o3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o1 = api.java.util.Properties.$allocate();
                        ((api.java.util.Properties) o1).$init();
                        ((api.java.util.Properties) o1).load(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        ((api.java.io.InputStream) o2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return o1;
                case 7:
                    o1 = caughtError;
                    block = 15; continue;
                case 8:
                    o1 = caughtError;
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
                        ((api.java.lang.Throwable) o1).addSuppressed(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        throw (Throwable) o1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    return o0;
                case 15:
                    o2 = ((api.io.sentry.config.FilesystemPropertiesLoader) self).b;
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = ((api.io.sentry.config.FilesystemPropertiesLoader) self).a;
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = "Failed to load Sentry configuration from file: %s";
                    ((api.io.sentry.ILogger) o2).a(o3, o1, o5, o4);
                    return o0;
            }
        }
    }
}
