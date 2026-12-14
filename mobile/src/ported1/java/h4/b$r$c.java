package h4;

/** DatabaseAdapterImpl.kt */
public final class b$r$c extends kotlin.jvm.internal.r implements t7.a {
    public final h4.d e;

    public b$r$c(h4.d item) {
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
        stringBuilder.append("Batch upsert failed for table ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
