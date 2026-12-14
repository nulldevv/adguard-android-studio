package I7;

/** KotlinTypeFactory.kt */
public final class Q extends I7.s {
    public final I7.d0 j;

    public Q(I7.O delegate, I7.d0 attributes) {
        super(delegate);
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        kotlin.jvm.internal.p.f((Object) attributes, "attributes");
        this.j = attributes;
    }

    public I7.d0 I0() {
        return this.j;
    }

    public I7.r U0(I7.O item) {
        I7.Q item2 = this.V0(item);
        return item2;
    }

    public I7.Q V0(I7.O delegate) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        I7.d0 item = this.I0();
        return new I7.Q(delegate, item);
    }
}
