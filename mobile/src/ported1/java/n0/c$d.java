package n0;

/** IntegrationManagerImpl.kt */
public final class c$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$d(Object object) {
        super(1, object, n0.c.class, "onSynchronizationIsNeeded", "onSynchronizationIsNeeded(Lcom/adguard/kit/integration/SynchronizationIsNeeded;)V", 0);
    }

    public final void b(e3.h p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        n0.c item = (n0.c) object;
        n0.c.Eb(item, p0);
    }

    public Object invoke(Object object) {
        e3.h item = (e3.h) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
