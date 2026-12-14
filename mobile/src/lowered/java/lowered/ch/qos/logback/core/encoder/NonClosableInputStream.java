package lowered.ch.qos.logback.core.encoder;

/** ch.qos.logback.core.encoder.NonClosableInputStream */
public final class NonClosableInputStream {

    /** <init>(Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.io.FilterInputStream) self).$init(arg1);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        return;
    }

    /** realClose()V */
    public static void realClose(Object self) throws Throwable {
        ((api.java.io.FilterInputStream) self).$parent$close();
        return;
    }
}
