package M3;

/** Space.kt */
public final class d$d extends kotlin.jvm.internal.r implements B6.a {
    public final M3.d e;

    public d$d(M3.d item) {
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
        stringBuilder.append("Request \'get entities to show\' received, name: \'");
        stringBuilder.append(text);
        stringBuilder.append("\'");
        return stringBuilder.toString();
    }
}
