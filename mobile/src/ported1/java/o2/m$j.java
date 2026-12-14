package o2;

/** CatalogSupply.kt */
public final class m$j extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public m$j(Object object) {
        super(1, object, o2.m.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
    }

    public final void b(e4.b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        o2.m item = (o2.m) object;
        o2.m.h(item, p0);
    }

    public Object invoke(Object object) {
        e4.b item = (e4.b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
