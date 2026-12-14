package C;

/** ExtensionsManager.kt */
public final class f implements M3.d {
    public final java.util.Map a;

    public f(java.util.Map extensions) {
        kotlin.jvm.internal.p.g((Object) extensions, "extensions");
        this.a = extensions;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof C.f;
            if (flag) {
                C.f item = (C.f) object;
                java.util.Map map = this.a;
                java.util.Map map2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) map, (Object) map2);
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
        stringBuilder.append("InProgress(extensions=");
        stringBuilder.append((Object) map);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
