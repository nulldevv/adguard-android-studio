package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$d2 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;
    public final v3.g i;

    public d$c$d2(v3.e item, v3.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final u.a a() {
        v3.e item = this.e;
        Class type = E1.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        E1.e item2 = (E1.e) object;
        v3.e item3 = this.e;
        Class type2 = a1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        a1.a item4 = (a1.a) object2;
        v3.e item5 = this.e;
        Class type3 = D1.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        D1.a item6 = (D1.a) object3;
        v3.e item7 = this.e;
        Class type4 = p4.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        p4.a item8 = (p4.a) object4;
        u.b item9 = new u.b(item2, item4, item6, item8);
        v3.g item10 = this.i;
        android.content.Context context = item10.a();
        u.f item11 = new u.f(context);
        v3.g item12 = this.i;
        android.content.Context context2 = item12.a();
        v3.e item13 = this.e;
        Class type5 = m3.e.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item13.b((Object) kClass5, (String) null);
        m3.e item14 = (m3.e) object5;
        v3.e item15 = this.e;
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.H.b(type3);
        Object object6 = item15.b((Object) kClass6, (String) null);
        D1.a item16 = (D1.a) object6;
        v3.e item17 = this.e;
        Class type6 = x5.c.class;
        kotlin.reflect.KClass kClass7 = kotlin.jvm.internal.H.b(type6);
        Object object7 = item17.b((Object) kClass7, (String) null);
        x5.c item18 = (x5.c) object7;
        v3.e item19 = this.e;
        Class type7 = m3.N.class;
        kotlin.reflect.KClass kClass8 = kotlin.jvm.internal.H.b(type7);
        Object object8 = item19.b((Object) kClass8, (String) null);
        m3.N item20 = (m3.N) object8;
        u.a item21 = new u.a((t3.c) item9, (t3.e) item11, context2, item14, item16, item18, item20);
        return item21;
    }

    public Object invoke() {
        u.a item = this.a();
        return item;
    }
}
