package R6;

import H7.n;
import I7.O;
import I7.h0;
import I7.x0;
import S6.g;
import java.util.List;
import kotlin.jvm.internal.p;
import q7.f;

/** typeParameterUtils.kt */
public final class c implements g0 {
    public final g0 e;
    public final m i;
    public final int j;

    public c(g0 originalDescriptor, m declarationDescriptor, int number) {
        p.f(originalDescriptor, "originalDescriptor");
        p.f(declarationDescriptor, "declarationDescriptor");
        this.e = originalDescriptor;
        this.i = declarationDescriptor;
        this.j = number;
    }

    public boolean B() {
        return this.e.B();
    }

    public Object N(o value, Object value2) {
        return this.e.N(value, value2);
    }

    public g0 a() {
        g0 value = this.e.a();
        p.e(value, "getOriginal(...)");
        return value;
    }

    public m b() {
        return this.i;
    }

    public n e0() {
        return this.e.e0();
    }

    public int f() {
        return this.j + this.e.f();
    }

    public g getAnnotations() {
        return this.e.getAnnotations();
    }

    public f getName() {
        return this.e.getName();
    }

    public b0 getSource() {
        return this.e.getSource();
    }

    public List getUpperBounds() {
        return this.e.getUpperBounds();
    }

    public h0 h() {
        return this.e.h();
    }

    public boolean j0() {
        return true;
    }

    public x0 m() {
        return this.e.m();
    }

    public O r() {
        return this.e.r();
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(this.e);
        builder.append("[inner-copy]");
        return builder.toString();
    }
}
