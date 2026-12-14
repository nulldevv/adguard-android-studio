package e1;

/** FiltersUpdater.kt */
public final class c implements P2.d {
    public final java.util.Map a;

    public c(java.util.Map filters) {
        kotlin.jvm.internal.p.f((Object) filters, "filters");
        this.a = filters;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof e1.c;
            if (flag) {
                e1.c item = (e1.c) object;
                java.util.Map map = this.a;
                java.util.Map map2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) map, (Object) map2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        java.util.Map map = this.a;
        return map.hashCode();
    }

    public String toString() {
        java.util.Map map = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("InProgress(filters=");
        stringBuilder.append((Object) map);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
