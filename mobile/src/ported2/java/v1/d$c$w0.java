package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$w0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$w0(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final u1.a$a a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = Z0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        Z0.a item3 = (Z0.a) object;
        v3.e item4 = this.i;
        Class type2 = m3.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        m3.e item5 = (m3.e) object2;
        return new u1.a$a(context, item3, item5);
    }

    public Object invoke() {
        u1.a$a item = this.a();
        return item;
    }
}
