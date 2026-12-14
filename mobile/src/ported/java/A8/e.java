package A8;

/** StubTypes.kt */
public abstract class e extends A8.O {
    public static final A8.e$a l;
    public final B8.n i;
    public final boolean j;
    public final t8.h k;

    static {
        A8.e$a item = new A8.e$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public e(B8.n originalTypeVariable, boolean flag) {
        super();
        kotlin.jvm.internal.p.g((Object) originalTypeVariable, "originalTypeVariable");
        this.i = originalTypeVariable;
        this.j = flag;
        C8.g item = C8.g.STUB_TYPE_SCOPE;
        String text = originalTypeVariable.toString();
        String[] array = new String[] {text};
        C8.f item2 = C8.k.b(item, array);
        this.k = item2;
    }

    public java.util.List H0() {
        return f7.q.m();
    }

    public A8.d0 I0() {
        A8.d0$a item = A8.d0.i;
        return item.i();
    }

    public boolean K0() {
        return this.j;
    }

    public A8.G L0(B8.g item) {
        A8.e item2 = this.U0(item);
        return item2;
    }

    public A8.w0 N0(boolean flag) {
        A8.O item = this.Q0(flag);
        return item;
    }

    public A8.w0 O0(B8.g item) {
        A8.e item2 = this.U0(item);
        return item2;
    }

    public A8.w0 P0(A8.d0 item) {
        A8.O item2 = this.R0(item);
        return item2;
    }

    public A8.O Q0(boolean flag) {
        boolean flag2 = this.K0();
        if (flag != flag2) {
            A8.e item = this.T0(flag);
            return item;
        }
        return this;
    }

    public A8.O R0(A8.d0 newAttributes) {
        kotlin.jvm.internal.p.g((Object) newAttributes, "newAttributes");
        return this;
    }

    public final B8.n S0() {
        return this.i;
    }

    public abstract A8.e T0(boolean flag);

    public A8.e U0(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    public t8.h p() {
        return this.k;
    }
}
