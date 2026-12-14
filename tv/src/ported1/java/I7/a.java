package I7;

/** SpecialTypes.kt */
public final class a extends I7.r {
    public final I7.O i;
    public final I7.O j;

    public a(I7.O delegate, I7.O abbreviation) {
        super();
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        kotlin.jvm.internal.p.f((Object) abbreviation, "abbreviation");
        this.i = delegate;
        this.j = abbreviation;
    }

    public I7.G L0(J7.g item) {
        I7.a item2 = this.X0(item);
        return item2;
    }

    public I7.w0 N0(boolean flag) {
        I7.a item = this.W0(flag);
        return item;
    }

    public I7.w0 O0(J7.g item) {
        I7.a item2 = this.X0(item);
        return item2;
    }

    public I7.w0 P0(I7.d0 item) {
        I7.O item2 = this.R0(item);
        return item2;
    }

    public I7.O Q0(boolean flag) {
        I7.a item = this.W0(flag);
        return item;
    }

    public I7.O R0(I7.d0 newAttributes) {
        kotlin.jvm.internal.p.f((Object) newAttributes, "newAttributes");
        I7.O item = this.S0();
        I7.O item2 = item.R0(newAttributes);
        I7.O item3 = this.j;
        I7.a item4 = new I7.a(item2, item3);
        return item4;
    }

    public I7.O S0() {
        return this.i;
    }

    public final I7.O T() {
        return this.S0();
    }

    public I7.O T0(J7.g item) {
        I7.a item2 = this.X0(item);
        return item2;
    }

    public I7.r U0(I7.O item) {
        I7.a item2 = this.Y0(item);
        return item2;
    }

    public final I7.O V0() {
        return this.j;
    }

    public I7.a W0(boolean flag) {
        I7.O item = this.S0();
        I7.O item2 = item.Q0(flag);
        I7.O item3 = this.j;
        I7.O item4 = item3.Q0(flag);
        return new I7.a(item2, item4);
    }

    public I7.a X0(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        I7.O item = this.S0();
        I7.G item2 = kotlinTypeRefiner.h((M7.i) item);
        kotlin.jvm.internal.p.d((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        I7.O item3 = (I7.O) item2;
        I7.O item4 = this.j;
        I7.G item5 = kotlinTypeRefiner.h((M7.i) item4);
        kotlin.jvm.internal.p.d((Object) item5, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        I7.O item6 = (I7.O) item5;
        return new I7.a(item3, item6);
    }

    public I7.a Y0(I7.O delegate) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        I7.O item = this.j;
        return new I7.a(delegate, item);
    }
}
