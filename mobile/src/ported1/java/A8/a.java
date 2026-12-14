package A8;

/** SpecialTypes.kt */
public final class a extends A8.r {
    public final A8.O i;
    public final A8.O j;

    public a(A8.O delegate, A8.O abbreviation) {
        super();
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        kotlin.jvm.internal.p.g((Object) abbreviation, "abbreviation");
        this.i = delegate;
        this.j = abbreviation;
    }

    public A8.G L0(B8.g item) {
        A8.a item2 = this.X0(item);
        return item2;
    }

    public A8.w0 N0(boolean flag) {
        A8.a item = this.W0(flag);
        return item;
    }

    public A8.w0 O0(B8.g item) {
        A8.a item2 = this.X0(item);
        return item2;
    }

    public A8.w0 P0(A8.d0 item) {
        A8.O item2 = this.R0(item);
        return item2;
    }

    public A8.O Q0(boolean flag) {
        A8.a item = this.W0(flag);
        return item;
    }

    public A8.O R0(A8.d0 newAttributes) {
        kotlin.jvm.internal.p.g((Object) newAttributes, "newAttributes");
        A8.O item = this.S0();
        A8.O item2 = item.R0(newAttributes);
        A8.O item3 = this.j;
        A8.a item4 = new A8.a(item2, item3);
        return item4;
    }

    public final A8.O S() {
        return this.S0();
    }

    public A8.O S0() {
        return this.i;
    }

    public A8.O T0(B8.g item) {
        A8.a item2 = this.X0(item);
        return item2;
    }

    public A8.r U0(A8.O item) {
        A8.a item2 = this.Y0(item);
        return item2;
    }

    public final A8.O V0() {
        return this.j;
    }

    public A8.a W0(boolean flag) {
        A8.O item = this.S0();
        A8.O item2 = item.Q0(flag);
        A8.O item3 = this.j;
        A8.O item4 = item3.Q0(flag);
        return new A8.a(item2, item4);
    }

    public A8.a X0(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        A8.O item = this.S0();
        A8.G item2 = kotlinTypeRefiner.h((E8.i) item);
        kotlin.jvm.internal.p.e((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        A8.O item3 = (A8.O) item2;
        A8.O item4 = this.j;
        A8.G item5 = kotlinTypeRefiner.h((E8.i) item4);
        kotlin.jvm.internal.p.e((Object) item5, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        A8.O item6 = (A8.O) item5;
        return new A8.a(item3, item6);
    }

    public A8.a Y0(A8.O delegate) {
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        A8.O item = this.j;
        return new A8.a(delegate, item);
    }
}
