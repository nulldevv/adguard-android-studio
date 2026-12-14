package A;

/** ExtensionsManager.kt */
public final class f$a {
    public final java.util.List a;

    public f$a(java.util.List enabledExtensions) {
        kotlin.jvm.internal.p.f((Object) enabledExtensions, "enabledExtensions");
        this.a = enabledExtensions;
    }

    public final java.util.List a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof A.f$a;
            if (flag) {
                A.f$a item = (A.f$a) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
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
