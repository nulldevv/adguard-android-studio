package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$z0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;
    public final y2.g i;

    public d$c$z0(y2.e item, y2.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final H0.e a() {
        y2.e item = this.e;
        Class type = s1.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        s1.h item2 = (s1.h) object;
        y2.e item3 = this.e;
        Class type2 = U0.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        U0.a item4 = (U0.a) object2;
        y2.g item5 = this.i;
        android.content.Context context = item5.a();
        y2.e item6 = this.e;
        Class type3 = B4.f.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        B4.f item7 = (B4.f) object3;
        y2.e item8 = this.e;
        Class type4 = H0.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        H0.a item9 = (H0.a) object4;
        y2.e item10 = this.e;
        Class type5 = T2.a.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        T2.a item11 = (T2.a) object5;
        y2.e item12 = this.e;
        Class type6 = a3.c.class;
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.G.b(type6);
        Object object6 = item12.b((Object) kClass6, (String) null);
        a3.c item13 = (a3.c) object6;
        H0.f item14 = new H0.f(item2, item4, context, item7, item9, item11, item13);
        return item14;
    }

    public Object invoke() {
        H0.e item = this.a();
        return item;
    }
}
