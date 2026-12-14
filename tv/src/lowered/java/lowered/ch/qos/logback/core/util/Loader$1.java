package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.Loader$1 */
public final class Loader$1 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()Ljava/lang/Boolean; */
    public static Object run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.RuntimePermission.$allocate();
                        o1 = "getClassLoader";
                        ((api.java.lang.RuntimePermission) o0).$init(o1);
                        api.java.security.AccessController.checkPermission(o0);
                        o0 = api.java.lang.Boolean.TRUE;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.Boolean.FALSE;
                    return o0;
            }
        }
    }

    /** run()Ljava/lang/Object; */
    public static Object run$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.util.Loader$1) self).run();
        return o0;
    }
}
