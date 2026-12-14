package k3;

/** DatabaseAdapterImpl.kt */
public final class b$o$a extends kotlin.jvm.internal.r implements B6.a {
    public final k3.d e;
    public final String i;

    public b$o$a(k3.d item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        k3.d item = this.e;
        String text = item.b();
        String text2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("select(tableInfo=");
        stringBuilder.append(text);
        stringBuilder.append(", sql=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
