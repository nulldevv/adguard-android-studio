package O2;

/** ImportUiState.kt */
public final class k$e implements O2.k {
    public final java.util.List a;
    public final boolean b;

    public k$e(java.util.List items, boolean flag) {
        kotlin.jvm.internal.p.g((Object) items, "items");
        this.a = items;
        this.b = flag;
    }

    public static O2.k$e b(O2.k$e item, java.util.List list, boolean flag, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.a(list, flag);
            }
            boolean flag2 = item.b;
            return item.a(list, flag2);
        }
        java.util.List list2 = item.a;
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.a(list2, flag);
        }
        boolean flag3 = item.b;
        return item.a(list2, flag3);
    }

    public final O2.k$e a(java.util.List items, boolean flag) {
        kotlin.jvm.internal.p.g((Object) items, "items");
        return new O2.k$e(items, flag);
    }

    public final boolean c() {
        return this.b;
    }

    public final java.util.List d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.k$e;
            if (flag) {
                O2.k$e item = (O2.k$e) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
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
        java.util.List list = this.a;
        int value = list.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        java.util.List list = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Categories(items=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", busy=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
