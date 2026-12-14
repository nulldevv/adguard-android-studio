package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$F extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$F(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final G0.c a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = C2.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        C2.c item3 = (C2.c) object;
        v3.e item4 = this.i;
        Class type2 = m3.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        m3.e item5 = (m3.e) object2;
        v3.e item6 = this.i;
        Class type3 = x5.u.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        x5.u item7 = (x5.u) object3;
        v3.e item8 = this.i;
        Class type4 = m3.N.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        m3.N item9 = (m3.N) object4;
        G0.c item10 = new G0.c(context, item3, item5, item7, item9);
        return item10;
    }

    public Object invoke() {
        G0.c item = this.a();
        return item;
    }
}
