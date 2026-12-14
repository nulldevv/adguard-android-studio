package v1;

/** PlatformRespawnConfigurator.kt */
public final class e$a$y1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public e$a$y1(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final q2.e a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = F5.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        F5.d item3 = (F5.d) object;
        q2.b item4 = new q2.b(context, item3);
        return item4;
    }

    public Object invoke() {
        q2.e item = this.a();
        return item;
    }
}
