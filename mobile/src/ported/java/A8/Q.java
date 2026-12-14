package A8;

/** KotlinTypeFactory.kt */
public final class Q extends A8.s {
    public final A8.d0 j;

    public Q(A8.O delegate, A8.d0 attributes) {
        super(delegate);
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        kotlin.jvm.internal.p.g((Object) attributes, "attributes");
        this.j = attributes;
    }

    public A8.d0 I0() {
        return this.j;
    }

    public A8.r U0(A8.O item) {
        A8.Q item2 = this.V0(item);
        return item2;
    }

    public A8.Q V0(A8.O delegate) {
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        A8.d0 item = this.I0();
        return new A8.Q(delegate, item);
    }
}
