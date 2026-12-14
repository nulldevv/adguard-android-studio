package S7;

/** FieldOverridabilityCondition.kt */
public final class n implements m8.g {
    public n() {}

    public m8.g$a a() {
        return m8.g$a.BOTH;
    }

    public m8.g$b b(J7.a superDescriptor, J7.a subDescriptor, J7.e item) {
        kotlin.jvm.internal.p.g((Object) superDescriptor, "superDescriptor");
        kotlin.jvm.internal.p.g((Object) subDescriptor, "subDescriptor");
        boolean flag = subDescriptor instanceof J7.V;
        if (!flag) {
            return m8.g$b.UNKNOWN;
        }
        boolean flag2 = superDescriptor instanceof J7.V;
        if (flag2) {
            J7.V item2 = (J7.V) subDescriptor;
            i8.f item3 = ((J7.J) item2).getName();
            J7.V item4 = (J7.V) superDescriptor;
            i8.f item5 = ((J7.J) item4).getName();
            boolean flag3 = kotlin.jvm.internal.p.b((Object) item3, (Object) item5);
            if (flag3) {
                boolean flag4 = W7.c.a(item2);
                if (!flag4) {
                    boolean flag5 = W7.c.a(item2);
                    if (flag5) {
                        return m8.g$b.INCOMPATIBLE;
                    }
                    boolean flag6 = W7.c.a(item4);
                    if (!flag6) {
                        return m8.g$b.UNKNOWN;
                    }
                    return m8.g$b.INCOMPATIBLE;
                }
                boolean flag7 = W7.c.a(item4);
                if (!flag7) {
                    boolean flag8 = W7.c.a(item2);
                    if (flag8) {
                        return m8.g$b.INCOMPATIBLE;
                    }
                    boolean flag9 = W7.c.a(item4);
                    if (!flag9) {
                        return m8.g$b.UNKNOWN;
                    }
                    return m8.g$b.INCOMPATIBLE;
                }
                return m8.g$b.OVERRIDABLE;
            }
            return m8.g$b.UNKNOWN;
        }
        return m8.g$b.UNKNOWN;
    }
}
