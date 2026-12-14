package S2;

/** ProxyServerEditViewModel.kt */
public final class f$e extends kotlin.jvm.internal.r implements t7.a {
    public final S2.f e;
    public final int i;

    public f$e(S2.f item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public final C5.b a() {
        S2.f item = this.e;
        I0.d item2 = S2.f.a(item);
        int value = this.i;
        I0.c item3 = item2.N7(value);
        return new C5.b((Object) item3);
    }

    public Object invoke() {
        C5.b item = this.a();
        return item;
    }
}
