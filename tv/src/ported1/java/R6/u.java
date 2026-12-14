package R6;

/** DescriptorVisibility.kt */
public abstract class u {
    public u() {}

    public final Integer a(R6.u visibility) {
        kotlin.jvm.internal.p.f((Object) visibility, "visibility");
        R6.o0 item = this.b();
        R6.o0 item2 = visibility.b();
        return item.a(item2);
    }

    public abstract R6.o0 b();

    public abstract String c();

    public final boolean d() {
        R6.o0 item = this.b();
        return item.c();
    }

    public abstract boolean e(C7.g item, R6.q item2, R6.m item3, boolean flag);

    public abstract R6.u f();

    public final String toString() {
        R6.o0 item = this.b();
        return item.toString();
    }
}
