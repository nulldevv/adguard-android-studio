package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$v0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$v0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final D0.a a() {
        y2.e item = this.e;
        Class type = U0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        U0.a item2 = (U0.a) object;
        y2.e item3 = this.e;
        Class type2 = com.adguard.android.management.filtering.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        com.adguard.android.management.filtering.a item4 = (com.adguard.android.management.filtering.a) object2;
        y2.e item5 = this.e;
        Class type3 = h.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        h.e item6 = (h.e) object3;
        y2.e item7 = this.e;
        Class type4 = e1.d.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        e1.d item8 = (e1.d) object4;
        y2.e item9 = this.e;
        Class type5 = B0.c.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        B0.c item10 = (B0.c) object5;
        y2.e item11 = this.e;
        Class type6 = Q1.h.class;
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.G.b(type6);
        Object object6 = item11.b((Object) kClass6, (String) null);
        Q1.h item12 = (Q1.h) object6;
        D0.a item13 = new D0.a(item2, item4, item6, item8, item10, item12);
        return item13;
    }

    public Object invoke() {
        D0.a item = this.a();
        return item;
    }
}
