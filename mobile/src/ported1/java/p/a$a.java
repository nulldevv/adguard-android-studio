package p;

/** BatteryManager.kt */
public final class a$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$a(Object object) {
        super(1, object, p.a.class, "onForegroundStateChanged", "onForegroundStateChanged(Lcom/adguard/android/management/ApplicationLifecycleManager$ApplicationState;)V", 0);
    }

    public final void b(com.adguard.android.management.ApplicationLifecycleManager$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        p.a item = (p.a) object;
        p.a.d(item, p0);
    }

    public Object invoke(Object object) {
        com.adguard.android.management.ApplicationLifecycleManager$b item = (com.adguard.android.management.ApplicationLifecycleManager$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
