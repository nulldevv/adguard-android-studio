package o8;

import A8.G;
import A8.O;
import J7.H;
import kotlin.jvm.internal.p;

/** constantValues.kt */
public final class m extends o {
    public m(int number) {
        super(number);
    }

    public G a(H value) {
        return this.c(value);
    }

    public O c(H module) {
        p.g(module, "module");
        O value = module.o().D();
        p.f(value, "getIntType(...)");
        return value;
    }
}
