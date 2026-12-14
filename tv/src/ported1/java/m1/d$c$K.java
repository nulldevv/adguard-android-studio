package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$K extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$K(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Y0.c a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = s1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        s1.a item3 = (s1.a) object;
        y2.e item4 = this.i;
        Class type2 = Y0.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        Y0.a item5 = (Y0.a) object2;
        return new Y0.c(context, item3, item5);
    }

    public Object invoke() {
        Y0.c item = this.a();
        return item;
    }
}
