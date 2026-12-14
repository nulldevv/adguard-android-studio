package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$i0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$i0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final I.a a() {
        v3.e item = this.e;
        Class type = E1.z.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        E1.z item2 = (E1.z) object;
        I.b item3 = new I.b(item2);
        return item3;
    }

    public Object invoke() {
        I.a item = this.a();
        return item;
    }
}
