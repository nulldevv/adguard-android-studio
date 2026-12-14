package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$B0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$B0(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final com.adguard.android.service.protectionstate.b a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = C0.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        C0.d item3 = (C0.d) object;
        y2.e item4 = this.i;
        Class type2 = U0.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        U0.a item5 = (U0.a) object2;
        y2.e item6 = this.i;
        Class type3 = i0.c.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        i0.c item7 = (i0.c) object3;
        y2.e item8 = this.i;
        Class type4 = p2.e.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        p2.e item9 = (p2.e) object4;
        y2.e item10 = this.i;
        Class type5 = p2.M.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        p2.M item11 = (p2.M) object5;
        com.adguard.android.service.protectionstate.b item12 = new com.adguard.android.service.protectionstate.b(context, item3, item5, item7, item9, item11);
        return item12;
    }

    public Object invoke() {
        com.adguard.android.service.protectionstate.b item = this.a();
        return item;
    }
}
