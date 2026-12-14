package k1;

/** UpdateManager.kt */
public final class d$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public d$a(Object object) {
        super(1, object, k1.d.class, "onUpdateModulesOnAppInitialized", "onUpdateModulesOnAppInitialized(Lcom/adguard/android/boot/UpdateModulesOnAppInitializedEvent;)V", 0);
    }

    public final void b(f.a p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        k1.d item = (k1.d) object;
        k1.d.e(item, p0);
    }

    public Object invoke(Object object) {
        f.a item = (f.a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
