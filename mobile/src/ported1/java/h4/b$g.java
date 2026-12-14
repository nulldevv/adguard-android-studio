package h4;

/** DatabaseAdapterImpl.kt */
public final class b$g extends kotlin.jvm.internal.r implements t7.a {
    public final h4.b e;
    public final h4.d i;
    public final String j;

    public b$g(h4.b item, h4.d item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final Boolean invokeTyped() {
        C3.n item = h4.b.D();
        h4.d item2 = this.i;
        String text = this.j;
        h4.b$g$a item3 = new h4.b$g$a(item2, text);
        item.d((t7.a) item3);
        h4.b item4 = this.e;
        h4.d item5 = this.i;
        String text2 = this.j;
        boolean flag = h4.b.i(item4, item5, text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
