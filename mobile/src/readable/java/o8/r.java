package o8;

import A8.G;
import A8.O;
import J7.H;
import kotlin.jvm.internal.p;

/** constantValues.kt */
public final class r extends o {
    public r(long number) {
        super(number);
    }

    public G a(H value) {
        return this.c(value);
    }

    public O c(H module) {
        p.g(module, "module");
        O value = module.o().F();
        p.f(value, "getLongType(...)");
        return value;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(((Number)this.b()).longValue());
        builder.append(".toLong()");
        return builder.toString();
    }
}
