package q3;

/** ExecutorServiceScheduler.kt */
public final class a$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$a(Object object) {
        super(1, object, m3.P.class, "execute", "execute(Lkotlin/jvm/functions/Function0;)V", 0);
    }

    public final void b(t7.a p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        m3.P item = (m3.P) object;
        item.d(p0);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
