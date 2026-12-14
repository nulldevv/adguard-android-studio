package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$W1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$W1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final j.a a() {
        y2.e item = this.e;
        Class type = w.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        w.b item2 = (w.b) object;
        y2.e item3 = this.e;
        Class type2 = com.adguard.android.management.filtering.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        com.adguard.android.management.filtering.a item4 = (com.adguard.android.management.filtering.a) object2;
        y2.e item5 = this.e;
        Class type3 = E0.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        E0.a item6 = (E0.a) object3;
        y2.e item7 = this.e;
        Class type4 = v.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        v.a item8 = (v.a) object4;
        y2.e item9 = this.e;
        Class type5 = a3.c.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        a3.c item10 = (a3.c) object5;
        j.a item11 = new j.a(item2, item4, item6, item8, item10);
        return item11;
    }

    public Object invoke() {
        j.a item = this.a();
        return item;
    }
}
