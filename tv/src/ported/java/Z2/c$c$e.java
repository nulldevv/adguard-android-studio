package Z2;

/** CommonRespawnConfigurator.kt */
public final class c$c$e extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public c$c$e(y2.e item) {
        super(0);
        this.e = item;
    }

    public final T2.a a() {
        y2.e item = this.e;
        Class type = T2.i.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        T2.i item2 = (T2.i) object;
        return o2.d.a(item2);
    }

    public Object invoke() {
        T2.a item = this.a();
        return item;
    }
}
