package I2;

/** HomeViewModel.kt */
public final class G$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public G$d(Object object) {
        super(1, object, I2.G.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
    }

    public final void b(e4.b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.G item = (I2.G) object;
        I2.G.C(item, p0);
    }

    public Object invoke(Object object) {
        e4.b item = (e4.b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
