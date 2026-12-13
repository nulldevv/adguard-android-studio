package com.adguard.corelibs.tcpip;

import java.io.Closeable;
import java.net.InetSocketAddress;

public interface NativeTcpIpStack extends Runnable, Closeable {
    @Override
    void close();

    Long getTcpConnectionIdBySocketAddress(InetSocketAddress inetSocketAddress);

    Long getUdpConnectionIdBySocketAddress(InetSocketAddress inetSocketAddress);

    void reset();

    @Override
    void run();

    void stop();
}
