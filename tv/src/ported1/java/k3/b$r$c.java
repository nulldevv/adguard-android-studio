package k3;

/** DatabaseAdapterImpl.kt */
public final class b$r$c extends kotlin.jvm.internal.r implements B6.a {
    public final k3.d e;

    public b$r$c(k3.d item) {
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
        stringBuilder.append("Batch upsert failed for table ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
