package o2;

/** UpdatesSettingsCatalog.kt */
public final class O0$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final android.app.Activity e;
    public final android.view.View i;
    public final com.adguard.android.storage.AutoUpdatePeriod j;
    public final a1.a k;

    public O0$a$a(android.app.Activity activity, android.view.View view, com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod, a1.a item) {
        super(0);
        this.e = activity;
        this.i = view;
        this.j = autoUpdatePeriod;
        this.k = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        android.app.Activity activity = this.e;
        android.view.View view = this.i;
        com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod = this.j;
        a1.a item = this.k;
        o2.O0$a$a$a item2 = new o2.O0$a$a$a(autoUpdatePeriod, item);
        C4.l.b(activity, "Auto-update period", (y4.f) null, view, (kotlin.jvm.functions.Function1) item2, 4, (Object) null);
    }
}
