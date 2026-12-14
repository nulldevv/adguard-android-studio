package J7;

/** DescriptorVisibility.kt */
public abstract class u {
    public u() {}

    public final Integer a(J7.u visibility) {
        kotlin.jvm.internal.p.g((Object) visibility, "visibility");
        J7.o0 item = this.b();
        J7.o0 item2 = visibility.b();
        return item.a(item2);
    }

    public abstract J7.o0 b();

    public abstract String c();

    public final boolean d() {
        J7.o0 item = this.b();
        return item.c();
    }

    public abstract boolean e(u8.g item, J7.q item2, J7.m item3, boolean flag);

    public abstract J7.u f();

    public final String toString() {
        J7.o0 item = this.b();
        return item.toString();
    }
}
