package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$N extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$N(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final O0.a a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = E1.N.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        E1.N item3 = (E1.N) object;
        O0.b item4 = new O0.b(context, item3);
        return item4;
    }

    public Object invoke() {
        O0.a item = this.a();
        return item;
    }
}
