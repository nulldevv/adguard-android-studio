package h4;

/** DatabaseAdapterImpl.kt */
public final class b$o$a extends kotlin.jvm.internal.r implements t7.a {
    public final h4.d e;
    public final String i;

    public b$o$a(h4.d item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        h4.d item = this.e;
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
