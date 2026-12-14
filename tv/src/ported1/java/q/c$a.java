package q;

/** ConflictCaseManagerImpl.kt */
public final class c$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$a(Object object) {
        super(1, object, q.c.class, "onFilteringLogUpdatedEvent", "onFilteringLogUpdatedEvent(Lcom/adguard/android/management/filteringlog/FilteringLogUpdatedEvent;)V", 0);
    }

    public Object invoke(Object object) {
        E.m item = (E.m) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(E.m p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        q.c item = (q.c) object;
        q.c.d2(item, p0);
    }
}
