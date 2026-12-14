package N0;

/** ProtectionManager.kt */
public final class g$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public g$c(Object object) {
        super(1, object, N0.g.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
    }

    public Object invoke(Object object) {
        h3.b item = (h3.b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(h3.b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        N0.g item = (N0.g) object;
        N0.g.L(item, p0);
    }
}
