package A;

/** ExtensionsManager.kt */
public final class d implements P2.d$a {
    public final java.util.Map a;

    public d(java.util.Map extensions) {
        kotlin.jvm.internal.p.f((Object) extensions, "extensions");
        this.a = extensions;
    }

    public final java.util.Map a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof A.d;
            if (flag) {
                A.d item = (A.d) object;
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
        stringBuilder.append("Finished(extensions=");
        stringBuilder.append((Object) map);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
