package S0;

/** ProtectionSettingsManagerImpl.kt */
public final class d$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;

    public d$f(java.util.List list) {
        super(1);
        this.e = list;
    }

    public final void a(X2.e item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$tablePrinter");
        ((X2.d) item).h("Developer flags configuration");
        java.util.List list = this.e;
        S0.d$f$a item2 = new S0.d$f$a(list);
        item.i((B6.a) item2);
        java.util.List list2 = this.e;
        S0.d$f$b item3 = new S0.d$f$b(list2);
        item.i((B6.a) item3);
        java.util.List list3 = this.e;
        S0.d$f$c item4 = new S0.d$f$c(list3);
        item.i((B6.a) item4);
    }

    public Object invoke(Object object) {
        X2.e item = (X2.e) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
