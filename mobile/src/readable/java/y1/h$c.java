package y1;

import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.ConnectionInfo;
import com.adguard.corelibs.tcpip.ConnectionRequestResultType;
import g.d;
import kotlin.jvm.internal.r;
import t7.a;

/** NativeStackEventsListener.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"},
    d2 = {"<anonymous>", "", "invoke"},
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class h$c extends r implements a {
    public final long e;
    public final Protocol i;
    public final i j;
    public final String k;
    public final ConnectionInfo l;

    public h$c(long number, Protocol protocol, i value, String text, ConnectionInfo connectionInfo) {
        super(0);
        this.e = number;
        this.i = protocol;
        this.j = value;
        this.k = text;
        this.l = connectionInfo;
    }

    public final String invoke() {
        long number = this.e;
        Protocol protocol = this.i;
        ConnectionRequestResultType connectionRequestResultType = this.j.b().getResultType();
        String text = this.j.a();
        String text2 = this.k;
        String text3 = d.b(this.l);
        StringBuilder builder = new StringBuilder();
        builder.append("'Connect request': id=");
        builder.append(number);
        builder.append(" proto=");
        builder.append(protocol);
        builder.append(" strategy=");
        builder.append(connectionRequestResultType);
        builder.append(" reason=[");
        builder.append(text);
        builder.append("] destAddress=");
        builder.append(text2);
        builder.append(" connectionInfo=");
        builder.append(text3);
        return builder.toString();
    }
}
