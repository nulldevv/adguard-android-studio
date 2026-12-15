package o8;

import A8.G;
import A8.O;
import J7.H;
import kotlin.jvm.internal.p;

/** constantValues.kt */
public final class l extends g {
    public l(float amount) {
        super(amount);
    }

    public G a(H value) {
        return this.c(value);
    }

    public O c(H module) {
        p.g(module, "module");
        O value = module.o().B();
        p.f(value, "getFloatType(...)");
        return value;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(((Number)this.b()).floatValue());
        builder.append(".toFloat()");
        return builder.toString();
    }
}
