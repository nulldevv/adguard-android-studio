package b2;

/** TvDialogRemoveCustomServersViewModel.kt */
public final class r$a {
    public final java.util.List a;

    public r$a(java.util.List serverList) {
        kotlin.jvm.internal.p.f((Object) serverList, "serverList");
        this.a = serverList;
    }

    public final java.util.List a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.r$a;
            if (flag) {
                b2.r$a item = (b2.r$a) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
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
        java.util.List list = this.a;
        return list.hashCode();
    }

    public String toString() {
        java.util.List list = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(serverList=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
