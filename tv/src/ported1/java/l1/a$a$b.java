package l1;

/** CloseSystemDialogsReceiver.kt */
public final class a$a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$a$b(Object object) {
        super(1, object, l1.a$a.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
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
        l1.a$a item = (l1.a$a) object;
        l1.a$a.c(item, p0);
    }
}
