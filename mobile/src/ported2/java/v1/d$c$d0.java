package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$d0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$d0(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Z0.a a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = E1.S.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        E1.S item3 = (E1.S) object;
        Z0.b item4 = new Z0.b(context, item3);
        return item4;
    }

    public Object invoke() {
        Z0.a item = this.a();
        return item;
    }
}
