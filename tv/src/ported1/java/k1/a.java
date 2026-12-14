package k1;

/** CompaniesDescriptionsJson.kt */
public final class a implements a3.b {
    public static final k1.a$a i;
    public java.util.Map e;

    static {
        k1.a$a item = new k1.a$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public a(java.util.Map map) {
        this.e = map;
    }

    public final java.util.Map a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof k1.a;
            if (flag) {
                k1.a item = (k1.a) object;
                java.util.Map map = this.e;
                java.util.Map map2 = item.e;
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
        java.util.Map map = this.e;
        if (map != null) {
            return map.hashCode();
        }
        return 0;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        java.util.Map map = this.e;
        if (map == null) {
            return;
        }
        e3.c item = new e3.c(map);
        view.n("companies", (a3.b) item);
    }

    public String toString() {
        java.util.Map map = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CompaniesDescriptionsJson(companies=");
        stringBuilder.append((Object) map);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
