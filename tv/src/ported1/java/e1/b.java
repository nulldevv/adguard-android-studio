package e1;

/** FiltersUpdater.kt */
public final class b implements P2.d$a {
    public final boolean a;
    public final java.util.Map b;

    public b(boolean flag, java.util.Map filters) {
        kotlin.jvm.internal.p.f((Object) filters, "filters");
        this.a = flag;
        this.b = filters;
    }

    public final boolean a() {
        return this.a;
    }

    public final java.util.Map b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof e1.b;
            if (flag) {
                e1.b item = (e1.b) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    java.util.Map map = this.b;
                    java.util.Map map2 = item.b;
                    boolean flag4 = kotlin.jvm.internal.p.a((Object) map, (Object) map2);
                    if (flag4) {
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
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        java.util.Map map = this.b;
        int value3 = map.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        boolean flag = this.a;
        java.util.Map map = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Finished(failure=");
        stringBuilder.append(flag);
        stringBuilder.append(", filters=");
        stringBuilder.append((Object) map);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
