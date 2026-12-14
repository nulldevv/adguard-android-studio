package W6;

/** ReflectKotlinClass.kt */
public final class f$a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final W6.f a(Class klass) {
        kotlin.jvm.internal.p.f((Object) klass, "klass");
        k7.b item = new k7.b();
        W6.c item2 = W6.c.a;
        item2.b(klass, (j7.t$c) item);
        k7.a item3 = item.n();
        if (item3 != null) {
            return new W6.f(klass, item3, (kotlin.jvm.internal.h) null);
        }
        return null;
    }
}
