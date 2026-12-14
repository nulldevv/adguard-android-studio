package f7;

/** JavaTypeResolver.kt */
public final class d$a extends kotlin.jvm.internal.r implements B6.a {
    public final f7.d e;
    public final R6.g0 i;
    public final f7.a j;
    public final I7.h0 k;
    public final h7.j l;

    public d$a(f7.d item, R6.g0 item2, f7.a item3, I7.h0 item4, h7.j item5) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = item5;
    }

    public final I7.G a() {
        f7.d item = this.e;
        I7.k0 item2 = f7.d.a(item);
        R6.g0 item3 = this.i;
        f7.a item4 = this.j;
        I7.h0 item5 = this.k;
        R6.h item6 = item5.q();
        if (item6 == null) {
            f7.a item7 = item4.k((I7.O) null);
            h7.j item8 = this.l;
            boolean flag = item8.z();
            f7.a item9 = item7.j(flag);
            return item2.c(item3, (I7.y) item9);
        }
        I7.O item10 = item6.r();
        f7.a item11 = item4.k(item10);
        h7.j item12 = this.l;
        boolean flag2 = item12.z();
        f7.a item13 = item11.j(flag2);
        return item2.c(item3, (I7.y) item13);
    }

    public Object invoke() {
        I7.G item = this.a();
        return item;
    }
}
