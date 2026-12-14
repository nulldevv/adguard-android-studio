package P1;

/** SettingsNavigationEvents.kt */
public final class v0 {
    public final java.util.Map a;

    public v0(java.util.Map params) {
        kotlin.jvm.internal.p.g((Object) params, "params");
        this.a = params;
    }

    public final java.util.Map a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof P1.v0;
            if (flag) {
                P1.v0 item = (P1.v0) object;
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
        stringBuilder.append("ImportSettingsByLinkEvent(params=");
        stringBuilder.append((Object) map);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
