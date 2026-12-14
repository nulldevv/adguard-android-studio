package Z2;

/** CommonRespawnConfigurator.kt */
public final class c$a$g extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public c$a$g(y2.e item) {
        super(0);
        this.e = item;
    }

    public final p2.e a() {
        y2.e item = this.e;
        Class type = p2.M.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        p2.M item2 = (p2.M) object;
        p2.f item3 = new p2.f(item2);
        return item3;
    }

    public Object invoke() {
        p2.e item = this.a();
        return item;
    }
}
