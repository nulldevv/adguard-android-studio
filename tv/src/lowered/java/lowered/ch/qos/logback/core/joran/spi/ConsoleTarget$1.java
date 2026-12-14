package lowered.ch.qos.logback.core.joran.spi;

/** ch.qos.logback.core.joran.spi.ConsoleTarget$1 */
public final class ConsoleTarget$1 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.io.OutputStream) self).$init();
        return;
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.System.out;
        ((api.java.io.PrintStream) o0).flush();
        return;
    }

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.System.out;
        ((api.java.io.PrintStream) o0).write(arg1);
        return;
    }

    /** write([B)V */
    public static void write$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.System.out;
        ((api.java.io.PrintStream) o0).write(arg1);
        return;
    }

    /** write([BII)V */
    public static void write$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.System.out;
        ((api.java.io.PrintStream) o0).write(arg1, arg2, arg3);
        return;
    }
}
