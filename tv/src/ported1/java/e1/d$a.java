package e1;

/** UpdateManager.kt */
public final class d$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public d$a(Object object) {
        super(1, object, e1.d.class, "onUpdateModulesOnAppInitialized", "onUpdateModulesOnAppInitialized(Lcom/adguard/android/boot/UpdateModulesOnAppInitializedEvent;)V", 0);
    }

    public Object invoke(Object object) {
        f.a item = (f.a) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(f.a p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        e1.d item = (e1.d) object;
        e1.d.e(item, p0);
    }
}
