package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$b2 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$b2(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final F3.e a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = m3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        m3.e item3 = (m3.e) object;
        v3.e item4 = this.i;
        Class type2 = m3.N.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        m3.N item5 = (m3.N) object2;
        F3.e item6 = new F3.e(context, item3, item5, (F3.i) null, 8, (kotlin.jvm.internal.h) null);
        return item6;
    }

    public Object invoke() {
        F3.e item = this.a();
        return item;
    }
}
