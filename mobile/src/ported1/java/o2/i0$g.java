package o2;

/** ProxySettingsCatalog.kt */
public final class i0$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final o2.i0 e;

    public i0$g(o2.i0 item) {
        super(2);
        this.e = item;
    }

    public final void a(o2.z0 host, android.view.View sourceView) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) sourceView, "sourceView");
        o2.o item = o2.o.a;
        m3.L item2 = item.b();
        o2.i0 item3 = this.e;
        o2.i0$g$a item4 = new o2.i0$g$a(item3, host, sourceView);
        ((m3.P) item2).d((t7.a) item4);
    }

    public Object invoke(Object object, Object object2) {
        o2.z0 item = (o2.z0) object;
        android.view.View view = (android.view.View) object2;
        this.a(item, view);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
