package lowered.androidx.core.net;

/** androidx.core.net.DatagramSocketWrapper */
public final class DatagramSocketWrapper {

    /** <init>(Ljava/net/DatagramSocket;Ljava/io/FileDescriptor;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.net.DatagramSocketWrapper$DatagramSocketImplWrapper.$allocate();
        ((api.androidx.core.net.DatagramSocketWrapper$DatagramSocketImplWrapper) o0).$init(arg1, arg2);
        ((api.java.net.Socket) self).$init(o0);
        return;
    }
}
