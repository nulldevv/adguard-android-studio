package u1;

/** CloseSystemDialogsReceiver.kt */
public final class a$a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$a$b(Object object) {
        super(1, object, u1.a$a.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
    }

    public final void b(e4.b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        u1.a$a item = (u1.a$a) object;
        u1.a$a.c(item, p0);
    }

    public Object invoke(Object object) {
        e4.b item = (e4.b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
