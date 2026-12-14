package lowered.ch.qos.logback.classic.net.server;

/** ch.qos.logback.classic.net.server.RemoteAppenderStreamClient */
public final class RemoteAppenderStreamClient {
    public String id;
    /** Ljava/io/InputStream; */
    public Object inputStream;
    /** Lch/qos/logback/classic/LoggerContext; */
    public Object lc;
    /** Lch/qos/logback/classic/Logger; */
    public Object logger;
    /** Ljava/net/Socket; */
    public Object socket;

    /** <init>(Ljava/lang/String;Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).id = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).socket = arg1;
        ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).inputStream = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/Socket;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).id = arg1;
        ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).socket = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).inputStream = arg1;
        return;
    }

    /** createObjectInputStream()Lch/qos/logback/core/net/HardenedObjectInputStream; */
    public static Object createObjectInputStream(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).inputStream;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.classic.net.server.HardenedLoggingEventInputStream.$allocate();
                    o1 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).inputStream;
                    ((api.ch.qos.logback.classic.net.server.HardenedLoggingEventInputStream) o0).$init(o1);
                    return o0;
                case 2:
                    o0 = api.ch.qos.logback.classic.net.server.HardenedLoggingEventInputStream.$allocate();
                    o1 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).socket;
                    o1 = ((api.java.net.Socket) o1).getInputStream();
                    ((api.ch.qos.logback.classic.net.server.HardenedLoggingEventInputStream) o0).$init(o1);
                    return o0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).socket;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly$2(o0);
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ": ";
                    o1 = ": connection closed";
                    o2 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).logger;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append$2(self);
                    o4 = ": connected";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.classic.Logger) o2).info(o3);
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o2 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).createObjectInputStream();
                    } catch (caught.api.java.io.EOFException error) {
                        caughtError = error;
                        block = 24; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.java.io.ObjectInputStream) o2).readObject();
                        o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
                        o4 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).lc;
                        o5 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) o3).getLoggerName();
                        o4 = ((api.ch.qos.logback.classic.LoggerContext) o4).getLogger(o5);
                        o5 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) o3).getLevel();
                        i5 = ((api.ch.qos.logback.classic.Logger) o4).isEnabledFor(o5);
                        if (i5 == 0) { block = 2; continue; }
                    } catch (caught.api.java.io.EOFException error) {
                        caughtError = error;
                        block = 24; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.ch.qos.logback.classic.Logger) o4).callAppenders(o3);
                    } catch (caught.api.java.io.EOFException error) {
                        caughtError = error;
                        block = 24; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    o0 = caughtError;
                    block = 21; continue;
                case 6:
                    o3 = caughtError;
                    block = 8; continue;
                case 7:
                    o3 = caughtError;
                    block = 17; continue;
                case 8:
                    try {
                        o4 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).logger;
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append$2(self);
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        ((api.java.lang.StringBuilder) o5).append$2(o3);
                        o0 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.ch.qos.logback.classic.Logger) o4).error(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o2);
                case 11:
                    ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).close();
                    o0 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).logger;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                case 12:
                    ((api.java.lang.StringBuilder) o2).append$2(self);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.classic.Logger) o0).info(o1);
                    block = 27; continue;
                case 13:
                    try {
                        o0 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).logger;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append$2(self);
                        o4 = ": unknown event class";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.classic.Logger) o0).error(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o2);
                case 16:
                    ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).close();
                    o0 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).logger;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    block = 12; continue;
                case 17:
                    try {
                        o4 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).logger;
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append$2(self);
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        ((api.java.lang.StringBuilder) o5).append$2(o3);
                        o0 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.ch.qos.logback.classic.Logger) o4).info(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    if (o2 == null) { block = 20; continue; }
                case 19:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o2);
                case 20:
                    ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).close();
                    o0 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).logger;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    block = 12; continue;
                case 21:
                    if (o2 == null) { block = 23; continue; }
                case 22:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o2);
                case 23:
                    ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).close();
                    o2 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).logger;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append$2(self);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.classic.Logger) o2).info(o1);
                    throw (Throwable) o0;
                case 24:
                    if (o2 == null) { block = 26; continue; }
                case 25:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o2);
                case 26:
                    ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).close();
                    o0 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).logger;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    block = 12; continue;
                case 27:
                    return;
            }
        }
    }

    /** setLoggerContext(Lch/qos/logback/classic/LoggerContext;)V */
    public static void setLoggerContext(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).lc = arg1;
        o0 = ((api.java.lang.Object) self).$getClass();
        o0 = ((api.java.lang.Class) o0).getPackage();
        o0 = ((api.java.lang.Package) o0).getName();
        arg1 = ((api.ch.qos.logback.classic.LoggerContext) arg1).getLogger(o0);
        ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).logger = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "client ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.classic.net.server.RemoteAppenderStreamClient) self).id;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
