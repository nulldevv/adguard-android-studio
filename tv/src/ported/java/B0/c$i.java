package B0;

/** NotificationManager.kt */
public final class c$i extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$i(Object object) {
        super(1, object, B0.c.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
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
        B0.c item = (B0.c) object;
        B0.c.E(item, p0);
    }
}
