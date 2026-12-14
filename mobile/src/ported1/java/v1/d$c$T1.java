package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$T1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$T1(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final h.d a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = x5.n.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        x5.n item3 = (x5.n) object;
        v3.e item4 = this.i;
        Class type2 = m3.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        m3.e item5 = (m3.e) object2;
        v3.e item6 = this.i;
        Class type3 = C2.c.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        h.f item7 = (h.f) object3;
        v3.e item8 = this.i;
        Class type4 = m3.N.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        m3.N item9 = (m3.N) object4;
        h.d item10 = new h.d(context, item3, item5, item7, item9);
        return item10;
    }

    public Object invoke() {
        h.d item = this.a();
        return item;
    }
}
