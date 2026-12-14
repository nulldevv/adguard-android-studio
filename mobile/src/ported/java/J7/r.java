package J7;

/** DescriptorVisibility.kt */
public abstract class r extends J7.u {
    public final J7.o0 a;

    public r(J7.o0 delegate) {
        super();
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        this.a = delegate;
    }

    public J7.o0 b() {
        return this.a;
    }

    public String c() {
        J7.o0 item = this.b();
        return item.b();
    }

    public J7.u f() {
        J7.o0 item = this.b();
        J7.o0 item2 = item.d();
        J7.u item3 = J7.t.j(item2);
        kotlin.jvm.internal.p.f((Object) item3, "toDescriptorVisibility(...)");
        return item3;
    }
}
