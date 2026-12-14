package P0;

/** DnsProxyCreator.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final java.util.List i;
    public final java.util.List j;
    public final java.util.List k;
    public final boolean l;

    public a$b(java.util.List list, java.util.List list2, java.util.List list3, java.util.List list4, boolean flag) {
        super(1);
        this.e = list;
        this.i = list2;
        this.j = list3;
        this.k = list4;
        this.l = flag;
    }

    public final void a(X2.e item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$tablePrinter");
        ((X2.d) item).h("DNSProxy configuration");
        java.util.List list = this.e;
        P0.a$b$a item2 = new P0.a$b$a(list);
        item.i((B6.a) item2);
        java.util.List list2 = this.i;
        P0.a$b$b item3 = new P0.a$b$b(list2);
        item.i((B6.a) item3);
        java.util.List list3 = this.j;
        P0.a$b$c item4 = new P0.a$b$c(list3);
        item.i((B6.a) item4);
        java.util.List list4 = this.k;
        P0.a$b$d item5 = new P0.a$b$d(list4);
        item.i((B6.a) item5);
        boolean flag = this.l;
        P0.a$b$e item6 = new P0.a$b$e(flag);
        item.i((B6.a) item6);
    }

    public Object invoke(Object object) {
        X2.e item = (X2.e) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
