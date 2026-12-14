package k3;

/** DatabaseAdapterImpl.kt */
public final class b$q extends kotlin.jvm.internal.r implements B6.a {
    public final k3.d e;

    public b$q(k3.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        k3.d item = this.e;
        String text = item.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Table ");
        stringBuilder.append(text);
        stringBuilder.append(" does not exist");
        return stringBuilder.toString();
    }
}
