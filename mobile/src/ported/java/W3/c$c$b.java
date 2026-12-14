package W3;

/** CommonRespawnConfigurator.kt */
public final class c$c$b extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public c$c$b(v3.e item) {
        super(0);
        this.e = item;
    }

    public final F5.f a() {
        v3.e item = this.e;
        Class type = F5.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        F5.d item2 = (F5.d) object;
        return new F5.f(item2);
    }

    public Object invoke() {
        F5.f item = this.a();
        return item;
    }
}
