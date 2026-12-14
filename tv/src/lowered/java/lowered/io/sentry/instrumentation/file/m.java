package lowered.io.sentry.instrumentation.file;

/** io.sentry.instrumentation.file.m */
public final class m {

    /** <init>(Ljava/io/File;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.instrumentation.file.l.$allocate();
        ((api.io.sentry.instrumentation.file.l) o0).$init$2(arg1);
        ((api.java.io.OutputStreamWriter) self).$init(o0);
        return;
    }
}
