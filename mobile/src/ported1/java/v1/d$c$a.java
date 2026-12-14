package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$a extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$a(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final G3.a a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = m3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        m3.e item3 = (m3.e) object;
        return new G3.a(context, item3);
    }

    public Object invoke() {
        G3.a item = this.a();
        return item;
    }
}
