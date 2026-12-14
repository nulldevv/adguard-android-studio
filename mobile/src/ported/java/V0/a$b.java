package V0;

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

    public final void a(U3.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$tablePrinter");
        ((U3.d) item).h("DNSProxy configuration");
        java.util.List list = this.e;
        V0.a$b$a item2 = new V0.a$b$a(list);
        item.i((t7.a) item2);
        java.util.List list2 = this.i;
        V0.a$b$b item3 = new V0.a$b$b(list2);
        item.i((t7.a) item3);
        java.util.List list3 = this.j;
        V0.a$b$c item4 = new V0.a$b$c(list3);
        item.i((t7.a) item4);
        java.util.List list4 = this.k;
        V0.a$b$d item5 = new V0.a$b$d(list4);
        item.i((t7.a) item5);
        boolean flag = this.l;
        V0.a$b$e item6 = new V0.a$b$e(flag);
        item.i((t7.a) item6);
    }

    public Object invoke(Object object) {
        U3.e item = (U3.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
