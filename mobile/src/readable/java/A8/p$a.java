package A8;

import B8.i;
import B8.n;
import B8.o;
import J7.g0;
import M7.K;
import kotlin.jvm.internal.h;

/** SpecialTypes.kt */
public final class p$a {
    public p$a() {
    }

    public p$a(h value) {
        this();
    }

    public static p c(p$a value, w0 value2, boolean flag, boolean flag2, int number, Object value3) {
        if ((number & 2) != 0) {
            flag = false;
        }

        if ((number & 4) != 0) {
            flag2 = false;
        }

        return value.b(value2, flag, flag2);
    }

    public final boolean a(w0 value) {
        boolean flag;
        if (!(value.J0() instanceof n) && !(value.J0().r() instanceof g0) && !(value instanceof i) && !(value instanceof X)) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public final p b(w0 type, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g(type, "type");
        p value;
        if (type instanceof p) {
            value = (p)type;
        } else if (!flag2 && !this.d(type, flag)) {
            value = null;
        } else {
            if (type instanceof A) {
                A value2 = (A)type;
                kotlin.jvm.internal.p.b(value2.R0().J0(), value2.S0().J0());
            }

            value = new p(D.c(type).Q0(false), flag, null);
        }

        return value;
    }

    public final boolean d(w0 value, boolean flag) {
        if (!this.a(value)) {
            return false;
        } else if (value instanceof X) {
            return t0.l(value);
        } else {
            J7.h value2 = value.J0().r();
            K value3;
            if (value2 instanceof K) {
                value3 = (K)value2;
            } else {
                value3 = null;
            }

            if (value3 != null && !value3.Q0()) {
                return true;
            } else {
                return flag && value.J0().r() instanceof g0 ? t0.l(value) : o.a.a(value) ^ true;
            }
        }
    }
}
