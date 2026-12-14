package B3;

/** SingleChoiceDialogInflater.kt */
public final class u$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final B3.s e;
    public final z3.b i;

    public u$a(B3.s item, z3.b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(L3.k item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$linearRecycler");
        B3.s item2 = this.e;
        z3.b item3 = this.i;
        B3.u$a$a item4 = new B3.u$a$a(item2, item3);
        ((L3.a) item).n((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        L3.k item = (L3.k) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
