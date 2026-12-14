package o2;

/** GeneralSettingsCatalog.kt */
public final class z$k$a extends kotlin.jvm.internal.r implements t7.a {
    public final o2.z e;
    public final o2.z0 i;
    public final android.view.View j;

    public z$k$a(o2.z item, o2.z0 item2, android.view.View view) {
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
        o2.z item = this.e;
        a1.a item2 = o2.z.g(item);
        com.adguard.android.storage.Theme theme = item2.e();
        o2.z item3 = this.e;
        a1.a item4 = o2.z.g(item3);
        boolean flag = item4.J3();
        o2.z item5 = this.e;
        m3.N item6 = o2.z.h(item5);
        m3.L item7 = item6.a();
        o2.z0 item8 = this.i;
        o2.z item9 = this.e;
        android.view.View view = this.j;
        o2.z$k$a$a item10 = new o2.z$k$a$a(item8, theme, flag, item9, view);
        m3.M.a(item7, (t7.a) item10);
    }
}
