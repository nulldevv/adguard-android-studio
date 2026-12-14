package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$c extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public e$a$c(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final I2.O a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = o.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        o.a item3 = (o.a) object;
        v3.e item4 = this.i;
        Class type2 = J3.t.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        J3.t item5 = (J3.t) object2;
        v3.e item6 = this.i;
        Class type3 = m3.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        m3.e item7 = (m3.e) object3;
        v3.e item8 = this.i;
        Class type4 = m3.N.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        m3.N item9 = (m3.N) object4;
        I2.O item10 = new I2.O(context, item3, item5, item7, item9);
        return item10;
    }

    public Object invoke() {
        I2.O item = this.a();
        return item;
    }
}
