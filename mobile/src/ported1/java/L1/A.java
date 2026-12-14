package L1;

/** PersistedFirewallNotificationRule_N93_3707ec4543.kt */
public final class A implements X3.b {
    public static final L1.A$a j;
    public java.util.List e;
    public boolean i;

    static {
        L1.A$a item = new L1.A$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public A(java.util.List packageNames, boolean flag) {
        kotlin.jvm.internal.p.g((Object) packageNames, "packageNames");
        this.e = packageNames;
        this.i = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.A;
            if (flag) {
                L1.A item = (L1.A) object;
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
        L1.A$b item2 = L1.A$b.e;
        view.h("packageNames", (Iterable) list, (kotlin.jvm.functions.Function2) item2);
    }

    public String toString() {
        java.util.List list = this.e;
        boolean flag = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PersistedFirewallNotificationRule_N93_3707ec4543(packageNames=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", notificationEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
