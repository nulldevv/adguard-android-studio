package S2;

/** SecurityCertificateViewModel.kt */
public final class i$z extends kotlin.jvm.internal.r implements t7.a {
    public final I5.b e;
    public final int i;
    public final boolean j;
    public final boolean k;

    public i$z(I5.b item, int value, boolean flag, boolean flag2) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = flag;
        this.k = flag2;
    }

    public final S2.i$d a() {
        J.p$a item = J.p.Companion;
        I5.b item2 = this.e;
        I5.b$c item3 = (I5.b$c) item2;
        I5.b$b item4 = item3.a();
        int value = this.i;
        J.p item5 = item.a(item4, value);
        boolean flag = this.j;
        boolean flag2 = this.k;
        I5.b item6 = this.e;
        I5.b$c item7 = (I5.b$c) item6;
        I5.b$b item8 = item7.a();
        S2.i$d$b$i item9 = new S2.i$d$b$i(item5, flag, flag2, item8);
        return item9;
    }

    public Object invoke() {
        S2.i$d item = this.a();
        return item;
    }
}
