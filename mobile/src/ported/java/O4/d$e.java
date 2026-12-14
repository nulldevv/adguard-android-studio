package O4;

/** Space.kt */
public final class d$e extends kotlin.jvm.internal.r implements t7.a {
    public final O4.d e;

    public d$e(O4.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        O4.d item = this.e;
        String text = O4.d.a(item);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'get entities to show\' received, name: \'");
        stringBuilder.append(text);
        stringBuilder.append("\'");
        return stringBuilder.toString();
    }
}
