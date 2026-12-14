package p;

/** BatteryManager.kt */
public final class a$g extends kotlin.jvm.internal.r implements t7.a {
    public final p.a e;
    public final com.adguard.android.management.ApplicationLifecycleManager$b i;

    public a$g(p.a item, com.adguard.android.management.ApplicationLifecycleManager$b item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        p.a item = this.e;
        com.adguard.android.management.ApplicationLifecycleManager$b item2 = this.i;
        boolean flag = item2.a();
        p.a.f(item, flag);
    }
}
