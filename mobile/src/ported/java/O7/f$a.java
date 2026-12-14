package O7;

/** ReflectKotlinClass.kt */
public final class f$a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final O7.f a(Class klass) {
        kotlin.jvm.internal.p.g((Object) klass, "klass");
        c8.b item = new c8.b();
        O7.c item2 = O7.c.a;
        item2.b(klass, (b8.t$c) item);
        c8.a item3 = item.n();
        if (item3 != null) {
            return new O7.f(klass, item3, (kotlin.jvm.internal.h) null);
        }
        return null;
    }
}
