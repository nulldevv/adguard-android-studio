package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$I1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$I1(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final r0.b a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = X3.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        X3.c item3 = (X3.c) object;
        r0.c item4 = new r0.c(context, item3);
        return item4;
    }

    public Object invoke() {
        r0.b item = this.a();
        return item;
    }
}
