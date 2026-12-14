package c1;

/** StatisticsManager.kt */
public final class n$C extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public n$C(Object object) {
        super(2, object, c1.n.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
    }

    public final void b(String p0, kotlin.jvm.functions.Function1 p1) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        Object object = this.receiver;
        c1.n item = (c1.n) object;
        c1.n.u(item, p0, p1);
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object2;
        this.b(text, function1);
        e7.E item = e7.E.a;
        return item;
    }
}
