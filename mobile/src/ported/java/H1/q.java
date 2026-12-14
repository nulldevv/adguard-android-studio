package H1;

/** PersistedFirewallNotificationRule_N86_4509e61d.kt */
public final class q implements X3.b {
    public static final H1.q$a j;
    public java.util.List e;
    public boolean i;

    static {
        H1.q$a item = new H1.q$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public q(java.util.List packageNames, boolean flag) {
        kotlin.jvm.internal.p.g((Object) packageNames, "packageNames");
        this.e = packageNames;
        this.i = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H1.q;
            if (flag) {
                H1.q item = (H1.q) object;
                java.util.List list = this.e;
                java.util.List list2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    boolean flag3 = this.i;
                    boolean flag4 = item.i;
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
        java.util.List list = this.e;
        int value = list.hashCode();
        int value2 = (value * 31);
        boolean flag = this.i;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        boolean flag = this.i;
        Boolean item = Boolean.valueOf(flag);
        view.o("notificationEnabled", item);
        java.util.List list = this.e;
        H1.q$b item2 = H1.q$b.e;
        view.h("packageNames", (Iterable) list, (kotlin.jvm.functions.Function2) item2);
    }

    public String toString() {
        java.util.List list = this.e;
        boolean flag = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PersistedFirewallNotificationRule_N86_4509e61d(packageNames=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", notificationEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
