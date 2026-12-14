package M3;

/** Space.kt */
public final class d$b extends kotlin.jvm.internal.r implements B6.a {
    public final M3.d e;

    public d$b(M3.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        M3.d item = this.e;
        String text = M3.d.a(item);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'check data available\' received, name: \'");
        stringBuilder.append(text);
        stringBuilder.append("\'");
        return stringBuilder.toString();
    }
}
