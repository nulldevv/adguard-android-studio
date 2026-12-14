package P;

/** TempDatabaseAdapter.kt */
public final class b$b extends kotlin.jvm.internal.r implements t7.a {
    public final P.b e;

    public b$b(P.b item) {
        super(0);
        this.e = item;
    }

    public final h4.b a() {
        P.b item = this.e;
        l4.c item2 = P.b.f(item);
        l4.e item3 = item2.s();
        l4.e item4 = item3.b("databases");
        l4.e item5 = item4.b("impex_virtual.db");
        h4.c item6 = new h4.c(item5);
        P.b item7 = this.e;
        l4.c item8 = P.b.f(item7);
        P.b item9 = this.e;
        e4.f item10 = P.b.i(item9);
        P.b item11 = this.e;
        m3.N item12 = P.b.n(item11);
        return new h4.b(item6, item8, item10, item12);
    }

    public Object invoke() {
        h4.b item = this.a();
        return item;
    }
}
