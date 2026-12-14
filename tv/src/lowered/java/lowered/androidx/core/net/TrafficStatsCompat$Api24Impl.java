package lowered.androidx.core.net;

/** androidx.core.net.TrafficStatsCompat$Api24Impl */
public final class TrafficStatsCompat$Api24Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** tagDatagramSocket(Ljava/net/DatagramSocket;)V */
    public static void tagDatagramSocket(Object arg1) throws Throwable {
        api.android.net.TrafficStats.tagDatagramSocket(arg1);
        return;
    }

    /** untagDatagramSocket(Ljava/net/DatagramSocket;)V */
    public static void untagDatagramSocket(Object arg1) throws Throwable {
        api.android.net.TrafficStats.untagDatagramSocket(arg1);
        return;
    }
}
