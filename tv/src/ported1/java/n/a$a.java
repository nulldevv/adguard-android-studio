package n;

/** BatteryManager.kt */
public final class a$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$a(Object object) {
        super(1, object, n.a.class, "onForegroundStateChanged", "onForegroundStateChanged(Lcom/adguard/android/management/ApplicationLifecycleManager$ApplicationState;)V", 0);
    }

    public Object invoke(Object object) {
        com.adguard.android.management.ApplicationLifecycleManager$b item = (com.adguard.android.management.ApplicationLifecycleManager$b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(com.adguard.android.management.ApplicationLifecycleManager$b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        n.a item = (n.a) object;
        n.a.b(item, p0);
    }
}
