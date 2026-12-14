package Q0;

/** ProxyServerEventsListener.kt */
public final class a$c extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.corelibs.proxy.BeforeRequestEvent e;
    public final Q0.f i;

    public a$c(com.adguard.corelibs.proxy.BeforeRequestEvent beforeRequestEvent, Q0.f item) {
        super(0);
        this.e = beforeRequestEvent;
        this.i = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        com.adguard.corelibs.proxy.BeforeRequestEvent beforeRequestEvent = this.e;
        long value = beforeRequestEvent.requestId;
        long value2 = beforeRequestEvent.sessionId;
        Q0.f item = this.i;
        long value3 = item.c();
        com.adguard.corelibs.proxy.BeforeRequestEvent beforeRequestEvent2 = this.e;
        String text = beforeRequestEvent2.url;
        String text2 = beforeRequestEvent2.host;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\'Before request\': requestId=");
        stringBuilder.append(value);
        stringBuilder.append(" sessionId=");
        stringBuilder.append(value2);
        stringBuilder.append(" connectionId=");
        stringBuilder.append(value3);
        stringBuilder.append(" url=");
        stringBuilder.append(text);
        stringBuilder.append(" host=");
        stringBuilder.append(text2);
        return stringBuilder.toString();
    }
}
