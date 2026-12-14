package m1;

/** BaseRespawnConfigurator.kt */
public final class d$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final s1.a e;
    public final m1.d i;
    public final android.content.Context j;
    public final t4.c k;

    public d$g(s1.a item, m1.d item2, android.content.Context context, t4.c item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = context;
        this.k = item3;
    }

    public final void a(X2.a item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$listPrinter");
        ((X2.d) item).h("App information");
        s1.a item2 = this.e;
        m1.d$g$a item3 = new m1.d$g$a(item2);
        item.i((B6.a) item3);
        m1.d item4 = this.i;
        m1.d$g$b item5 = new m1.d$g$b(item4);
        item.i((B6.a) item5);
        m1.d$g$c item6 = m1.d$g$c.e;
        item.i((B6.a) item6);
        m1.d$g$d item7 = m1.d$g$d.e;
        item.i((B6.a) item7);
        android.content.Context context = this.j;
        m1.d$g$e item8 = new m1.d$g$e(context);
        item.i((B6.a) item8);
        t4.c item9 = this.k;
        m1.d$g$f item10 = new m1.d$g$f(item9);
        item.i((B6.a) item10);
        m1.d$g$g item11 = m1.d$g$g.e;
        item.i((B6.a) item11);
    }

    public Object invoke(Object object) {
        X2.a item = (X2.a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
