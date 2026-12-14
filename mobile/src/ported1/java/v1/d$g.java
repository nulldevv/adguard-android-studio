package v1;

/** BaseRespawnConfigurator.kt */
public final class d$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final D1.a e;
    public final v1.d i;
    public final android.content.Context j;
    public final x5.c k;

    public d$g(D1.a item, v1.d item2, android.content.Context context, x5.c item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = context;
        this.k = item3;
    }

    public final void a(U3.a item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$listPrinter");
        ((U3.d) item).h("App information");
        D1.a item2 = this.e;
        v1.d$g$a item3 = new v1.d$g$a(item2);
        item.i((t7.a) item3);
        v1.d item4 = this.i;
        v1.d$g$b item5 = new v1.d$g$b(item4);
        item.i((t7.a) item5);
        v1.d$g$c item6 = v1.d$g$c.e;
        item.i((t7.a) item6);
        v1.d$g$d item7 = v1.d$g$d.e;
        item.i((t7.a) item7);
        android.content.Context context = this.j;
        v1.d$g$e item8 = new v1.d$g$e(context);
        item.i((t7.a) item8);
        x5.c item9 = this.k;
        v1.d$g$f item10 = new v1.d$g$f(item9);
        item.i((t7.a) item10);
        v1.d$g$g item11 = v1.d$g$g.e;
        item.i((t7.a) item11);
    }

    public Object invoke(Object object) {
        U3.a item = (U3.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
