package S0;

/** ProtectionSettingsManagerImpl.kt */
public final class d$a$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public d$a$a(Object object) {
        super(1, object, S0.d.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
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
        S0.d item = (S0.d) object;
        S0.d.R1(item, p0);
    }
}
