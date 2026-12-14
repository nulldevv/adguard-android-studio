package y;

/** DnsFilteringManager.kt */
public final class c$d {
    public final java.util.List a;

    public c$d(java.util.List systemUpstreams) {
        kotlin.jvm.internal.p.g((Object) systemUpstreams, "systemUpstreams");
        this.a = systemUpstreams;
    }

    public final java.util.List a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof y.c$d;
            if (flag) {
                y.c$d item = (y.c$d) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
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
        java.util.List list = this.a;
        return list.hashCode();
    }

    public String toString() {
        java.util.List list = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForNetworkEnvironment(systemUpstreams=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
