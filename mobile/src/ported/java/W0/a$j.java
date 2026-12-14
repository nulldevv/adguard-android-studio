package W0;

/** ProxyServerEventsListener.kt */
public final class a$j extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.corelibs.proxy.DnsMessageEvent e;

    public a$j(com.adguard.corelibs.proxy.DnsMessageEvent dnsMessageEvent) {
        super(0);
        this.e = dnsMessageEvent;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        com.adguard.corelibs.proxy.DnsMessageEvent dnsMessageEvent = this.e;
        long value = dnsMessageEvent.sessionId;
        short value2 = dnsMessageEvent.requestId;
        byte[] array = dnsMessageEvent.message;
        String text = java.util.Arrays.toString(array);
        kotlin.jvm.internal.p.f((Object) text, "toString(...)");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\'DnsMessage\': sessionId=");
        stringBuilder.append(value);
        stringBuilder.append(" requestId=");
        stringBuilder.append((int) value2);
        stringBuilder.append(" message=");
        stringBuilder.append(text);
        stringBuilder.append(", the message not found, do nothing");
        return stringBuilder.toString();
    }
}
