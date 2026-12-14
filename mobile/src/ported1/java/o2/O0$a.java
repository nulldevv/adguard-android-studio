package o2;

/** UpdatesSettingsCatalog.kt */
public final class O0$a extends kotlin.jvm.internal.r implements t7.a {
    public final a1.a e;
    public final o2.O0 i;
    public final android.app.Activity j;
    public final android.view.View k;

    public O0$a(a1.a item, o2.O0 item2, android.app.Activity activity, android.view.View view) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = activity;
        this.k = view;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        a1.a item = this.e;
        com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod = item.q2();
        o2.O0 item2 = this.i;
        m3.N item3 = o2.O0.d(item2);
        m3.L item4 = item3.a();
        android.app.Activity activity = this.j;
        android.view.View view = this.k;
        a1.a item5 = this.e;
        o2.O0$a$a item6 = new o2.O0$a$a(activity, view, autoUpdatePeriod, item5);
        m3.M.a(item4, (t7.a) item6);
    }
}
