package M3;

/** UpdateManager.kt */
public final class c$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public c$c(Object object) {
        super(2, object, M3.b.class, "update", "update(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", 0);
    }

    public final void b(kotlin.jvm.functions.Function1 p0, t7.a p1) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        Object object = this.receiver;
        M3.b item = (M3.b) object;
        item.D(p0, p1);
    }

    public Object invoke(Object object, Object object2) {
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        t7.a item = (t7.a) object2;
        this.b(function1, item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
