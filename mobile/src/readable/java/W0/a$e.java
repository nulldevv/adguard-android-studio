package W0;

import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.ConnectionClosedEvent;
import com.adguard.corelibs.proxy.FilterAction;
import g.d;
import kotlin.jvm.internal.r;
import t7.a;

/** ProxyServerEventsListener.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"},
    d2 = {"<anonymous>", "", "invoke"},
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$e extends r implements a {
    public final f e;
    public final ConnectionClosedEvent i;

    public a$e(f value, ConnectionClosedEvent connectionClosedEvent) {
        super(0);
        this.e = value;
        this.i = connectionClosedEvent;
    }

    public final String invoke() {
        Protocol protocol = this.e.f();
        long number = this.i.id;
        long number2 = this.e.c();
        FilterAction filterAction = this.e.e();
        String text = d.a(this.e.d());
        ConnectionClosedEvent connectionClosedEvent = this.i;
        long number3 = connectionClosedEvent.bytesSent;
        long number4 = connectionClosedEvent.bytesReceived;
        int number5 = this.e.h();
        int number6 = this.e.g();
        StringBuilder builder = new StringBuilder();
        builder.append("'Connection closed': protocol=");
        builder.append(protocol);
        builder.append(" sessionId=");
        builder.append(number);
        builder.append(" connectionId=");
        builder.append(number2);
        builder.append(" action=");
        builder.append(filterAction);
        builder.append(" packageName=");
        builder.append(text);
        builder.append(" sent=");
        builder.append(number3);
        builder.append(" received=");
        builder.append(number4);
        builder.append(" requestsStarted=");
        builder.append(number5);
        builder.append(" requestsProcessed=");
        builder.append(number6);
        return builder.toString();
    }
}
