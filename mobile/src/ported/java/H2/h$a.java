package H2;

/** StackedBarWidthCalculator.kt */
public final class h$a {
    public final java.util.List a;
    public final java.util.List b;

    public h$a(java.util.List bases, java.util.List weights) {
        kotlin.jvm.internal.p.g((Object) bases, "bases");
        kotlin.jvm.internal.p.g((Object) weights, "weights");
        this.a = bases;
        this.b = weights;
    }

    public final java.util.List a() {
        return this.a;
    }

    public final java.util.List b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H2.h$a;
            if (flag) {
                H2.h$a item = (H2.h$a) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    java.util.List list3 = this.b;
                    java.util.List list4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
                    if (flag3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        java.util.List list = this.a;
        int value = list.hashCode();
        int value2 = (value * 31);
        java.util.List list2 = this.b;
        int value3 = list2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        java.util.List list = this.a;
        java.util.List list2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DistributionPlan(bases=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", weights=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
