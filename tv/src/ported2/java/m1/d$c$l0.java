package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$l0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$l0(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final k.d a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = e1.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        e1.d item3 = (e1.d) object;
        y2.e item4 = this.i;
        Class type2 = com.adguard.android.management.filtering.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        com.adguard.android.management.filtering.a item5 = (com.adguard.android.management.filtering.a) object2;
        y2.e item6 = this.i;
        Class type3 = k.b.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        k.b item7 = (k.b) object3;
        y2.e item8 = this.i;
        Class type4 = w.b.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        w.b item9 = (w.b) object4;
        y2.e item10 = this.i;
        Class type5 = A.f.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        A.f item11 = (A.f) object5;
        k.d item12 = new k.d(context, item3, item5, item7, item9, item11);
        return item12;
    }

    public Object invoke() {
        k.d item = this.a();
        return item;
    }
}
