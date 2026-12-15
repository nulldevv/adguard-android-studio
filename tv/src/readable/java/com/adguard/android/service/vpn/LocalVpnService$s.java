package com.adguard.android.service.vpn;

import com.adguard.corelibs.tcpip.NativeTcpIpStack;
import java.net.InetSocketAddress;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;

/** LocalVpnService.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Ljava/net/InetSocketAddress;", "address", "", "a", "(Ljava/net/InetSocketAddress;)Ljava/lang/Long;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class LocalVpnService$s extends r implements Function1 {
    public final LocalVpnService e;

    public LocalVpnService$s(LocalVpnService localVpnService) {
        super(1);
        this.e = localVpnService;
    }

    public final Long a(InetSocketAddress inetSocketAddress) {
        NativeTcpIpStack nativeTcpIpStack = LocalVpnService.f(this.e);
        Long tcpConnectionIdBySocketAddress;
        if (nativeTcpIpStack != null) {
            tcpConnectionIdBySocketAddress = nativeTcpIpStack.getTcpConnectionIdBySocketAddress(inetSocketAddress);
        } else {
            tcpConnectionIdBySocketAddress = null;
        }

        long number;
        if (tcpConnectionIdBySocketAddress == null) {
            number = 0L;
        } else {
            number = tcpConnectionIdBySocketAddress;
        }

        return number;
    }

    public Object invoke(Object value) {
        return this.a((InetSocketAddress)value);
    }
}
