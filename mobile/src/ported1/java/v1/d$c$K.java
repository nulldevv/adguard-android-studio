package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$K extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$K(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final e1.c a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = D1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        D1.a item3 = (D1.a) object;
        v3.e item4 = this.i;
        Class type2 = e1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        e1.a item5 = (e1.a) object2;
        return new e1.c(context, item3, item5);
    }

    public Object invoke() {
        e1.c item = this.a();
        return item;
    }
}
