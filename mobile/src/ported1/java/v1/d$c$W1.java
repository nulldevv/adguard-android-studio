package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$W1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$W1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final j.a a() {
        v3.e item = this.e;
        Class type = y.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        y.c item2 = (y.c) object;
        v3.e item3 = this.e;
        Class type2 = com.adguard.android.management.filtering.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        com.adguard.android.management.filtering.a item4 = (com.adguard.android.management.filtering.a) object2;
        v3.e item5 = this.e;
        Class type3 = K0.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        K0.a item6 = (K0.a) object3;
        v3.e item7 = this.e;
        Class type4 = x.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        x.a item8 = (x.a) object4;
        v3.e item9 = this.e;
        Class type5 = X3.c.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        X3.c item10 = (X3.c) object5;
        j.a item11 = new j.a(item2, item4, item6, item8, item10);
        return item11;
    }

    public Object invoke() {
        j.a item = this.a();
        return item;
    }
}
