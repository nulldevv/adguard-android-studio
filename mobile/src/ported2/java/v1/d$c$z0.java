package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$z0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;
    public final v3.g i;

    public d$c$z0(v3.e item, v3.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final N0.g a() {
        v3.e item = this.e;
        Class type = D1.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        D1.h item2 = (D1.h) object;
        v3.e item3 = this.e;
        Class type2 = a1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        a1.a item4 = (a1.a) object2;
        v3.g item5 = this.i;
        android.content.Context context = item5.a();
        v3.e item6 = this.e;
        Class type3 = F5.f.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        F5.f item7 = (F5.f) object3;
        v3.e item8 = this.e;
        Class type4 = N0.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        N0.a item9 = (N0.a) object4;
        v3.e item10 = this.e;
        Class type5 = Q3.a.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        Q3.a item11 = (Q3.a) object5;
        v3.e item12 = this.e;
        Class type6 = X3.c.class;
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.H.b(type6);
        Object object6 = item12.b((Object) kClass6, (String) null);
        X3.c item13 = (X3.c) object6;
        N0.h item14 = new N0.h(item2, item4, context, item7, item9, item11, item13);
        return item14;
    }

    public Object invoke() {
        N0.g item = this.a();
        return item;
    }
}
