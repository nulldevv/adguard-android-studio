package lowered.androidx.core.net;

/** TrafficStatsCompat.java (androidx.core.net.TrafficStatsCompat) */
public final class TrafficStatsCompat {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** clearThreadStatsTag()V */
    public static void clearThreadStatsTag() throws Throwable {
        api.android.net.TrafficStats.clearThreadStatsTag();
        return;
    }

    /** getThreadStatsTag()I */
    public static int getThreadStatsTag() throws Throwable {
        int i0 = 0;
        i0 = api.android.net.TrafficStats.getThreadStatsTag();
        return i0;
    }

    /** incrementOperationCount(I)V */
    public static void incrementOperationCount(int arg1) throws Throwable {
        api.android.net.TrafficStats.incrementOperationCount(arg1);
        return;
    }

    /** incrementOperationCount(II)V */
    public static void incrementOperationCount$2(int arg1, int arg2) throws Throwable {
        api.android.net.TrafficStats.incrementOperationCount(arg1, arg2);
        return;
    }

    /** setThreadStatsTag(I)V */
    public static void setThreadStatsTag(int arg1) throws Throwable {
        api.android.net.TrafficStats.setThreadStatsTag(arg1);
        return;
    }

    /** tagDatagramSocket(Ljava/net/DatagramSocket;)V */
    public static void tagDatagramSocket(Object arg1) throws Throwable {
        api.androidx.core.net.TrafficStatsCompat$Api24Impl.tagDatagramSocket(arg1);
        return;
    }

    /** tagSocket(Ljava/net/Socket;)V */
    public static void tagSocket(Object arg1) throws Throwable {
        api.android.net.TrafficStats.tagSocket(arg1);
        return;
    }

    /** untagDatagramSocket(Ljava/net/DatagramSocket;)V */
    public static void untagDatagramSocket(Object arg1) throws Throwable {
        api.androidx.core.net.TrafficStatsCompat$Api24Impl.untagDatagramSocket(arg1);
        return;
    }

    /** untagSocket(Ljava/net/Socket;)V */
    public static void untagSocket(Object arg1) throws Throwable {
        api.android.net.TrafficStats.untagSocket(arg1);
        return;
    }
}
