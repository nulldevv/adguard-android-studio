package H3;

/** DnsProvidersParser.kt */
public final class a$d {
    public static final H3.a$d$a c;
    public final java.util.Map a;
    public final java.util.Map b;

    static {
        H3.a$d$a item = new H3.a$d$a((kotlin.jvm.internal.h) null);
        c = item;
    }

    public a$d(java.util.Map providers, java.util.Map features) {
        kotlin.jvm.internal.p.g((Object) providers, "providers");
        kotlin.jvm.internal.p.g((Object) features, "features");
        this.a = providers;
        this.b = features;
    }

    public final java.util.Map a() {
        return this.b;
    }

    public final java.util.Map b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H3.a$d;
            if (flag) {
                H3.a$d item = (H3.a$d) object;
                java.util.Map map = this.a;
                java.util.Map map2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) map, (Object) map2);
                if (flag2) {
                    java.util.Map map3 = this.b;
                    java.util.Map map4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) map3, (Object) map4);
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
        java.util.Map map = this.a;
        int value = map.hashCode();
        int value2 = (value * 31);
        java.util.Map map2 = this.b;
        int value3 = map2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        java.util.Map map = this.a;
        java.util.Map map2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LocalizationsJson(providers=");
        stringBuilder.append((Object) map);
        stringBuilder.append(", features=");
        stringBuilder.append((Object) map2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
