package lowered.ch.qos.logback.core.recovery;

/** ch.qos.logback.core.recovery.ResilientFileOutputStream */
public final class ResilientFileOutputStream {
    /** Ljava/io/File; */
    public Object file;
    /** Ljava/io/FileOutputStream; */
    public Object fos;

    /** <init>(Ljava/io/File;ZJ)V */
    public static void initialize(Object self, Object arg1, int arg2, long arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0, iA3 = 0;
        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).$init();
        ((api.ch.qos.logback.core.recovery.ResilientFileOutputStream) self).file = arg1;
        o0 = api.java.io.FileOutputStream.$allocate();
        ((api.java.io.FileOutputStream) o0).$init(arg1, arg2);
        arg1 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.b(o0, arg1, arg2);
        ((api.ch.qos.logback.core.recovery.ResilientFileOutputStream) self).fos = arg1;
        arg1 = api.java.io.BufferedOutputStream.$allocate();
        oA2 = ((api.ch.qos.logback.core.recovery.ResilientFileOutputStream) self).fos;
        iA3 = (int) arg3;
        ((api.java.io.BufferedOutputStream) arg1).$init(oA2, iA3);
        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).os = arg1;
        iA1 = 1;
        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).presumedClean = iA1;
        return;
    }

    /** getChannel()Ljava/nio/channels/FileChannel; */
    public static Object getChannel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).os;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.recovery.ResilientFileOutputStream) self).fos;
                    o0 = ((api.java.io.FileOutputStream) o0).getChannel();
                    return o0;
            }
        }
    }

    /** getDescription()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "file [";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.core.recovery.ResilientFileOutputStream) self).file;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** getFile()Ljava/io/File; */
    public static Object getFile(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.recovery.ResilientFileOutputStream) self).file;
        return o0;
    }

    /** openNewOutputStream()Ljava/io/OutputStream; */
    public static Object openNewOutputStream(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.java.io.FileOutputStream.$allocate();
        o1 = ((api.ch.qos.logback.core.recovery.ResilientFileOutputStream) self).file;
        i2 = 1;
        ((api.java.io.FileOutputStream) o0).$init(o1, i2);
        o0 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.b(o0, o1, i2);
        ((api.ch.qos.logback.core.recovery.ResilientFileOutputStream) self).fos = o0;
        o0 = api.java.io.BufferedOutputStream.$allocate();
        o1 = ((api.ch.qos.logback.core.recovery.ResilientFileOutputStream) self).fos;
        ((api.java.io.BufferedOutputStream) o0).$init(o1);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "c.q.l.c.recovery.ResilientFileOutputStream@";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = api.java.lang.System.identityHashCode(self);
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
