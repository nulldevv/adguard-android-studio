package H0;

/** PlusState.kt */
public final class i$h$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H0.i e;

    public i$h$b(H0.i item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        H0.i item = this.e;
        H0.i$e item2 = (H0.i$e) item;
        String text = item2.a();
        it.b("licenseKey", text);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
