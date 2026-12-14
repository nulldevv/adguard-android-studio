package I7;

/** KotlinTypeFactory.kt */
public final class M extends I7.s {
    public M(I7.O delegate) {
        super(delegate);
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
    }

    public boolean K0() {
        return true;
    }

    public I7.r U0(I7.O item) {
        I7.M item2 = this.V0(item);
        return item2;
    }

    public I7.M V0(I7.O delegate) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        return new I7.M(delegate);
    }
}
