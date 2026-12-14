package k3;

/** DatabaseAdapterImpl.kt */
public final class b$g extends kotlin.jvm.internal.r implements B6.a {
    public final k3.b e;
    public final k3.d i;
    public final String j;

    public b$g(k3.b item, k3.d item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final Boolean invokeTyped() {
        F2.n item = k3.b.B();
        k3.d item2 = this.i;
        String text = this.j;
        k3.b$g$a item3 = new k3.b$g$a(item2, text);
        item.e((B6.a) item3);
        k3.b item4 = this.e;
        k3.d item5 = this.i;
        String text2 = this.j;
        boolean flag = k3.b.i(item4, item5, text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
