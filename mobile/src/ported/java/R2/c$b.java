package R2;

/** SettingsSearchViewModel.kt */
public final class c$b {
    public final java.util.List a;

    public c$b(java.util.List entries) {
        kotlin.jvm.internal.p.g((Object) entries, "entries");
        this.a = entries;
    }

    public final java.util.List a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof R2.c$b;
            if (flag) {
                R2.c$b item = (R2.c$b) object;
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
        stringBuilder.append("Configuration(entries=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
