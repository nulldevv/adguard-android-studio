package p;

/** BatteryManager.kt */
public final class a$i extends kotlin.jvm.internal.r implements t7.a {
    public final p.a e;

    public a$i(p.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        p.a item = this.e;
        com.adguard.android.management.ApplicationLifecycleManager applicationLifecycleManager = p.a.a(item);
        boolean flag = applicationLifecycleManager.a();
        p.a.f(item, flag);
    }
}
