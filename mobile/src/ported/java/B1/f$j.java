package B1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$j extends kotlin.jvm.internal.r implements t7.a {
    public final B1.f e;
    public final h4.d i;
    public final String j;

    public f$j(B1.f item, h4.d item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final e4.e a() {
        B1.f item = this.e;
        h4.a item2 = B1.f.N(item);
        h4.d item3 = this.i;
        String text = this.j;
        return item2.A(item3, text);
    }

    public Object invoke() {
        e4.e item = this.a();
        return item;
    }
}
