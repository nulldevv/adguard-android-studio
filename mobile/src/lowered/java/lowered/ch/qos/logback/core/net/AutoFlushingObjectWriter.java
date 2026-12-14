package lowered.ch.qos.logback.core.net;

/** ch.qos.logback.core.net.AutoFlushingObjectWriter */
public final class AutoFlushingObjectWriter {
    /** Ljava/io/ObjectOutputStream; */
    public Object objectOutputStream;
    public int resetFrequency;
    public int writeCounter;

    /** <init>(Ljava/io/ObjectOutputStream;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) self).writeCounter = i0;
        ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) self).objectOutputStream = arg1;
        ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) self).resetFrequency = arg2;
        return;
    }

    /** preventMemoryLeak()V */
    public static void preventMemoryLeak(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) self).writeCounter;
                    i0 = i0 + 1;
                    ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) self).writeCounter = i0;
                    i1 = ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) self).resetFrequency;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) self).objectOutputStream;
                    ((api.java.io.ObjectOutputStream) o0).reset();
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) self).writeCounter = i0;
                case 2:
                    return;
            }
        }
    }

    /** write(Ljava/lang/Object;)V */
    public static void write(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) self).objectOutputStream;
        ((api.java.io.ObjectOutputStream) o0).writeObject(arg1);
        arg1 = ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) self).objectOutputStream;
        ((api.java.io.ObjectOutputStream) arg1).flush();
        ((api.ch.qos.logback.core.net.AutoFlushingObjectWriter) self).preventMemoryLeak();
        return;
    }
}
