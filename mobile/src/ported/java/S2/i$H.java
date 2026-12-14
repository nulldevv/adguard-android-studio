package S2;

/** SecurityCertificateViewModel.kt */
public final class i$H extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I5.b e;
    public final int i;
    public final S2.i j;
    public final boolean k;
    public final boolean l;

    public i$H(I5.b item, int value, S2.i item2, boolean flag, boolean flag2) {
        super(1);
        this.e = item;
        this.i = value;
        this.j = item2;
        this.k = flag;
        this.l = flag2;
    }

    public final S2.i$d a(java.util.Date it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        J.p$a item = J.p.Companion;
        I5.b item2 = this.e;
        I5.b$c item3 = (I5.b$c) item2;
        I5.b$b item4 = item3.a();
        int value = this.i;
        J.p item5 = item.a(item4, value);
        S2.i item6 = this.j;
        boolean flag = S2.i.a(item6, it);
        boolean flag2 = this.k;
        boolean flag3 = this.l;
        I5.b item7 = this.e;
        I5.b$c item8 = (I5.b$c) item7;
        I5.b$b item9 = item8.a();
        S2.i$d$b$b item10 = new S2.i$d$b$b(it, item5, flag, flag2, flag3, item9);
        return item10;
    }

    public Object invoke(Object object) {
        java.util.Date date = (java.util.Date) object;
        S2.i$d item = this.a(date);
        return item;
    }
}
