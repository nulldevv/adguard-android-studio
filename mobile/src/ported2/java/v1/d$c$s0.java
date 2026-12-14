package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$s0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$s0(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final E2.b a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = D1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        D1.a item3 = (D1.a) object;
        return new E2.b(context, item3);
    }

    public Object invoke() {
        E2.b item = this.a();
        return item;
    }
}
