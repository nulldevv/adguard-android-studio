package lowered.io.sentry.config;

/** PropertiesProviderFactory.java (io.sentry.config.g) */
public final class PropertiesProviderFactory {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lio/sentry/config/f; */
    public static Object a() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.SystemOutLogger.$allocate();
                    ((api.io.sentry.SystemOutLogger) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = api.io.sentry.config.SystemPropertyPropertiesProvider.$allocate();
                    ((api.io.sentry.config.SystemPropertyPropertiesProvider) o2).$init();
                    ((api.java.util.List) o1).add(o2);
                    o2 = api.io.sentry.config.EnvironmentVariablePropertiesProvider.$allocate();
                    ((api.io.sentry.config.EnvironmentVariablePropertiesProvider) o2).$init();
                    ((api.java.util.List) o1).add(o2);
                    o2 = "sentry.properties.file";
                    o2 = api.java.lang.System.getProperty(o2);
                    if (o2 == null) { block = 3; continue; }
                case 1:
                    o3 = api.io.sentry.config.FilesystemPropertiesLoader.$allocate();
                    ((api.io.sentry.config.FilesystemPropertiesLoader) o3).$init(o2, o0);
                    o2 = ((api.io.sentry.config.FilesystemPropertiesLoader) o3).a();
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o3 = api.io.sentry.config.SimplePropertiesProvider.$allocate();
                    ((api.io.sentry.config.SimplePropertiesProvider) o3).$init(o2);
                    ((api.java.util.List) o1).add(o3);
                case 3:
                    o2 = "SENTRY_PROPERTIES_FILE";
                    o2 = api.java.lang.System.getenv(o2);
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    o3 = api.io.sentry.config.FilesystemPropertiesLoader.$allocate();
                    ((api.io.sentry.config.FilesystemPropertiesLoader) o3).$init(o2, o0);
                    o2 = ((api.io.sentry.config.FilesystemPropertiesLoader) o3).a();
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o3 = api.io.sentry.config.SimplePropertiesProvider.$allocate();
                    ((api.io.sentry.config.SimplePropertiesProvider) o3).$init(o2);
                    ((api.java.util.List) o1).add(o3);
                case 6:
                    o2 = api.io.sentry.config.ClasspathPropertiesLoader.$allocate();
                    ((api.io.sentry.config.ClasspathPropertiesLoader) o2).$init(o0);
                    o2 = ((api.io.sentry.config.ClasspathPropertiesLoader) o2).a();
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o3 = api.io.sentry.config.SimplePropertiesProvider.$allocate();
                    ((api.io.sentry.config.SimplePropertiesProvider) o3).$init(o2);
                    ((api.java.util.List) o1).add(o3);
                case 8:
                    o2 = api.io.sentry.config.FilesystemPropertiesLoader.$allocate();
                    o3 = "sentry.properties";
                    ((api.io.sentry.config.FilesystemPropertiesLoader) o2).$init(o3, o0);
                    o0 = ((api.io.sentry.config.FilesystemPropertiesLoader) o2).a();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o2 = api.io.sentry.config.SimplePropertiesProvider.$allocate();
                    ((api.io.sentry.config.SimplePropertiesProvider) o2).$init(o0);
                    ((api.java.util.List) o1).add(o2);
                case 10:
                    o0 = api.io.sentry.config.CompositePropertiesProvider.$allocate();
                    ((api.io.sentry.config.CompositePropertiesProvider) o0).$init(o1);
                    return o0;
            }
        }
    }
}
