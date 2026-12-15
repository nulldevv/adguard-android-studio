package I7;

import kotlin.jvm.internal.p;

/** TypeCapabilities.kt */
public final class f0 {
    private f0() {}

    public static final n a(G value) {
        p.f(value, "<this>");
        w0 value2 = value.M0();
        boolean flag = value2 instanceof n;
        Object value3 = null;
        n value4;
        if (flag) {
            value4 = (n)value2;
        } else {
            value4 = null;
        }

        n value5 = (n)value3;
        if (value4 != null) {
            value5 = (n)value3;
            if (value4.y0()) {
                value5 = value4;
            }
        }

        return value5;
    }

    public static final boolean b(G value) {
        p.f(value, "<this>");
        w0 value2 = value.M0();
        n value3;
        if (value2 instanceof n) {
            value3 = (n)value2;
        } else {
            value3 = null;
        }

        boolean flag;
        if (value3 != null) {
            flag = value3.y0();
        } else {
            flag = false;
        }

        return flag;
    }
}
