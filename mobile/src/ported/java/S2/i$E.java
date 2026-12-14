package S2;

/** SecurityCertificateViewModel.kt */
public final class i$E extends kotlin.jvm.internal.r implements t7.a {
    public final J.p e;
    public final boolean i;
    public final boolean j;
    public final I5.b k;

    public i$E(J.p item, boolean flag, boolean flag2, I5.b item2) {
        super(0);
        this.e = item;
        this.i = flag;
        this.j = flag2;
        this.k = item2;
    }

    public final S2.i$d a() {
        J.p item = this.e;
        boolean flag = this.i;
        boolean flag2 = this.j;
        I5.b item2 = this.k;
        I5.b$c item3 = (I5.b$c) item2;
        I5.b$b item4 = item3.a();
        S2.i$d$b$i item5 = new S2.i$d$b$i(item, flag, flag2, item4);
        return item5;
    }

    public Object invoke() {
        S2.i$d item = this.a();
        return item;
    }
}
