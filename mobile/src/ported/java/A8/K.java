package A8;

/** KotlinTypeFactory.kt */
public final class K extends A8.s {
    public K(A8.O delegate) {
        super(delegate);
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
    }

    public boolean K0() {
        return false;
    }

    public A8.r U0(A8.O item) {
        A8.K item2 = this.V0(item);
        return item2;
    }

    public A8.K V0(A8.O delegate) {
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        return new A8.K(delegate);
    }
}
