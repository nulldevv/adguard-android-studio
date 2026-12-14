package h4;

/** DatabaseAdapterImpl.kt */
public final class b$h extends kotlin.jvm.internal.r implements t7.a {
    public final h4.b e;
    public final h4.d i;

    public b$h(h4.b item, h4.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        h4.b item = this.e;
        h4.d item2 = this.i;
        String text = item2.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DROP TABLE IF EXISTS ");
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        boolean flag = h4.b.n(item, text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
