package o2;

/** UpdatesSettingsCatalog.kt */
public final class O0$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final o2.O0 e;

    public O0$d(o2.O0 item) {
        super(2);
        this.e = item;
    }

    public final void a(o2.z0 host, android.view.View sourceView) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) sourceView, "sourceView");
        o2.O0 item = this.e;
        a1.a item2 = o2.O0.c(item);
        o2.O0.e(item, host, item2, sourceView);
    }

    public Object invoke(Object object, Object object2) {
        o2.z0 item = (o2.z0) object;
        android.view.View view = (android.view.View) object2;
        this.a(item, view);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
