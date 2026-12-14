package L2;

/** AutomaticDnsViewModel.kt */
public final class a$e$a implements L2.a$e {
    public final java.util.List a;

    public a$e$a(java.util.List upstreams) {
        kotlin.jvm.internal.p.g((Object) upstreams, "upstreams");
        this.a = upstreams;
    }

    public final java.util.List a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L2.a$e$a;
            if (flag) {
                L2.a$e$a item = (L2.a$e$a) object;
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
        stringBuilder.append("Addresses(upstreams=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
