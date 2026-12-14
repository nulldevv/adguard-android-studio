package X7;

/** JavaTypeResolver.kt */
public final class d$a extends kotlin.jvm.internal.r implements t7.a {
    public final X7.d e;
    public final J7.g0 i;
    public final X7.a j;
    public final A8.h0 k;
    public final Z7.j l;

    public d$a(X7.d item, J7.g0 item2, X7.a item3, A8.h0 item4, Z7.j item5) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = item5;
    }

    public final A8.G a() {
        X7.d item = this.e;
        A8.k0 item2 = X7.d.a(item);
        J7.g0 item3 = this.i;
        X7.a item4 = this.j;
        A8.h0 item5 = this.k;
        J7.h item6 = item5.r();
        if (item6 == null) {
            X7.a item7 = item4.k((A8.O) null);
            Z7.j item8 = this.l;
            boolean flag = item8.z();
            X7.a item9 = item7.j(flag);
            return item2.c(item3, (A8.y) item9);
        }
        A8.O item10 = item6.r();
        X7.a item11 = item4.k(item10);
        Z7.j item12 = this.l;
        boolean flag2 = item12.z();
        X7.a item13 = item11.j(flag2);
        return item2.c(item3, (A8.y) item13);
    }

    public Object invoke() {
        A8.G item = this.a();
        return item;
    }
}
