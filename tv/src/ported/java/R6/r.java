package R6;

/** DescriptorVisibility.kt */
public abstract class r extends R6.u {
    public final R6.o0 a;

    public r(R6.o0 delegate) {
        super();
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        this.a = delegate;
    }

    public R6.o0 b() {
        return this.a;
    }

    public String c() {
        R6.o0 item = this.b();
        return item.b();
    }

    public R6.u f() {
        R6.o0 item = this.b();
        R6.o0 item2 = item.d();
        R6.u item3 = R6.t.j(item2);
        kotlin.jvm.internal.p.e((Object) item3, "toDescriptorVisibility(...)");
        return item3;
    }
}
