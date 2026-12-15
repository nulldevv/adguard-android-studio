package e7;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** LazyJavaClassDescriptor.kt */
public final class f$f extends r implements Function1 {
    public final f e;

    public f$f(f value) {
        super(1);
        this.e = value;
    }

    public final g a(J7.g it) {
        p.f(it, "it");
        d7.g value = f.I0(this.e);
        f value2 = this.e;
        h7.g value3 = value2.M0();
        boolean flag = f.H0(this.e) != null;

        return new g(value, value2, value3, flag, f.J0(this.e));
    }

    public Object invoke(Object value) {
        return this.a((J7.g)value);
    }
}
