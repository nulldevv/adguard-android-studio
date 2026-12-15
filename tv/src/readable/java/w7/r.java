package w7;

import I7.G;
import I7.O;
import R6.H;

/** constantValues.kt */
public final class r extends o {
    public r(long number) {
        super(number);
    }

    public G a(H value) {
        return this.c(value);
    }

    public O c(H module) {
        kotlin.jvm.internal.p.f(module, "module");
        O value = module.n().F();
        kotlin.jvm.internal.p.e(value, "getLongType(...)");
        return value;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(((Number)this.b()).longValue());
        builder.append(".toLong()");
        return builder.toString();
    }
}
