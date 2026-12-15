package o8;

import A8.G;
import A8.O;
import J7.H;
import kotlin.jvm.internal.p;

/** constantValues.kt */
public final class d extends o {
    public d(byte octet) {
        super(octet);
    }

    public G a(H value) {
        return this.c(value);
    }

    public O c(H module) {
        p.g(module, "module");
        O value = module.o().t();
        p.f(value, "getByteType(...)");
        return value;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(((Number)this.b()).intValue());
        builder.append(".toByte()");
        return builder.toString();
    }
}
