package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$s extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$s(y2.e item) {
        super(0);
        this.e = item;
    }

    public final C.d a() {
        y2.e item = this.e;
        Class type = k2.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        k2.d item2 = (k2.d) object;
        return new C.d(item2);
    }

    public Object invoke() {
        C.d item = this.a();
        return item;
    }
}
