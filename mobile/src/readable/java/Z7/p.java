package Z7;

import f7.q;
import i8.c;

/** javaLoading.kt */
public final class p {
    private p() {}

    public static final boolean a(r value) {
        B value2 = (B)q.O0(value.i());
        j value3 = null;
        x type;
        if (value2 != null) {
            type = value2.getType();
        } else {
            type = null;
        }

        if (type instanceof j) {
            value3 = (j)type;
        }

        boolean flag = false;
        if (value3 == null) {
            return false;
        } else {
            i value4 = value3.e();
            boolean flag2 = flag;
            if (value4 instanceof g) {
                c value5 = ((g)value4).d();
                flag2 = flag;
                if (value5 != null) {
                    flag2 = flag;
                    if (kotlin.jvm.internal.p.b(value5.b(), "java.lang.Object")) {
                        flag2 = true;
                    }
                }
            }

            return flag2;
        }
    }

    public static final boolean b(r value) {
        String name = value.getName().d();
        int number = name.hashCode();
        if (number != -1776922004) {
            if (number != -1295482945) {
                if (number == 147696667 && name.equals("hashCode")) {
                    return value.i().isEmpty();
                }
            } else if (name.equals("equals")) {
                return a(value);
            }
        } else if (name.equals("toString")) {
            return value.i().isEmpty();
        }

        return false;
    }

    public static final boolean c(Z7.q value) {
        kotlin.jvm.internal.p.g(value, "<this>");
        boolean flag = value.P().H() && value instanceof r && b((r)value);

        return flag;
    }
}
