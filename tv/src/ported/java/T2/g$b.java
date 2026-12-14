package T2;

/** HttpRequestBody.kt */
public final class g$b implements T2.g {
    public final java.util.Map a;

    public g$b(java.util.Map fields) {
        kotlin.jvm.internal.p.f((Object) fields, "fields");
        this.a = fields;
    }

    public final java.util.Map a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof T2.g$b;
            if (flag) {
                T2.g$b item = (T2.g$b) object;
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

    public String getContentType() {
        return "application/x-www-form-urlencoded";
    }

    public int hashCode() {
        java.util.Map map = this.a;
        return map.hashCode();
    }

    public String toString() {
        java.util.Map map = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Form(fields=");
        stringBuilder.append((Object) map);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
