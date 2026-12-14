package Q0;

/** ProxyServerEventsListener.kt */
public final class a$p extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.corelibs.proxy.RequestProcessedEvent e;

    public a$p(com.adguard.corelibs.proxy.RequestProcessedEvent requestProcessedEvent) {
        super(0);
        this.e = requestProcessedEvent;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        com.adguard.corelibs.proxy.RequestProcessedEvent requestProcessedEvent = this.e;
        long value = requestProcessedEvent.requestId;
        long value2 = requestProcessedEvent.sessionId;
        boolean flag = requestProcessedEvent.outboundProxyUsed;
        com.adguard.corelibs.network.Protocol protocol = requestProcessedEvent.protocol;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\'Request processed\': requestId=");
        stringBuilder.append(value);
        stringBuilder.append(" sessionId=");
        stringBuilder.append(value2);
        stringBuilder.append(" isOutboundProxyUsed=");
        stringBuilder.append(flag);
        stringBuilder.append(", protocol=");
        stringBuilder.append((Object) protocol);
        stringBuilder.append(" statistics is 0, nothing to post, dest address is null & proto is not HTTP1");
        return stringBuilder.toString();
    }
}
