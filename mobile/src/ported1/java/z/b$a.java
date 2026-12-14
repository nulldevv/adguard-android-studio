package z;

/** AdGuardEventsPropertiesProvider.kt */
public final class b$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$a(Object object) {
        super(1, object, z.b.class, "onActualAccountStateEvent", "onActualAccountStateEvent(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
    }

    public final void b(N0.l p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        z.b item = (z.b) object;
        z.b.d(item, p0);
    }

    public Object invoke(Object object) {
        N0.l item = (N0.l) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
