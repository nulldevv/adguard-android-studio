package W0;

/** StatisticsManager.kt */
public final class d$t extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public d$t(Object object) {
        super(2, object, W0.d.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object2;
        this.t(text, function1);
        m6.E item = m6.E.a;
        return item;
    }

    public final void t(String p0, kotlin.jvm.functions.Function1 p1) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        kotlin.jvm.internal.p.f((Object) p1, "p1");
        Object object = this.receiver;
        W0.d item = (W0.d) object;
        W0.d.m(item, p0, p1);
    }
}
