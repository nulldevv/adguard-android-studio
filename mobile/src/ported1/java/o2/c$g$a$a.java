package o2;

/** AdvancedSettingsCatalog.kt */
public final class c$g$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final o2.z0 e;
    public final o2.c i;
    public final com.adguard.android.storage.LogLevel j;
    public final android.view.View k;

    public c$g$a$a(o2.z0 item, o2.c item2, com.adguard.android.storage.LogLevel logLevel, android.view.View view) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = logLevel;
        this.k = view;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        o2.z0 item = this.e;
        android.app.Activity activity = item.k();
        if (activity != null) {
            o2.c item2 = this.i;
            com.adguard.android.storage.LogLevel logLevel = this.j;
            o2.z0 item3 = this.e;
            o2.c$g$a$a$a item4 = new o2.c$g$a$a$a(item3, item2);
            android.view.View view = this.k;
            b2.l0.b((b2.k0) item2, activity, logLevel, (kotlin.jvm.functions.Function1) item4, view);
            return;
        }
    }
}
