package m1;

/** WidgetManager.kt */
public final class b$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$b(Object object) {
        super(1, object, m1.b.class, "onCurrentSessionDataChanged", "onCurrentSessionDataChanged(Lcom/adguard/android/management/statistics/reduce/strategy/CurrentProtectionSessionStrategy$DataChanged;)V", 0);
    }

    public final void b(g1.a$a p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        m1.b item = (m1.b) object;
        m1.b.a(item, p0);
    }

    public Object invoke(Object object) {
        g1.a$a item = (g1.a$a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
