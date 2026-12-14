package I7;

/** StubTypes.kt */
public abstract class e extends I7.O {
    public static final I7.e$a l;
    public final J7.n i;
    public final boolean j;
    public final B7.h k;

    static {
        I7.e$a item = new I7.e$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public e(J7.n originalTypeVariable, boolean flag) {
        super();
        kotlin.jvm.internal.p.f((Object) originalTypeVariable, "originalTypeVariable");
        this.i = originalTypeVariable;
        this.j = flag;
        K7.g item = K7.g.STUB_TYPE_SCOPE;
        String text = originalTypeVariable.toString();
        String[] array = new String[] {text};
        K7.f item2 = K7.k.b(item, array);
        this.k = item2;
    }

    public java.util.List H0() {
        return n6.q.m();
    }

    public I7.d0 I0() {
        I7.d0$a item = I7.d0.i;
        return item.i();
    }

    public boolean K0() {
        return this.j;
    }

    public I7.G L0(J7.g item) {
        I7.e item2 = this.U0(item);
        return item2;
    }

    public I7.w0 N0(boolean flag) {
        I7.O item = this.Q0(flag);
        return item;
    }

    public I7.w0 O0(J7.g item) {
        I7.e item2 = this.U0(item);
        return item2;
    }

    public I7.w0 P0(I7.d0 item) {
        I7.O item2 = this.R0(item);
        return item2;
    }

    public I7.O Q0(boolean flag) {
        boolean flag2 = this.K0();
        if (flag != flag2) {
            I7.e item = this.T0(flag);
            return item;
        }
        return this;
    }

    public I7.O R0(I7.d0 newAttributes) {
        kotlin.jvm.internal.p.f((Object) newAttributes, "newAttributes");
        return this;
    }

    public final J7.n S0() {
        return this.i;
    }

    public abstract I7.e T0(boolean flag);

    public I7.e U0(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    public B7.h o() {
        return this.k;
    }
}
