package h4;

/** DatabaseAdapterImpl.kt */
public final class b$q extends kotlin.jvm.internal.r implements t7.a {
    public final h4.d e;

    public b$q(h4.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        h4.d item = this.e;
        String text = item.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Table ");
        stringBuilder.append(text);
        stringBuilder.append(" does not exist");
        return stringBuilder.toString();
    }
}
