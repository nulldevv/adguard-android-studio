package o2;

/** PreferencesCatalog.kt */
public final class d0$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final o2.d0 e;

    public d0$b(o2.d0 item) {
        super(2);
        this.e = item;
    }

    public final void a(o2.z0 host, android.view.View sourceView) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) sourceView, "sourceView");
        o2.o item = o2.o.a;
        m3.L item2 = item.b();
        o2.d0 item3 = this.e;
        o2.d0$b$a item4 = new o2.d0$b$a(item3, host, sourceView);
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
