package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$n1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public e$a$n1(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final x1.b a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = m3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        m3.e item3 = (m3.e) object;
        v3.e item4 = this.i;
        Class type2 = T0.g.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        T0.g item5 = (T0.g) object2;
        v3.e item6 = this.i;
        Class type3 = Y0.c.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        Y0.c item7 = (Y0.c) object3;
        v3.e item8 = this.i;
        Class type4 = a1.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        a1.a item9 = (a1.a) object4;
        v3.e item10 = this.i;
        Class type5 = m3.N.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        m3.N item11 = (m3.N) object5;
        x1.b item12 = new x1.b(context, item3, item5, item7, item9, item11);
        return item12;
    }

    public Object invoke() {
        x1.b item = this.a();
        return item;
    }
}
