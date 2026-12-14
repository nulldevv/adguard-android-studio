package s;

/** ConflictCaseManagerImpl.kt */
public final class c$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$a(Object object) {
        super(1, object, s.c.class, "onFilteringLogUpdatedEvent", "onFilteringLogUpdatedEvent(Lcom/adguard/android/management/filteringlog/FilteringLogUpdatedEvent;)V", 0);
    }

    public final void b(G.o p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        s.c item = (s.c) object;
        s.c.T9(item, p0);
    }

    public Object invoke(Object object) {
        G.o item = (G.o) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
