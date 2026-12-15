package f7;

import I7.s0;
import R6.g0;
import java.util.Set;
import kotlin.jvm.internal.p;
import n6.V;

/** JavaTypeAttributes.kt */
public final class b {
    private b() {}

    public static final a a(s0 value, boolean flag, boolean flag2, g0 value2) {
        p.f(value, "<this>");
        Set set;
        if (value2 != null) {
            set = V.c(value2);
        } else {
            set = null;
        }

        return new a(value, null, flag2, flag, set, null, 34, null);
    }

    public static a b(s0 value, boolean flag, boolean flag2, g0 value2, int number, Object value3) {
        if ((number & 1) != 0) {
            flag = false;
        }

        if ((number & 2) != 0) {
            flag2 = false;
        }

        if ((number & 4) != 0) {
            value2 = null;
        }

        return a(value, flag, flag2, value2);
    }
}
