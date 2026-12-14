package k3;

/** DatabaseAdapterImpl.kt */
public final class b$r$a extends kotlin.jvm.internal.r implements B6.a {
    public final n3.a e;

    public b$r$a(n3.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        n3.a item = this.e;
        k3.d item2 = item.b();
        String text = item2.b();
        n3.a item3 = this.e;
        java.util.List list = item3.a();
        int value = list.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("upsert into ");
        stringBuilder.append(text);
        stringBuilder.append(" rows=");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}
