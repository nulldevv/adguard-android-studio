package S;

/** ConflictCaseSettingsImpExData.kt */
public final class c implements X3.b {
    public static final S.c$a i;
    public final java.util.Set e;

    static {
        S.c$a item = new S.c$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public c(java.util.Set set) {
        this.e = set;
    }

    public final S.c a(java.util.Set set) {
        return new S.c(set);
    }

    public final java.util.Set b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof S.c;
            if (flag) {
                S.c item = (S.c) object;
                java.util.Set set = this.e;
                java.util.Set set2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) set, (Object) set2);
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
        java.util.Set set = this.e;
        if (set != null) {
            return set.hashCode();
        }
        return 0;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        java.util.Set set = this.e;
        if (set == null) {
            return;
        }
        L.c item = L.c.ShownNotificationUniqueIds;
        String text = item.getIdentifier();
        java.util.List list = f7.q.Z0((Iterable) set);
        S.c$b item2 = S.c$b.e;
        view.h(text, (Iterable) list, (kotlin.jvm.functions.Function2) item2);
    }

    public String toString() {
        java.util.Set set = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConflictCaseSettingsImpExData(shownNotificationUniqueIds=");
        stringBuilder.append((Object) set);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
