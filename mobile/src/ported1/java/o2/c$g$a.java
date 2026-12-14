package o2;

/** AdvancedSettingsCatalog.kt */
public final class c$g$a extends kotlin.jvm.internal.r implements t7.a {
    public final o2.c e;
    public final o2.z0 i;
    public final android.view.View j;

    public c$g$a(o2.c item, o2.z0 item2, android.view.View view) {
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
        o2.c item = this.e;
        a1.a item2 = o2.c.f(item);
        com.adguard.android.storage.LogLevel logLevel = item2.l1();
        o2.c item3 = this.e;
        m3.N item4 = o2.c.g(item3);
        m3.L item5 = item4.a();
        o2.z0 item6 = this.i;
        o2.c item7 = this.e;
        android.view.View view = this.j;
        o2.c$g$a$a item8 = new o2.c$g$a$a(item6, item7, logLevel, view);
        m3.M.a(item5, (t7.a) item8);
    }
}
