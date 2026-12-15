package w7;

import I7.G;
import I7.O;
import R6.H;

/** constantValues.kt */
public final class i extends g {
    public i(double amount) {
        super(amount);
    }

    public G a(H value) {
        return this.c(value);
    }

    public O c(H module) {
        kotlin.jvm.internal.p.f(module, "module");
        O value = module.n().z();
        kotlin.jvm.internal.p.e(value, "getDoubleType(...)");
        return value;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(((Number)this.b()).doubleValue());
        builder.append(".toDouble()");
        return builder.toString();
    }
}
