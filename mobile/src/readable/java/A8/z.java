package A8;

import E8.i;
import E8.j;
import E8.n;
import java.util.HashSet;
import kotlin.jvm.internal.p;

/** expandedTypeUtils.kt */
public final class z {
    private z() {}

    public static final i a(r0 value, i inlineClassType) {
        p.g(value, "<this>");
        p.g(inlineClassType, "inlineClassType");
        return b(value, inlineClassType, new HashSet());
    }

    public static final i b(r0 value, i value2, HashSet hashSet) {
        E8.m value3 = value.p0(value2);
        if (!hashSet.add(value3)) {
            return null;
        } else {
            n value4 = value.y0(value3);
            i value5;
            if (value4 != null) {
                i value6 = value.b0(value4);
                i value7 = b(value, value6, hashSet);
                if (value7 == null) {
                    return null;
                }

                boolean flag = value.h0(value.p0(value6)) || value6 instanceof j && value.r((j)value6);

                if (value7 instanceof j && value.r((j)value7) && value.E0(value2) && flag) {
                    return value.C0(value6);
                }

                value5 = value7;
                if (!value.E0(value7)) {
                    if (value.r0(value2)) {
                        return value.C0(value7);
                    }

                    value5 = value7;
                }
            } else {
                if (!value.h0(value3)) {
                    return value2;
                }

                i value8 = value.y(value2);
                if (value8 == null) {
                    return null;
                }

                value5 = b(value, value8, hashSet);
                if (value5 == null) {
                    return null;
                }

                if (value.E0(value2)) {
                    if (!value.E0(value5)) {
                        i value9;
                        if (value5 instanceof j && value.r((j)value5)) {
                            value9 = value2;
                        } else {
                            value9 = value.C0(value5);
                        }

                        return value9;
                    }

                    return value2;
                }
            }

            return value5;
        }
    }
}
