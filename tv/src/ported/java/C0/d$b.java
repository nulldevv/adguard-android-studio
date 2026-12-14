package C0;

/** OutboundProxyManager.kt */
public final class d$b {
    public final C0.d$b$a a;
    public final java.util.Map b;

    public d$b(C0.d$b$a item, java.util.Map outboundProxyPermissions) {
        kotlin.jvm.internal.p.f((Object) outboundProxyPermissions, "outboundProxyPermissions");
        this.a = item;
        this.b = outboundProxyPermissions;
    }

    public final C0.d$b$a a() {
        return this.a;
    }

    public final java.util.Map b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof C0.d$b;
            if (flag) {
                C0.d$b item = (C0.d$b) object;
                C0.d$b$a item2 = this.a;
                C0.d$b$a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    java.util.Map map = this.b;
                    java.util.Map map2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) map, (Object) map2);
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
        C0.d$b$a item = this.a;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            java.util.Map map = this.b;
            int value3 = map.hashCode();
            return (value2 + value3);
        }
        int value4 = (0 * 31);
        java.util.Map map2 = this.b;
        int value5 = map2.hashCode();
        return (value4 + value5);
    }

    public String toString() {
        C0.d$b$a item = this.a;
        java.util.Map map = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForProtection(outboundProxyParams=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", outboundProxyPermissions=");
        stringBuilder.append((Object) map);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
