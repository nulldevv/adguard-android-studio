package b2;

/** TvAppsManagementViewModel.kt */
public final class e$b {
    public final int a;
    public final java.util.List b;
    public final boolean c;

    public e$b(int value, java.util.List apps, boolean flag) {
        kotlin.jvm.internal.p.f((Object) apps, "apps");
        this.a = value;
        this.b = apps;
        this.c = flag;
    }

    public final java.util.List a() {
        return this.b;
    }

    public final boolean b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.e$b;
            if (flag) {
                b2.e$b item = (b2.e$b) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
                    if (flag2) {
                        boolean flag3 = this.c;
                        boolean flag4 = item.c;
                        if (flag3 == flag4) {
                            return true;
                        }
                        return false;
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
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        java.util.List list = this.b;
        int value4 = list.hashCode();
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        boolean flag = this.c;
        int value7 = Boolean.hashCode(flag);
        return (value6 + value7);
    }

    public String toString() {
        int value = this.a;
        java.util.List list = this.b;
        boolean flag = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppGroupToShow(uid=");
        stringBuilder.append(value);
        stringBuilder.append(", apps=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", trafficRoutingEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
