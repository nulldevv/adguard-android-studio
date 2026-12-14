package Q3;

/** DI.kt */
public final class d$d extends kotlin.jvm.internal.r implements B6.a {
    public final String e;

    public d$d(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        y2.d item = y2.d.a;
        Class type = Q3.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        String text = this.e;
        return item.c((Object) kClass, text);
    }
}
