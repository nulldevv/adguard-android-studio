package H;

/** HttpsFilteringManagerImpl.kt */
public final class h$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public h$a(Object object) {
        super(1, object, H.h.class, "onCheckHttpsCaEvent", "onCheckHttpsCaEvent(Lcom/adguard/android/management/https/CheckHttpsCaEvent;)V", 0);
    }

    public Object invoke(Object object) {
        H.d item = (H.d) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(H.d p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        H.h item = (H.h) object;
        H.h.S1(item, p0);
    }
}
