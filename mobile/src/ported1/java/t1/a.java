package t1;

/** CompaniesDescriptionsJson.kt */
public final class a implements X3.b {
    public static final t1.a$a i;
    public java.util.Map e;

    static {
        t1.a$a item = new t1.a$a((kotlin.jvm.internal.h) null);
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
            boolean flag = object instanceof t1.a;
            if (flag) {
                t1.a item = (t1.a) object;
                java.util.Map map = this.e;
                java.util.Map map2 = item.e;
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
        java.util.Map map = this.e;
        if (map != null) {
            return map.hashCode();
        }
        return 0;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        java.util.Map map = this.e;
        if (map == null) {
            return;
        }
        b4.c item = new b4.c(map);
        view.c("companies", (X3.b) item);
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
