package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$x extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$x(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final K.a a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = x5.n.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        x5.n item3 = (x5.n) object;
        v3.e item4 = this.i;
        Class type2 = Q3.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        Q3.a item5 = (Q3.a) object2;
        v3.e item6 = this.i;
        Class type3 = m3.N.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        m3.N item7 = (m3.N) object3;
        return new K.a(context, item3, item5, item7);
    }

    public Object invoke() {
        K.a item = this.a();
        return item;
    }
}
