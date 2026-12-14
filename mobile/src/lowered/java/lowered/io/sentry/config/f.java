package lowered.io.sentry.config;

/** io.sentry.config.f */
public abstract class f {

    /** a(Ljava/lang/String;)Ljava/util/Map; */
    public abstract Object a(String arg1);

    /** getProperty(Ljava/lang/String;)Ljava/lang/String; */
    public abstract String getProperty(String arg1);

    /** b(Ljava/lang/String;)Ljava/lang/Boolean; */
    public static Object b(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.config.f) self).getProperty(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Boolean.valueOf(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/Long; */
    public static Object c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.config.f) self).getProperty(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    try {
                        arg1 = api.java.lang.Long.valueOf(arg1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;)Ljava/lang/Double; */
    public static Object d(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.config.f) self).getProperty(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    try {
                        arg1 = api.java.lang.Double.valueOf(arg1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.config.f) self).getProperty(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = arg1;
                case 2:
                    return arg2;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/util/List; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.config.f) self).getProperty(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ",";
                    arg1 = ((api.java.lang.String) arg1).split(o0);
                    arg1 = api.java.util.Arrays.asList(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = api.java.util.Collections.emptyList();
                case 3:
                    return arg1;
            }
        }
    }
}
