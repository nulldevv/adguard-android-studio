package T4;

/** DI.kt */
public final class d$d extends kotlin.jvm.internal.r implements t7.a {
    public final String e;

    public d$d(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        v3.d item = v3.d.a;
        Class type = T4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        String text = this.e;
        return item.c((Object) kClass, text);
    }
}
