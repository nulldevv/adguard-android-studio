package I7;

/** KotlinTypeFactory.kt */
public abstract class s extends I7.r {
    public final I7.O i;

    public s(I7.O delegate) {
        super();
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        this.i = delegate;
    }

    public I7.w0 N0(boolean flag) {
        I7.O item = this.Q0(flag);
        return item;
    }

    public I7.w0 P0(I7.d0 item) {
        I7.O item2 = this.R0(item);
        return item2;
    }

    public I7.O Q0(boolean flag) {
        boolean flag2 = this.K0();
        if (flag != flag2) {
            I7.O item = this.S0();
            I7.O item2 = item.Q0(flag);
            I7.d0 item3 = this.I0();
            return item2.R0(item3);
        }
        return this;
    }

    public I7.O R0(I7.d0 newAttributes) {
        kotlin.jvm.internal.p.f((Object) newAttributes, "newAttributes");
        I7.d0 item = this.I0();
        if (newAttributes == item) {
            return this;
        }
        I7.Q item2 = new I7.Q((I7.O) this, newAttributes);
        return item2;
    }

    public I7.O S0() {
        return this.i;
    }
}
