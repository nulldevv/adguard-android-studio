package M4;

/** PopupRecyclerPackager.kt */
public final class e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final M4.e e;

    public e$c(M4.e item) {
        super(1);
        this.e = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        M4.e item2 = this.e;
        M4.e$c$a item3 = new M4.e$c$a(item2);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        M4.e$c$b item4 = M4.e$c$b.e;
        ((N4.a) item).p((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
