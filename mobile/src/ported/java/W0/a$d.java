package W0;

/** ProxyServerEventsListener.kt */
public final class a$d extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.corelibs.proxy.CertificateEvent e;
    public final com.adguard.corelibs.proxy.CertificateEvent.Action i;

    public a$d(com.adguard.corelibs.proxy.CertificateEvent certificateEvent, com.adguard.corelibs.proxy.CertificateEvent.Action action) {
        super(0);
        this.e = certificateEvent;
        this.i = action;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        com.adguard.corelibs.proxy.CertificateEvent certificateEvent = this.e;
        long value = certificateEvent.sessionId;
        com.adguard.corelibs.proxy.CertificateEvent.Type type = certificateEvent.type;
        com.adguard.corelibs.proxy.CertificateEvent.Action action = this.i;
        String text = certificateEvent.domain;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\'On certificate\': sessionId=");
        stringBuilder.append(value);
        stringBuilder.append(" type=");
        stringBuilder.append((Object) type);
        stringBuilder.append(" action=");
        stringBuilder.append((Object) action);
        stringBuilder.append(" domain=");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
