package G0;

/** SlowDownNotificationManager.kt */
public final class e$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public e$a(Object object) {
        super(1, object, G0.e.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
    }

    public final void b(e4.b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        G0.e item = (G0.e) object;
        G0.e.b(item, p0);
    }

    public Object invoke(Object object) {
        e4.b item = (e4.b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
