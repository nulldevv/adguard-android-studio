package n;

/** BatteryManager.kt */
public final class a$f extends kotlin.jvm.internal.r implements B6.a {
    public final n.a e;
    public final com.adguard.android.management.ApplicationLifecycleManager$b i;

    public a$f(n.a item, com.adguard.android.management.ApplicationLifecycleManager$b item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        n.a item = this.e;
        com.adguard.android.management.ApplicationLifecycleManager$b item2 = this.i;
        boolean flag = item2.a();
        n.a.d(item, flag);
    }
}
