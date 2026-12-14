package l1;

/** CloseSystemDialogsReceiver.kt */
public final class a$a$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$a$a(Object object) {
        super(1, object, l1.a$a.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
    }

    public Object invoke(Object object) {
        N0.i item = (N0.i) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(N0.i p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        l1.a$a item = (l1.a$a) object;
        l1.a$a.b(item, p0);
    }
}
