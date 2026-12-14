package Q1;

/** DeepLinkAction.kt */
public final class c$h implements Q1.c {
    public final java.util.Map a;

    public c$h(java.util.Map params) {
        kotlin.jvm.internal.p.f((Object) params, "params");
        this.a = params;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Q1.c$h;
            if (flag) {
                Q1.c$h item = (Q1.c$h) object;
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
        stringBuilder.append("ImportSettings(params=");
        stringBuilder.append((Object) map);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
