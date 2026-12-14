package W0;

/** ProxyServerEventsListener.kt */
public final class a$l extends kotlin.jvm.internal.r implements t7.a {
    public final long e;
    public final long i;
    public final com.adguard.corelibs.proxy.HtmlElementRemovedEvent j;

    public a$l(long value, long value2, com.adguard.corelibs.proxy.HtmlElementRemovedEvent htmlElementRemovedEvent) {
        super(0);
        this.e = value;
        this.i = value2;
        this.j = htmlElementRemovedEvent;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        long value = this.e;
        long value2 = this.i;
        com.adguard.corelibs.proxy.HtmlElementRemovedEvent htmlElementRemovedEvent = this.j;
        String text = htmlElementRemovedEvent.htmlElement;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\'HTML element removed\': sessionId=");
        stringBuilder.append(value);
        stringBuilder.append(" requestId=");
        stringBuilder.append(value2);
        stringBuilder.append(", htmlElement=[");
        stringBuilder.append(text);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
