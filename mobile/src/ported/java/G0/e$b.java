package G0;

/** SlowDownNotificationManager.kt */
public final class e$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public e$b(Object object) {
        super(1, object, G0.e.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
    }

    public final void b(T0.i p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        G0.e item = (G0.e) object;
        G0.e.a(item, p0);
    }

    public Object invoke(Object object) {
        T0.i item = (T0.i) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
