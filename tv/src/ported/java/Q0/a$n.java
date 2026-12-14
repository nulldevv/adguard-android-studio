package Q0;

/** ProxyServerEventsListener.kt */
public final class a$n extends kotlin.jvm.internal.r implements B6.a {
    public final long e;
    public final long i;

    public a$n(long value, long value2) {
        super(0);
        this.e = value;
        this.i = value2;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        long value = this.e;
        long value2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\'HTML element removed\': requestId=");
        stringBuilder.append(value);
        stringBuilder.append(" sessionId=");
        stringBuilder.append(value2);
        stringBuilder.append(", the session not found, do nothing");
        return stringBuilder.toString();
    }
}
