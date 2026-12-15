package J7;

import A8.O;
import A8.h0;
import A8.x0;
import K7.g;
import i8.f;
import java.util.List;
import kotlin.jvm.internal.p;
import z8.n;

/** typeParameterUtils.kt */
public final class c implements g0 {
    public final g0 e;
    public final m i;
    public final int j;

    public c(g0 originalDescriptor, m declarationDescriptor, int number) {
        p.g(originalDescriptor, "originalDescriptor");
        p.g(declarationDescriptor, "declarationDescriptor");
        this.e = originalDescriptor;
        this.i = declarationDescriptor;
        this.j = number;
    }

    public boolean D() {
        return this.e.D();
    }

    public g0 a() {
        g0 value = this.e.a();
        p.f(value, "getOriginal(...)");
        return value;
    }

    public m b() {
        return this.i;
    }

    public n b0() {
        return this.e.b0();
    }

    public int f() {
        return this.j + this.e.f();
    }

    public boolean g0() {
        return true;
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

    public x0 n() {
        return this.e.n();
    }

    public Object p0(o value, Object value2) {
        return this.e.p0(value, value2);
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
