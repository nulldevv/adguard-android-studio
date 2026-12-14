package S2;

/** SecurityCertificateViewModel.kt */
public final class i$D extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J.p e;
    public final S2.i i;
    public final boolean j;
    public final boolean k;
    public final I5.b l;

    public i$D(J.p item, S2.i item2, boolean flag, boolean flag2, I5.b item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = flag;
        this.k = flag2;
        this.l = item3;
    }

    public final S2.i$d a(java.util.Date it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        J.p item = this.e;
        S2.i item2 = this.i;
        boolean flag = S2.i.a(item2, it);
        boolean flag2 = this.j;
        boolean flag3 = this.k;
        I5.b item3 = this.l;
        I5.b$c item4 = (I5.b$c) item3;
        I5.b$b item5 = item4.a();
        S2.i$d$b$g item6 = new S2.i$d$b$g(it, item, flag, flag2, flag3, item5);
        return item6;
    }

    public Object invoke(Object object) {
        java.util.Date date = (java.util.Date) object;
        S2.i$d item = this.a(date);
        return item;
    }
}
