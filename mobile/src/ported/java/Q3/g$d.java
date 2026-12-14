package Q3;

/** HttpRequestBody.kt */
public final class g$d implements Q3.g {
    public final java.util.Map a;
    public final java.util.List b;

    public g$d(java.util.Map fields, java.util.List files) {
        kotlin.jvm.internal.p.g((Object) fields, "fields");
        kotlin.jvm.internal.p.g((Object) files, "files");
        this.a = fields;
        this.b = files;
    }

    public final java.util.Map a() {
        return this.a;
    }

    public final java.util.List b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Q3.g$d;
            if (flag) {
                Q3.g$d item = (Q3.g$d) object;
                java.util.Map map = this.a;
                java.util.Map map2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) map, (Object) map2);
                if (flag2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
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

    public String getContentType() {
        return "multipart/form-data";
    }

    public int hashCode() {
        java.util.Map map = this.a;
        int value = map.hashCode();
        int value2 = (value * 31);
        java.util.List list = this.b;
        int value3 = list.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        java.util.Map map = this.a;
        java.util.List list = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Multipart(fields=");
        stringBuilder.append((Object) map);
        stringBuilder.append(", files=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
