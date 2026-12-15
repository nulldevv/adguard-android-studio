package lowered.androidx.work;

/** Logger.java (androidx.work.Logger) */
public abstract class Logger {
    public static final int MAX_PREFIXED_TAG_LENGTH = 20;
    public static final int MAX_TAG_LENGTH = 23;
    public static final String TAG_PREFIX = "WM-";
    /** Ljava/lang/Object; */
    public static Object sLock;
    /** Landroidx/work/Logger; */
    public static volatile Object sLogger;

    /** debug(Ljava/lang/String;Ljava/lang/String;)V */
    public abstract void debug(String arg1, String arg2);

    /** debug(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void debug$(String arg1, String arg2, Object arg3);

    /** error(Ljava/lang/String;Ljava/lang/String;)V */
    public abstract void error(String arg1, String arg2);

    /** error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void error$(String arg1, String arg2, Object arg3);

    /** info(Ljava/lang/String;Ljava/lang/String;)V */
    public abstract void info(String arg1, String arg2);

    /** info(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void info$(String arg1, String arg2, Object arg3);

    /** verbose(Ljava/lang/String;Ljava/lang/String;)V */
    public abstract void verbose(String arg1, String arg2);

    /** verbose(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void verbose$(String arg1, String arg2, Object arg3);

    /** warning(Ljava/lang/String;Ljava/lang/String;)V */
    public abstract void warning(String arg1, String arg2);

    /** warning(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void warning$(String arg1, String arg2, Object arg3);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.work.Logger.sLock = o0;
        return;
    }

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** get()Landroidx/work/Logger; */
    public static Object get() throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.Logger.sLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.work.Logger.sLogger;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.work.Logger$LogcatLogger.$allocate();
                        i2 = 3;
                        ((api.androidx.work.Logger$LogcatLogger) o1).$init(i2);
                        api.androidx.work.Logger.sLogger = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.work.Logger.sLogger;
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** setLogger(Landroidx/work/Logger;)V */
    public static void setLogger(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.Logger.sLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        api.androidx.work.Logger.sLogger = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** tagWithPrefix(Ljava/lang/String;)Ljava/lang/String; */
    public static Object tagWithPrefix(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = 23;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    o2 = "WM-";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = api.androidx.work.Logger.MAX_PREFIXED_TAG_LENGTH;
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.lang.String) arg1).substring(i0, i2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    block = 3; continue;
                case 2:
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                case 3:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }
}
