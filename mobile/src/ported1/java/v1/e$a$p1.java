package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$p1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public e$a$p1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final I2.L a() {
        v3.e item = this.e;
        Class type = m0.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        m0.b item2 = (m0.b) object;
        v3.e item3 = this.e;
        Class type2 = p0.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        p0.a item4 = (p0.a) object2;
        v3.e item5 = this.e;
        Class type3 = J.i.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        J.i item6 = (J.i) object3;
        v3.e item7 = this.e;
        Class type4 = m3.N.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        m3.N item8 = (m3.N) object4;
        return new I2.L(item2, item4, item6, item8);
    }

    public Object invoke() {
        I2.L item = this.a();
        return item;
    }
}
