package B0;

/** SlowDownNotificationManager.kt */
public final class e$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public e$b(Object object) {
        super(1, object, B0.e.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
    }

    public Object invoke(Object object) {
        N0.i item = (N0.i) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(N0.i p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        B0.e item = (B0.e) object;
        B0.e.a(item, p0);
    }
}
