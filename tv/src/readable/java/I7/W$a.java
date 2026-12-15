package I7;

import R6.g0;
import R6.h;
import java.util.List;
import kotlin.jvm.internal.p;

/** StarProjectionImpl.kt */
public final class W$a extends i0 {
    public final List d;

    public W$a(List list) {
        this.d = list;
    }

    public l0 k(h0 key) {
        p.f(key, "key");
        l0 value;
        if (this.d.contains(key)) {
            h value2 = key.q();
            p.d(value2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            value = t0.s((g0)value2);
        } else {
            value = null;
        }

        return value;
    }
}
