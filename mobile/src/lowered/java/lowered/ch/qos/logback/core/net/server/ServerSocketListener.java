package lowered.ch.qos.logback.core.net.server;

/** ch.qos.logback.core.net.server.ServerSocketListener */
public abstract class ServerSocketListener {
    /** Ljava/net/ServerSocket; */
    public Object serverSocket;

    /** createClient(Ljava/lang/String;Ljava/net/Socket;)Lch/qos/logback/core/net/server/Client; */
    public abstract Object createClient(String arg1, Object arg2);

    /** <init>(Ljava/net/ServerSocket;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.net.server.ServerSocketListener) self).serverSocket = arg1;
        return;
    }

    /** socketAddressToString(Ljava/net/SocketAddress;)Ljava/lang/String; */
    public static Object socketAddressToString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    o0 = "/";
                    i0 = ((api.java.lang.String) arg1).indexOf(o0);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                case 2:
                    return arg1;
            }
        }
    }

    /** acceptClient()Lch/qos/logback/core/net/server/Client; */
    public static Object acceptClient(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.ch.qos.logback.core.net.server.ServerSocketListener) self).serverSocket;
        o0 = ((api.java.net.ServerSocket) o0).accept();
        o1 = ((api.java.net.Socket) o0).getRemoteSocketAddress();
        o1 = ((api.ch.qos.logback.core.net.server.ServerSocketListener) self).socketAddressToString(o1);
        o0 = ((api.ch.qos.logback.core.net.server.ServerSocketListener) self).createClient(o1, o0);
        return o0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.server.ServerSocketListener) self).serverSocket;
        api.ch.qos.logback.core.util.CloseUtil.closeQuietly$3(o0);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.server.ServerSocketListener) self).serverSocket;
        o0 = ((api.java.net.ServerSocket) o0).getLocalSocketAddress();
        o0 = ((api.ch.qos.logback.core.net.server.ServerSocketListener) self).socketAddressToString(o0);
        return o0;
    }
}
