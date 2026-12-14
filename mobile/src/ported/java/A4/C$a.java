package A4;

/** SingleChoiceDialogInflater.kt */
public final class C$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A4.z e;
    public final y4.b i;

    public C$a(A4.z item, y4.b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        A4.z item2 = this.e;
        y4.b item3 = this.i;
        A4.C$a$a item4 = new A4.C$a$a(item2, item3);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
