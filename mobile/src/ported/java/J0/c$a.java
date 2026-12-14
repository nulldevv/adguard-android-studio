package J0;

/** PeriodicUpdatesManager.kt */
public final class c$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$a(Object object) {
        super(1, object, J0.c.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
    }

    public final void b(e4.b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        J0.c item = (J0.c) object;
        J0.c.j(item, p0);
    }

    public Object invoke(Object object) {
        e4.b item = (e4.b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
