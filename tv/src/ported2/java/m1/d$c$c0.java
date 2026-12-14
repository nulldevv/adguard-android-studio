package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$c0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$c0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final B.d a() {
        y2.e item = this.e;
        Class type = e1.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        e1.d item2 = (e1.d) object;
        y2.e item3 = this.e;
        Class type2 = p2.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        p2.e item4 = (p2.e) object2;
        y2.e item5 = this.e;
        Class type3 = U0.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        U0.a item6 = (U0.a) object3;
        y2.e item7 = this.e;
        Class type4 = p2.M.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        p2.M item8 = (p2.M) object4;
        com.adguard.android.management.filtering.c item9 = new com.adguard.android.management.filtering.c(item2, item4, item6, item8, false, 16, (kotlin.jvm.internal.h) null);
        return item9;
    }

    public Object invoke() {
        B.d item = this.a();
        return item;
    }
}
