package Q0;

/** ProxyServerEventsListener.kt */
public final class a$r extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.corelibs.proxy.TlsInfoEvent e;

    public a$r(com.adguard.corelibs.proxy.TlsInfoEvent tlsInfoEvent) {
        super(0);
        this.e = tlsInfoEvent;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        com.adguard.corelibs.proxy.TlsInfoEvent tlsInfoEvent = this.e;
        if (tlsInfoEvent == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\'Tls Info\': sessionId=");
            stringBuilder.append((Object) null);
            stringBuilder.append(", the session not found, do nothing");
            return stringBuilder.toString();
        }
        long value = tlsInfoEvent.sessionId;
        Long item = Long.valueOf(value);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("\'Tls Info\': sessionId=");
        stringBuilder2.append((Object) item);
        stringBuilder2.append(", the session not found, do nothing");
        return stringBuilder2.toString();
    }
}
