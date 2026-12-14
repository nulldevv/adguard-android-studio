package lowered.io.sentry.util;

/** io.sentry.util.d */
public final class d {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "throwable cannot be null";
                    api.io.sentry.util.p.c(arg1, o0);
                case 1:
                    o0 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o0 == arg1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    block = 1; continue;
                case 4:
                    return arg1;
            }
        }
    }
}
