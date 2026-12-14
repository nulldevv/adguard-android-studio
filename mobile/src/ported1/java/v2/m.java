package v2;

/** GeneralSuggestionResponse.kt */
public final class m implements v2.B {
    public static final v2.m$a i;
    public final java.util.List e;

    static {
        v2.m$a item = new v2.m$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public m(java.util.List suggestions) {
        kotlin.jvm.internal.p.g((Object) suggestions, "suggestions");
        this.e = suggestions;
    }

    public final java.util.List a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof v2.m;
            if (flag) {
                v2.m item = (v2.m) object;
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
        return list.hashCode();
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
    }

    public String toString() {
        java.util.List list = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GeneralSuggestionResponse(suggestions=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
