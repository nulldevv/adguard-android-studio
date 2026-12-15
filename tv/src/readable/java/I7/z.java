package I7;

import M7.i;
import M7.j;
import M7.m;
import M7.n;
import java.util.HashSet;
import kotlin.jvm.internal.p;

/** expandedTypeUtils.kt */
public final class z {
    private z() {}

    public static final i a(r0 value, i inlineClassType) {
        p.f(value, "<this>");
        p.f(inlineClassType, "inlineClassType");
        return b(value, inlineClassType, new HashSet());
    }

    public static final i b(r0 value, i value2, HashSet hashSet) {
        m value3 = value.n(value2);
        if (!hashSet.add(value3)) {
            return null;
        } else {
            n value4 = value.B(value3);
            i value5;
            if (value4 != null) {
                i value6 = value.d0(value4);
                i value7 = b(value, value6, hashSet);
                if (value7 == null) {
                    return null;
                }

                boolean flag = value.e0(value.n(value6)) || value6 instanceof j && value.I((j)value6);

                if (value7 instanceof j && value.I((j)value7) && value.c0(value2) && flag) {
                    return value.N(value6);
                }

                value5 = value7;
                if (!value.c0(value7)) {
                    if (value.m(value2)) {
                        return value.N(value7);
                    }

                    value5 = value7;
                }
            } else {
                if (!value.e0(value3)) {
                    return value2;
                }

                i value8 = value.O(value2);
                if (value8 == null) {
                    return null;
                }

                value5 = b(value, value8, hashSet);
                if (value5 == null) {
                    return null;
                }

                if (value.c0(value2)) {
                    if (!value.c0(value5)) {
                        i value9;
                        if (value5 instanceof j && value.I((j)value5)) {
                            value9 = value2;
                        } else {
                            value9 = value.N(value5);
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
