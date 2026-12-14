package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$j0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;
    public final v1.d i;
    public final v3.g j;

    public d$c$j0(v3.e item, v1.d item2, v3.g item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final r0.i a() {
        v3.e item = this.e;
        Class type = n4.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        n4.g item2 = (n4.g) object;
        v1.d item3 = this.i;
        v3.g item4 = ((W3.c) item3).u();
        String text = item4.b();
        v3.g item5 = this.j;
        android.content.Context context = item5.a();
        o4.c$a item6 = new o4.c$a(text, context);
        o4.b item7 = item2.e((o4.c) item6);
        r0.j item8 = new r0.j(item7);
        return item8;
    }

    public Object invoke() {
        r0.i item = this.a();
        return item;
    }
}
