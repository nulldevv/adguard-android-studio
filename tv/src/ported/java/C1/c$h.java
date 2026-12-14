package C1;

/** DI.kt */
public final class c$h extends kotlin.jvm.internal.r implements B6.a {
    public final String e;

    public c$h(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        y2.d item = y2.d.a;
        Class type = D1.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}
