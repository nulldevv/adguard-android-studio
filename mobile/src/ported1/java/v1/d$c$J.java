package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$J extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$J(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final J0.c a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = D1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        D1.a item3 = (D1.a) object;
        v3.e item4 = this.i;
        Class type2 = m3.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        m3.e item5 = (m3.e) object2;
        v3.e item6 = this.i;
        Class type3 = a1.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        a1.a item7 = (a1.a) object3;
        v3.e item8 = this.i;
        Class type4 = J0.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        J0.a item9 = (J0.a) object4;
        J0.c item10 = new J0.c(context, item3, item5, item7, item9);
        return item10;
    }

    public Object invoke() {
        J0.c item = this.a();
        return item;
    }
}
