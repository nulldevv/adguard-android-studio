package C;

/** ExtensionsManager.kt */
public final class d$d {
    public final java.util.List a;

    public d$d(java.util.List enabledExtensions) {
        kotlin.jvm.internal.p.g((Object) enabledExtensions, "enabledExtensions");
        this.a = enabledExtensions;
    }

    public final java.util.List a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof C.d$d;
            if (flag) {
                C.d$d item = (C.d$d) object;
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
        stringBuilder.append("ParamsForProtection(enabledExtensions=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
