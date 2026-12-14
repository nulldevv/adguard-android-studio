package v2;

/** BingSuggestionResponse.kt */
public final class b implements v2.B {
    public static final v2.b$a i;
    public final java.util.List e;

    static {
        v2.b$a item = new v2.b$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public b(java.util.List list) {
        this.e = list;
    }

    public final java.util.List a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof v2.b;
            if (flag) {
                v2.b item = (v2.b) object;
                java.util.List list = this.e;
                java.util.List list2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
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
        java.util.List list = this.e;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        java.util.List list = this.e;
        if (list == null) {
            return;
        }
        view.p("s", (Iterable) list);
    }

    public String toString() {
        java.util.List list = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BingSuggestionResponse(suggestions=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
