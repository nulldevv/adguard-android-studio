package Y0;

/** ProtectionSettingsManagerImpl.kt */
public final class f$a$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public f$a$a(Object object) {
        super(1, object, Y0.f.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
    }

    public final void b(e4.b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        Y0.f item = (Y0.f) object;
        Y0.f.D(item, p0);
    }

    public Object invoke(Object object) {
        e4.b item = (e4.b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
