package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public j$a(Object object) {
        super(1, object, J.j.class, "onCheckHttpsCaEvent", "onCheckHttpsCaEvent(Lcom/adguard/android/management/https/CheckHttpsCaEvent;)V", 0);
    }

    public final void b(J.d p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        J.j item = (J.j) object;
        J.j.O2(item, p0);
    }

    public Object invoke(Object object) {
        J.d item = (J.d) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
