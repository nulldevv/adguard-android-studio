package P2;

/** UpdateManager.kt */
public final class c$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public c$c(Object object) {
        super(2, object, P2.b.class, "update", "update(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", 0);
    }

    public Object invoke(Object object, Object object2) {
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        B6.a item = (B6.a) object2;
        this.t(function1, item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(kotlin.jvm.functions.Function1 p0, B6.a p1) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        kotlin.jvm.internal.p.f((Object) p1, "p1");
        Object object = this.receiver;
        P2.b item = (P2.b) object;
        item.z0(p0, p1);
    }
}
