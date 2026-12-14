package h4;

/** DatabaseAdapterImpl.kt */
public final class b$r$a extends kotlin.jvm.internal.r implements t7.a {
    public final k4.a e;

    public b$r$a(k4.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        k4.a item = this.e;
        h4.d item2 = item.b();
        String text = item2.b();
        k4.a item3 = this.e;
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
