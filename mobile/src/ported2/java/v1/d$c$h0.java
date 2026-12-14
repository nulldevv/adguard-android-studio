package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$h0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$h0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final j1.c a() {
        v3.e item = this.e;
        Class type = E1.W.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        E1.W item2 = (E1.W) object;
        j1.d item3 = new j1.d(item2);
        return item3;
    }

    public Object invoke() {
        j1.c item = this.a();
        return item;
    }
}
