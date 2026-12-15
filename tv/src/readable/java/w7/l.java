package w7;

import I7.G;
import I7.O;
import R6.H;

/** constantValues.kt */
public final class l extends g {
    public l(float amount) {
        super(amount);
    }

    public G a(H value) {
        return this.c(value);
    }

    public O c(H module) {
        kotlin.jvm.internal.p.f(module, "module");
        O value = module.n().B();
        kotlin.jvm.internal.p.e(value, "getFloatType(...)");
        return value;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(((Number)this.b()).floatValue());
        builder.append(".toFloat()");
        return builder.toString();
    }
}
