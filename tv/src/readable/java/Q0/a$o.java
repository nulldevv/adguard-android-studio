package Q0;

import B6.a;
import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.ConnectionInfo;
import com.adguard.corelibs.proxy.FilterAction;
import g.b;
import java.net.InetSocketAddress;
import kotlin.jvm.internal.r;

/** ProxyServerEventsListener.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"},
    d2 = {"<anonymous>", "", "invoke"},
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$o extends r implements a {
    public final Protocol e;
    public final long i;
    public final long j;
    public final g k;
    public final ConnectionInfo l;

    public a$o(Protocol protocol, long number, long number2, g value, ConnectionInfo connectionInfo) {
        super(0);
        this.e = protocol;
        this.i = number;
        this.j = number2;
        this.k = value;
        this.l = connectionInfo;
    }

    public final String invoke() {
        Protocol protocol = this.e;
        long number = this.i;
        long number2 = this.j;
        FilterAction filterAction = this.k.a();
        boolean flag = this.k.c();
        String text = this.k.b();
        InetSocketAddress dstAddress = this.l.getDstAddress();
        String text2 = b.b(this.l);
        StringBuilder builder = new StringBuilder();
        builder.append("'New connection': protocol=");
        builder.append(protocol);
        builder.append(" sessionId=");
        builder.append(number);
        builder.append(" connectionId=");
        builder.append(number2);
        builder.append(" strategy=");
        builder.append(filterAction);
        builder.append(" throughOutboundProxy=");
        builder.append(flag);
        builder.append(" reason=[");
        builder.append(text);
        builder.append("] destination=");
        builder.append(dstAddress);
        builder.append(" connectionInfo=");
        builder.append(text2);
        return builder.toString();
    }
}
