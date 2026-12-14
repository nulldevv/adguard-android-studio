package m1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$K extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public e$a$K(y2.e item) {
        super(0);
        this.e = item;
    }

    public final X1.a a() {
        y2.e item = this.e;
        Class type = E0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        E0.a item2 = (E0.a) object;
        y2.e item3 = this.e;
        Class type2 = com.adguard.android.management.filtering.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        com.adguard.android.management.filtering.a item4 = (com.adguard.android.management.filtering.a) object2;
        y2.e item5 = this.e;
        Class type3 = M2.s.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        M2.s item6 = (M2.s) object3;
        y2.e item7 = this.e;
        Class type4 = p2.M.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        p2.M item8 = (p2.M) object4;
        return new X1.a(item2, item4, item6, item8);
    }

    public Object invoke() {
        X1.a item = this.a();
        return item;
    }
}
