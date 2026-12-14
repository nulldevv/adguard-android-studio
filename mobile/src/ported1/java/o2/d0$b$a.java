package o2;

/** PreferencesCatalog.kt */
public final class d0$b$a extends kotlin.jvm.internal.r implements t7.a {
    public final o2.d0 e;
    public final o2.z0 i;
    public final android.view.View j;

    public d0$b$a(o2.d0 item, o2.z0 item2, android.view.View view) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = view;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        o2.d0 item = this.e;
        j1.c item2 = o2.d0.f(item);
        boolean flag = item2.p3();
        o2.d0 item3 = this.e;
        m3.N item4 = o2.d0.e(item3);
        m3.L item5 = item4.a();
        o2.z0 item6 = this.i;
        android.view.View view = this.j;
        o2.d0 item7 = this.e;
        o2.d0$b$a$a item8 = new o2.d0$b$a$a(item6, view, flag, item7);
        m3.M.a(item5, (t7.a) item8);
    }
}
