package M7;

import A8.o0;
import B8.g;
import J7.e;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** ModuleAwareClassDescriptor.kt */
public final class t$a {
    public t$a() {
    }

    public t$a(h value) {
        this();
    }

    public final t8.h a(e value, o0 typeSubstitution, g kotlinTypeRefiner) {
        p.g(value, "<this>");
        p.g(typeSubstitution, "typeSubstitution");
        p.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        t value2;
        if (value instanceof t) {
            value2 = (t)value;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            t8.h value3 = value2.G(typeSubstitution, kotlinTypeRefiner);
            if (value3 != null) {
                return value3;
            }
        }

        t8.h value4 = value.x(typeSubstitution);
        p.f(value4, "getMemberScope(...)");
        return value4;
    }

    public final t8.h b(e value, g kotlinTypeRefiner) {
        p.g(value, "<this>");
        p.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        t value2;
        if (value instanceof t) {
            value2 = (t)value;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            t8.h value3 = value2.u0(kotlinTypeRefiner);
            if (value3 != null) {
                return value3;
            }
        }

        t8.h value4 = value.x0();
        p.f(value4, "getUnsubstitutedMemberScope(...)");
        return value4;
    }
}
