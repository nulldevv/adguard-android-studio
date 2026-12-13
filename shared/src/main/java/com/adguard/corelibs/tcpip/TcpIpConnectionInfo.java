package com.adguard.corelibs.tcpip;

import com.adguard.corelibs.network.Protocol;
import java.net.InetSocketAddress;

public class TcpIpConnectionInfo {
    private final InetSocketAddress localAddress;
    private final Protocol protocol;
    private final InetSocketAddress remoteAddress;

    public TcpIpConnectionInfo(Protocol protocol, InetSocketAddress localAddress, InetSocketAddress remoteAddress) {
        this.protocol = protocol;
        this.localAddress = localAddress;
        this.remoteAddress = remoteAddress;
    }

    public InetSocketAddress getLocalAddress() {
        return this.localAddress;
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    public InetSocketAddress getRemoteAddress() {
        return this.remoteAddress;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("protocol=");
        Object obj = this.protocol;
        if (obj == null) {
            obj = "unknown";
        }
        sb.append(obj);
        sb.append(", local=");
        Object obj2 = this.localAddress;
        if (obj2 == null) {
            obj2 = "unknown";
        }
        sb.append(obj2);
        sb.append(", remote=");
        InetSocketAddress inetSocketAddress = this.remoteAddress;
        sb.append(inetSocketAddress != null ? inetSocketAddress : "unknown");
        return sb.toString();
    }
}
