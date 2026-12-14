package u2;

/** RelatedToAnnoyanceFiltersConsentExtensions.kt */
public final class g$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final String i;
    public final p0.a j;

    public g$c$a$a(java.util.List list, String text, p0.a item) {
        super(1);
        this.e = list;
        this.i = text;
        this.j = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        java.util.List list = this.e;
        String text = this.i;
        p0.a item2 = this.j;
        u2.g$c$a$a$a item3 = new u2.g$c$a$a$a(list, text, item2);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        u2.g$c$a$a$b item4 = u2.g$c$a$a$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item4);
        u2.g$c$a$a$c item5 = u2.g$c$a$a$c.e;
        ((N4.a) item).N((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
