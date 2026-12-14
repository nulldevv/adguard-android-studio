package o2;

/** CatalogSupplyUpdated.kt */
public final class n {
    public final java.util.List a;
    public final java.util.Set b;
    public final boolean c;

    public n(java.util.List rows, java.util.Set changedKeys, boolean flag) {
        kotlin.jvm.internal.p.g((Object) rows, "rows");
        kotlin.jvm.internal.p.g((Object) changedKeys, "changedKeys");
        this.a = rows;
        this.b = changedKeys;
        this.c = flag;
    }

    public final java.util.Set a() {
        return this.b;
    }

    public final java.util.List b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.n;
            if (flag) {
                o2.n item = (o2.n) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    java.util.Set set = this.b;
                    java.util.Set set2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) set, (Object) set2);
                    if (flag3) {
                        boolean flag4 = this.c;
                        boolean flag5 = item.c;
                        if (flag4 == flag5) {
                            return true;
                        }
                        return false;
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
        java.util.Set set = this.b;
        int value3 = set.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag = this.c;
        int value6 = Boolean.hashCode(flag);
        return (value5 + value6);
    }

    public String toString() {
        java.util.List list = this.a;
        java.util.Set set = this.b;
        boolean flag = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CatalogSupplyUpdated(rows=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", changedKeys=");
        stringBuilder.append((Object) set);
        stringBuilder.append(", isReseed=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
