package androidx.core.net;

import android.net.TrafficStats;
import java.net.DatagramSocket;

/** TrafficStatsCompat.java */
class TrafficStatsCompat$Api24Impl {
    private TrafficStatsCompat$Api24Impl() {
    }

    public static void tagDatagramSocket(DatagramSocket datagramSocket) throws java.net.SocketException {
        TrafficStats.tagDatagramSocket(datagramSocket);
    }

    public static void untagDatagramSocket(DatagramSocket datagramSocket) throws java.net.SocketException {
        TrafficStats.untagDatagramSocket(datagramSocket);
    }
}
