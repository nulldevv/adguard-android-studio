package m1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$v extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public e$a$v(y2.e item) {
        super(0);
        this.e = item;
    }

    public final Q1.f a() {
        y2.e item = this.e;
        Class type = p2.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        p2.e item2 = (p2.e) object;
        Q1.j item3 = new Q1.j(item2, (Q1.d) null, 2, (kotlin.jvm.internal.h) null);
        return item3;
    }

    public Object invoke() {
        Q1.f item = this.a();
        return item;
    }
}
