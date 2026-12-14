package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$A0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$A0(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final N0.i a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = G0.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        G0.c item3 = (G0.c) object;
        v3.e item4 = this.i;
        Class type2 = j1.c.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        j1.c item5 = (j1.c) object2;
        v3.e item6 = this.i;
        Class type3 = J3.t.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        J3.t item7 = (J3.t) object3;
        v3.e item8 = this.i;
        Class type4 = y2.j.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        y2.j item9 = (y2.j) object4;
        v3.e item10 = this.i;
        Class type5 = m3.N.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        m3.N item11 = (m3.N) object5;
        N0.j item12 = new N0.j(context, item3, item5, item7, item9, item11);
        return item12;
    }

    public Object invoke() {
        N0.i item = this.a();
        return item;
    }
}
