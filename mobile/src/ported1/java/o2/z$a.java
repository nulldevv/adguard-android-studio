package o2;

/** GeneralSettingsCatalog.kt */
public final class z$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final o2.z$a e;

    static {
        o2.z$a item = new o2.z$a();
        e = item;
    }

    public z$a() {
        super(2);
    }

    public final void a(o2.z0 host, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 1>");
        o2.v item = o2.v.a;
        item.f(host);
    }

    public Object invoke(Object object, Object object2) {
        o2.z0 item = (o2.z0) object;
        android.view.View view = (android.view.View) object2;
        this.a(item, view);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
