package q1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$j extends kotlin.jvm.internal.r implements B6.a {
    public final q1.f e;
    public final k3.d i;
    public final String j;

    public f$j(q1.f item, k3.d item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final h3.e a() {
        q1.f item = this.e;
        k3.a item2 = q1.f.N(item);
        k3.d item3 = this.i;
        String text = this.j;
        return item2.R(item3, text);
    }

    public Object invoke() {
        h3.e item = this.a();
        return item;
    }
}
