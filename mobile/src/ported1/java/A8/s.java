package A8;

/** KotlinTypeFactory.kt */
public abstract class s extends A8.r {
    public final A8.O i;

    public s(A8.O delegate) {
        super();
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        this.i = delegate;
    }

    public A8.w0 N0(boolean flag) {
        A8.O item = this.Q0(flag);
        return item;
    }

    public A8.w0 P0(A8.d0 item) {
        A8.O item2 = this.R0(item);
        return item2;
    }

    public A8.O Q0(boolean flag) {
        boolean flag2 = this.K0();
        if (flag != flag2) {
            A8.O item = this.S0();
            A8.O item2 = item.Q0(flag);
            A8.d0 item3 = this.I0();
            return item2.R0(item3);
        }
        return this;
    }

    public A8.O R0(A8.d0 newAttributes) {
        kotlin.jvm.internal.p.g((Object) newAttributes, "newAttributes");
        A8.d0 item = this.I0();
        if (newAttributes == item) {
            return this;
        }
        A8.Q item2 = new A8.Q((A8.O) this, newAttributes);
        return item2;
    }

    public A8.O S0() {
        return this.i;
    }
}
