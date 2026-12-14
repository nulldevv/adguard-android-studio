package lowered.ch.qos.logback.core.net;

/** ch.qos.logback.core.net.ObjectWriterFactory */
public final class ObjectWriterFactory {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** newAutoFlushingObjectWriter(Ljava/io/OutputStream;)Lch/qos/logback/core/net/AutoFlushingObjectWriter; */
    public static Object newAutoFlushingObjectWriter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = api.ch.qos.logback.core.net.AutoFlushingObjectWriter.$allocate();
        o1 = api.java.io.ObjectOutputStream.$allocate();
        ((api.java.io.ObjectOutputStream) o1).$init(arg1);
        iA1 = 70;
        ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) o0).$init(o1, iA1);
        return o0;
    }
}
