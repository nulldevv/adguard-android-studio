package O;

/** ConflictCaseSettingsImpExData.kt */
public final class b implements a3.b {
    public static final O.b$a i;
    public final java.util.Set e;

    static {
        O.b$a item = new O.b$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public b(java.util.Set set) {
        this.e = set;
    }

    public final O.b a(java.util.Set set) {
        return new O.b(set);
    }

    public final java.util.Set b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O.b;
            if (flag) {
                O.b item = (O.b) object;
                java.util.Set set = this.e;
                java.util.Set set2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) set, (Object) set2);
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

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        java.util.Set set = this.e;
        if (set == null) {
            return;
        }
        J.b item = J.b.ShownNotificationUniqueIds;
        String text = item.getIdentifier();
        java.util.List list = n6.q.Z0((Iterable) set);
        O.b$b item2 = O.b$b.e;
        view.e(text, (Iterable) list, (kotlin.jvm.functions.Function2) item2);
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
