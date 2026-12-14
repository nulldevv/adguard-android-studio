package h4;

/** DatabaseAdapterImpl.kt */
public final class b$m extends kotlin.jvm.internal.r implements t7.a {
    public final String e;

    public b$m(String text) {
        super(0);
        this.e = text;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Database opened at ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
