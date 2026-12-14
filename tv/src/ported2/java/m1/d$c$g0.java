package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$g0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$g0(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final com.adguard.android.management.SupportManager a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = s1.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        s1.h item3 = (s1.h) object;
        y2.e item4 = this.i;
        Class type2 = p1.g.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        p1.g item5 = (p1.g) object2;
        y2.e item6 = this.i;
        Class type3 = U0.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        U0.a item7 = (U0.a) object3;
        y2.e item8 = this.i;
        Class type4 = l0.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        l0.a item9 = (l0.a) object4;
        y2.e item10 = this.i;
        Class type5 = s1.a.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        s1.a item11 = (s1.a) object5;
        y2.e item12 = this.i;
        Class type6 = B4.f.class;
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.G.b(type6);
        Object object6 = item12.b((Object) kClass6, (String) null);
        B4.f item13 = (B4.f) object6;
        y2.e item14 = this.i;
        Class type7 = p2.e.class;
        kotlin.reflect.KClass kClass7 = kotlin.jvm.internal.G.b(type7);
        Object object7 = item14.b((Object) kClass7, (String) null);
        p2.e item15 = (p2.e) object7;
        y2.e item16 = this.i;
        Class type8 = T2.a.class;
        kotlin.reflect.KClass kClass8 = kotlin.jvm.internal.G.b(type8);
        Object object8 = item16.b((Object) kClass8, (String) null);
        T2.a item17 = (T2.a) object8;
        y2.e item18 = this.i;
        Class type9 = p2.M.class;
        kotlin.reflect.KClass kClass9 = kotlin.jvm.internal.G.b(type9);
        Object object9 = item18.b((Object) kClass9, (String) null);
        p2.M item19 = (p2.M) object9;
        com.adguard.android.management.SupportManager supportManager = new com.adguard.android.management.SupportManager(context, item3, item5, item7, item9, item11, item13, item15, item17, item19);
        return supportManager;
    }

    public Object invoke() {
        com.adguard.android.management.SupportManager supportManager = this.a();
        return supportManager;
    }
}
