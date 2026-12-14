package a7;

/** FieldOverridabilityCondition.kt */
public final class n implements u7.g {
    public n() {}

    public u7.g$b a(R6.a superDescriptor, R6.a subDescriptor, R6.e item) {
        kotlin.jvm.internal.p.f((Object) superDescriptor, "superDescriptor");
        kotlin.jvm.internal.p.f((Object) subDescriptor, "subDescriptor");
        boolean flag = subDescriptor instanceof R6.V;
        if (!flag) {
            return u7.g$b.UNKNOWN;
        }
        boolean flag2 = superDescriptor instanceof R6.V;
        if (flag2) {
            R6.V item2 = (R6.V) subDescriptor;
            q7.f item3 = ((R6.J) item2).getName();
            R6.V item4 = (R6.V) superDescriptor;
            q7.f item5 = ((R6.J) item4).getName();
            boolean flag3 = kotlin.jvm.internal.p.a((Object) item3, (Object) item5);
            if (flag3) {
                boolean flag4 = e7.c.a(item2);
                if (!flag4) {
                    boolean flag5 = e7.c.a(item2);
                    if (flag5) {
                        return u7.g$b.INCOMPATIBLE;
                    }
                    boolean flag6 = e7.c.a(item4);
                    if (!flag6) {
                        return u7.g$b.UNKNOWN;
                    }
                    return u7.g$b.INCOMPATIBLE;
                }
                boolean flag7 = e7.c.a(item4);
                if (!flag7) {
                    boolean flag8 = e7.c.a(item2);
                    if (flag8) {
                        return u7.g$b.INCOMPATIBLE;
                    }
                    boolean flag9 = e7.c.a(item4);
                    if (!flag9) {
                        return u7.g$b.UNKNOWN;
                    }
                    return u7.g$b.INCOMPATIBLE;
                }
                return u7.g$b.OVERRIDABLE;
            }
            return u7.g$b.UNKNOWN;
        }
        return u7.g$b.UNKNOWN;
    }

    public u7.g$a b() {
        return u7.g$a.BOTH;
    }
}
