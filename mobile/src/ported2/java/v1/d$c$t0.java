package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$t0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$t0(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final C2.c a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = a1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        a1.a item3 = (a1.a) object;
        v3.e item4 = this.i;
        Class type2 = D1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        D1.a item5 = (D1.a) object2;
        v3.e item6 = this.i;
        Class type3 = F5.f.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        F5.f item7 = (F5.f) object3;
        v3.e item8 = this.i;
        Class type4 = E2.b.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        E2.b item9 = (E2.b) object4;
        v3.e item10 = this.i;
        Class type5 = m3.e.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        m3.e item11 = (m3.e) object5;
        C2.c item12 = new C2.c(context, item3, item5, item7, item9, item11);
        return item12;
    }

    public Object invoke() {
        C2.c item = this.a();
        return item;
    }
}
