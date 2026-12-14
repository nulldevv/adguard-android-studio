package I7;

/** KotlinTypeFactory.kt */
public final class K extends I7.s {
    public K(I7.O delegate) {
        super(delegate);
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
    }

    public boolean K0() {
        return false;
    }

    public I7.r U0(I7.O item) {
        I7.K item2 = this.V0(item);
        return item2;
    }

    public I7.K V0(I7.O delegate) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        return new I7.K(delegate);
    }
}
