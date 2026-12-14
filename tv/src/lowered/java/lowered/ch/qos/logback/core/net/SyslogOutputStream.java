package lowered.ch.qos.logback.core.net;

/** ch.qos.logback.core.net.SyslogOutputStream */
public final class SyslogOutputStream {
    public static final int MAX_LEN = 1024;
    /** Ljava/net/InetAddress; */
    public Object address;
    /** Ljava/io/ByteArrayOutputStream; */
    public Object baos;
    /** Ljava/net/DatagramSocket; */
    public Object ds;
    public int port;

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        ((api.java.io.OutputStream) self).$init();
        o0 = api.java.io.ByteArrayOutputStream.$allocate();
        ((api.java.io.ByteArrayOutputStream) o0).$init();
        ((api.ch.qos.logback.core.net.SyslogOutputStream) self).baos = o0;
        arg1 = api.java.net.InetAddress.getByName(arg1);
        ((api.ch.qos.logback.core.net.SyslogOutputStream) self).address = arg1;
        ((api.ch.qos.logback.core.net.SyslogOutputStream) self).port = arg2;
        arg1 = api.java.net.DatagramSocket.$allocate();
        ((api.java.net.DatagramSocket) arg1).$init();
        ((api.ch.qos.logback.core.net.SyslogOutputStream) self).ds = arg1;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.SyslogOutputStream) self).ds;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.net.DatagramSocket) o0).close();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.net.SyslogOutputStream) self).address = o0;
                    ((api.ch.qos.logback.core.net.SyslogOutputStream) self).ds = o0;
                    return;
            }
        }
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.SyslogOutputStream) self).baos;
                    o0 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    o1 = api.java.net.DatagramPacket.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    o3 = ((api.ch.qos.logback.core.net.SyslogOutputStream) self).address;
                    i4 = ((api.ch.qos.logback.core.net.SyslogOutputStream) self).port;
                    ((api.java.net.DatagramPacket) o1).$init(o0, i2, o3, i4);
                    o2 = ((api.ch.qos.logback.core.net.SyslogOutputStream) self).baos;
                    i2 = ((api.java.io.ByteArrayOutputStream) o2).size();
                    i3 = 1024;
                    if (i2 <= i3) { block = 2; continue; }
                case 1:
                    o2 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o2).$init();
                    ((api.ch.qos.logback.core.net.SyslogOutputStream) self).baos = o2;
                    block = 3; continue;
                case 2:
                    o2 = ((api.ch.qos.logback.core.net.SyslogOutputStream) self).baos;
                    ((api.java.io.ByteArrayOutputStream) o2).reset();
                case 3:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = ((api.ch.qos.logback.core.net.SyslogOutputStream) self).ds;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.java.net.DatagramSocket) o0).send(o1);
                case 7:
                    return;
            }
        }
    }

    /** getPort()I */
    public static int getPort(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.SyslogOutputStream) self).port;
        return i0;
    }

    /** getSendBufferSize()I */
    public static int getSendBufferSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.ch.qos.logback.core.net.SyslogOutputStream) self).ds;
        i0 = ((api.java.net.DatagramSocket) o0).getSendBufferSize();
        return i0;
    }

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SyslogOutputStream) self).baos;
        ((api.java.io.ByteArrayOutputStream) o0).write(arg1);
        return;
    }

    /** write([BII)V */
    public static void write$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SyslogOutputStream) self).baos;
        ((api.java.io.ByteArrayOutputStream) o0).write(arg1, arg2, arg3);
        return;
    }
}
