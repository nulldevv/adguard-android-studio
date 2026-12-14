package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$q extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$q(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final e1.a a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = C.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        C.d item3 = (C.d) object;
        y2.e item4 = this.i;
        Class type2 = C.f.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        C.f item5 = (C.f) object2;
        y2.e item6 = this.i;
        Class type3 = k0.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        k0.a item7 = (k0.a) object3;
        y2.e item8 = this.i;
        Class type4 = com.adguard.android.management.filtering.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        com.adguard.android.management.filtering.a item9 = (com.adguard.android.management.filtering.a) object4;
        y2.e item10 = this.i;
        Class type5 = w.b.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        w.b item11 = (w.b) object5;
        y2.e item12 = this.i;
        Class type6 = p2.M.class;
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.G.b(type6);
        Object object6 = item12.b((Object) kClass6, (String) null);
        p2.M item13 = (p2.M) object6;
        e1.a item14 = new e1.a(context, item3, item5, item7, item9, item11, item13);
        return item14;
    }

    public Object invoke() {
        e1.a item = this.a();
        return item;
    }
}
