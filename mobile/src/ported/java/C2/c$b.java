package C2;

/** LocaleSwitchAssistant.kt */
public final class c$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$b(Object object) {
        super(1, object, C2.c.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
    }

    public final void b(e4.b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        C2.c item = (C2.c) object;
        C2.c.d(item, p0);
    }

    public Object invoke(Object object) {
        e4.b item = (e4.b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
