package b2;

/** TvDialogAllowlistViewModel.kt */
public final class l$b {
    public final java.util.List a;
    public final java.util.List b;

    public l$b(java.util.List allowlist, java.util.List disabledAllowlist) {
        kotlin.jvm.internal.p.f((Object) allowlist, "allowlist");
        kotlin.jvm.internal.p.f((Object) disabledAllowlist, "disabledAllowlist");
        this.a = allowlist;
        this.b = disabledAllowlist;
    }

    public final java.util.List a() {
        return this.a;
    }

    public final java.util.List b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.l$b;
            if (flag) {
                b2.l$b item = (b2.l$b) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
                if (flag2) {
                    java.util.List list3 = this.b;
                    java.util.List list4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) list3, (Object) list4);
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
        stringBuilder.append("Configuration(allowlist=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", disabledAllowlist=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
