package w7;

import I7.G;
import I7.O;
import R6.H;

/** constantValues.kt */
public final class u extends o {
    public u(short number) {
        super(number);
    }

    public G a(H value) {
        return this.c(value);
    }

    public O c(H module) {
        kotlin.jvm.internal.p.f(module, "module");
        O value = module.n().T();
        kotlin.jvm.internal.p.e(value, "getShortType(...)");
        return value;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(((Number)this.b()).intValue());
        builder.append(".toShort()");
        return builder.toString();
    }
}
