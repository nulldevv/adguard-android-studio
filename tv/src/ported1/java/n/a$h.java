package n;

/** BatteryManager.kt */
public final class a$h extends kotlin.jvm.internal.r implements B6.a {
    public final n.a e;

    public a$h(n.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        n.a item = this.e;
        com.adguard.android.management.ApplicationLifecycleManager applicationLifecycleManager = n.a.a(item);
        boolean flag = applicationLifecycleManager.a();
        n.a.d(item, flag);
    }
}
