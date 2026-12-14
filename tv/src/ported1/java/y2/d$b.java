package y2;

/** DI.kt */
public final class d$b extends kotlin.jvm.internal.r implements B6.a {
    public final String e;
    public final Object i;

    public d$b(String text, Object object) {
        super(0);
        this.e = text;
        this.i = object;
    }

    public final Object invoke() {
        y2.d item = y2.d.a;
        String text = this.e;
        y2.l item2 = y2.d.a(item, text);
        Object object = this.i;
        return item2.e(object);
    }
}
