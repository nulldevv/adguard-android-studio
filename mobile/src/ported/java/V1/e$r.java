package V1;

/** DI.kt */
public final class e$r extends kotlin.jvm.internal.r implements t7.a {
    public final String e;

    public e$r(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        v3.d item = v3.d.a;
        Class type = m3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}
