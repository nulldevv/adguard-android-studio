package U6;

import I7.o0;
import J7.g;
import R6.e;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** ModuleAwareClassDescriptor.kt */
public final class t$a {
    public t$a() {
    }

    public t$a(h value) {
        this();
    }

    public final B7.h a(e value, o0 typeSubstitution, g kotlinTypeRefiner) {
        p.f(value, "<this>");
        p.f(typeSubstitution, "typeSubstitution");
        p.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        t value2;
        if (value instanceof t) {
            value2 = (t)value;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            B7.h value3 = value2.E(typeSubstitution, kotlinTypeRefiner);
            if (value3 != null) {
                return value3;
            }
        }

        B7.h value4 = value.D(typeSubstitution);
        p.e(value4, "getMemberScope(...)");
        return value4;
    }

    public final B7.h b(e value, g kotlinTypeRefiner) {
        p.f(value, "<this>");
        p.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        t value2;
        if (value instanceof t) {
            value2 = (t)value;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            B7.h value3 = value2.n0(kotlinTypeRefiner);
            if (value3 != null) {
                return value3;
            }
        }

        B7.h value4 = value.B0();
        p.e(value4, "getUnsubstitutedMemberScope(...)");
        return value4;
    }
}
