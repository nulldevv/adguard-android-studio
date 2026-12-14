package N0;

/** PlusState.kt */
public final class k$h$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.k e;

    public k$h$b(N0.k item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        N0.k item = this.e;
        N0.k$e item2 = (N0.k$e) item;
        String text = item2.a();
        it.e("licenseKey", text);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
