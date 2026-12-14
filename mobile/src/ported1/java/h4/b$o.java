package h4;

/** DatabaseAdapterImpl.kt */
public final class b$o extends kotlin.jvm.internal.r implements t7.a {
    public final h4.b e;
    public final h4.d i;
    public final String j;

    public b$o(h4.b item, h4.d item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final h4.g a() {
        C3.n item = h4.b.D();
        h4.d item2 = this.i;
        String text = this.j;
        h4.b$o$a item3 = new h4.b$o$a(item2, text);
        item.d((t7.a) item3);
        h4.b item4 = this.e;
        h4.d item5 = this.i;
        String text2 = this.j;
        return h4.b.N(item4, item5, text2);
    }

    public Object invoke() {
        h4.g item = this.a();
        return item;
    }
}
