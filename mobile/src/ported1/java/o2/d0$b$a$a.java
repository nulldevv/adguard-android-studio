package o2;

/** PreferencesCatalog.kt */
public final class d0$b$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final o2.z0 e;
    public final android.view.View i;
    public final boolean j;
    public final o2.d0 k;

    public d0$b$a$a(o2.z0 item, android.view.View view, boolean flag, o2.d0 item2) {
        super(0);
        this.e = item;
        this.i = view;
        this.j = flag;
        this.k = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        o2.l0 item = o2.l0.a;
        o2.z0 item2 = this.e;
        android.view.View view = this.i;
        boolean flag = this.j;
        o2.d0 item3 = this.k;
        o2.d0$b$a$a$a item4 = new o2.d0$b$a$a$a(flag, item3, view);
        o2.d0 item5 = this.k;
        o2.d0$b$a$a$b item6 = new o2.d0$b$a$a$b(item5);
        item.b(item2, view, flag, (kotlin.jvm.functions.Function1) item4, (t7.a) item6);
    }
}
