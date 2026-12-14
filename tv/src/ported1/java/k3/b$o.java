package k3;

/** DatabaseAdapterImpl.kt */
public final class b$o extends kotlin.jvm.internal.r implements B6.a {
    public final k3.b e;
    public final k3.d i;
    public final String j;

    public b$o(k3.b item, k3.d item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final k3.g a() {
        F2.n item = k3.b.B();
        k3.d item2 = this.i;
        String text = this.j;
        k3.b$o$a item3 = new k3.b$o$a(item2, text);
        item.e((B6.a) item3);
        k3.b item4 = this.e;
        k3.d item5 = this.i;
        String text2 = this.j;
        return k3.b.N(item4, item5, text2);
    }

    public Object invoke() {
        k3.g item = this.a();
        return item;
    }
}
