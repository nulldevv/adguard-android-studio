package O7;

import I7.h0;
import I7.i0;
import I7.l0;
import I7.n0;
import I7.x0;
import kotlin.jvm.internal.p;
import v7.b;

/** CapturedTypeApproximation.kt */
public final class b$c extends i0 {
    public l0 k(h0 key) {
        p.f(key, "key");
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
