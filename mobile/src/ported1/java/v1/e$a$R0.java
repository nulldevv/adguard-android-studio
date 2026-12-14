package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$R0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public e$a$R0(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final m1.b a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = E1.a0.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        E1.a0 item3 = (E1.a0) object;
        v3.e item4 = this.i;
        Class type2 = T0.g.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        T0.g item5 = (T0.g) object2;
        v3.e item6 = this.i;
        Class type3 = a1.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        a1.a item7 = (a1.a) object3;
        v3.e item8 = this.i;
        Class type4 = F5.f.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        F5.f item9 = (F5.f) object4;
        v3.e item10 = this.i;
        Class type5 = m3.e.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        m3.e item11 = (m3.e) object5;
        m1.b item12 = new m1.b(context, item3, item5, item7, item9, item11);
        return item12;
    }

    public Object invoke() {
        m1.b item = this.a();
        return item;
    }
}
