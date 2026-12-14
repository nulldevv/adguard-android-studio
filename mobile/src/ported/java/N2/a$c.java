package N2;

/** ExportViewModel.kt */
public final class a$c extends kotlin.jvm.internal.r implements t7.a {
    public final N2.a e;
    public final O2.b i;

    public a$c(N2.a item, O2.b item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        N2.a item = this.e;
        L.q item2 = N2.a.n(item);
        O2.b item3 = this.i;
        android.net.Uri uri = item3.b();
        O2.b item4 = this.i;
        j0.d item5 = item4.a();
        j0.c item6 = item2.g(uri, item5);
        j0.c$c item7 = j0.c$c.b;
        boolean flag = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
        if (flag) {
            N2.a item8 = this.e;
            f5.a item9 = N2.a.m(item8);
            N2.a$c$a item10 = new N2.a$c$a(item6);
            item9.d((kotlin.jvm.functions.Function1) item10);
            return;
        }
        N2.a item11 = this.e;
        L.q item12 = N2.a.n(item11);
        O2.b item13 = this.i;
        android.net.Uri uri2 = item13.b();
        item12.e(uri2);
        N2.a item14 = this.e;
        f5.a item15 = N2.a.m(item14);
        N2.a$c$a item16 = new N2.a$c$a(item6);
        item15.d((kotlin.jvm.functions.Function1) item16);
    }
}
