package n8;

import A8.G;
import A8.O;
import A8.d0;
import A8.h0;
import A8.l0;
import A8.w0;
import B8.g;
import C8.k;
import E8.d;
import f7.q;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** CapturedTypeConstructor.kt */
public final class a extends O implements d {
    public final l0 i;
    public final b j;
    public final boolean k;
    public final d0 l;

    public a(l0 typeProjection, b constructor, boolean flag, d0 attributes) {
        p.g(typeProjection, "typeProjection");
        p.g(constructor, "constructor");
        p.g(attributes, "attributes");
        this.i = typeProjection;
        this.j = constructor;
        this.k = flag;
        this.l = attributes;
    }

    public a(l0 value, b value2, boolean flag, d0 value3, int number, h value4) {
        this(value, (b)((number & 2) != 0 ? new c(value) : value2), ((number & 4) != 0 ? false : flag), ((number & 8) != 0 ? d0.i.i() : value3));
    }

    public List H0() {
        return q.m();
    }

    public d0 I0() {
        return this.l;
    }

    public h0 J0() {
        return this.S0();
    }

    public boolean K0() {
        return this.k;
    }

    public G L0(g value) {
        return this.U0(value);
    }

    public w0 N0(boolean flag) {
        return this.T0(flag);
    }

    public w0 O0(g value) {
        return this.U0(value);
    }

    public w0 P0(d0 value) {
        return this.R0(value);
    }

    public O Q0(boolean flag) {
        return this.T0(flag);
    }

    public O R0(d0 newAttributes) {
        p.g(newAttributes, "newAttributes");
        return new a(this.i, this.S0(), this.K0(), newAttributes);
    }

    public b S0() {
        return this.j;
    }

    public a T0(boolean flag) {
        return flag == this.K0() ? this : new a(this.i, this.S0(), flag, this.I0());
    }

    public a U0(g kotlinTypeRefiner) {
        p.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        l0 value = this.i.q(kotlinTypeRefiner);
        p.f(value, "refine(...)");
        return new a(value, this.S0(), this.K0(), this.I0());
    }

    public t8.h p() {
        return C8.k.a(C8.g.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Captured(");
        builder.append(this.i);
        builder.append(')');
        String text;
        if (this.K0()) {
            text = "?";
        } else {
            text = "";
        }

        builder.append(text);
        return builder.toString();
    }
}
