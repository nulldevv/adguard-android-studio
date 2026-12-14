package Z2;

/** CommonRespawnConfigurator.kt */
public final class c$c$b extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public c$c$b(y2.e item) {
        super(0);
        this.e = item;
    }

    public final B4.f a() {
        y2.e item = this.e;
        Class type = B4.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        B4.d item2 = (B4.d) object;
        return new B4.f(item2);
    }

    public Object invoke() {
        B4.f item = this.a();
        return item;
    }
}
