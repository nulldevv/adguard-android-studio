package G8;

import A8.h0;
import A8.i0;
import A8.l0;
import A8.n0;
import A8.x0;
import kotlin.jvm.internal.p;
import n8.b;

/** CapturedTypeApproximation.kt */
public final class b$c extends i0 {
    public l0 k(h0 key) {
        p.g(key, "key");
        b value;
        if (key instanceof b) {
            value = (b)key;
        } else {
            value = null;
        }

        if (value == null) {
            return null;
        } else {
            return (l0)(value.b().b() ? new n0(x0.OUT_VARIANCE, value.b().getType()) : value.b());
        }
    }
}
