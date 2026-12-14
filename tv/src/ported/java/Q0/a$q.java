package Q0;

/** ProxyServerEventsListener.kt */
public final class a$q extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.corelibs.proxy.RequestProcessedEvent e;
    public final Q0.f i;

    public a$q(com.adguard.corelibs.proxy.RequestProcessedEvent requestProcessedEvent, Q0.f item) {
        super(0);
        this.e = requestProcessedEvent;
        this.i = item;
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
        Q0.f item = this.i;
        long value3 = item.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\'Request processed\': requestId=");
        stringBuilder.append(value);
        stringBuilder.append(" sessionId=");
        stringBuilder.append(value2);
        stringBuilder.append(" isOutboundProxyUsed=");
        stringBuilder.append(flag);
        stringBuilder.append(" connectionId=");
        stringBuilder.append(value3);
        stringBuilder.append(" ");
        return stringBuilder.toString();
    }
}
