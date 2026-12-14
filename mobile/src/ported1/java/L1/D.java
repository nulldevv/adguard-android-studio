package L1;

/** PersistentOutboundProxyPermissionBundle_N93_3707ec4543.kt */
public final class D implements X3.b {
    public static final L1.D$a j;
    public java.util.List e;
    public Boolean i;

    static {
        L1.D$a item = new L1.D$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public D(java.util.List packageNames, Boolean item) {
        kotlin.jvm.internal.p.g((Object) packageNames, "packageNames");
        this.e = packageNames;
        this.i = item;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.D;
            if (flag) {
                L1.D item = (L1.D) object;
                java.util.List list = this.e;
                java.util.List list2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    Boolean item2 = this.i;
                    Boolean item3 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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

    public int hashCode() {
        java.util.List list = this.e;
        int value = list.hashCode();
        int value2 = (value * 31);
        Boolean item = this.i;
        if (item != null) {
            int value3 = item.hashCode();
            return (value2 + value3);
        }
        return (value2 + 0);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Boolean item = this.i;
        view.o("processThroughOutboundProxy", item);
        java.util.List list = this.e;
        L1.D$b item2 = L1.D$b.e;
        view.h("packageNames", (Iterable) list, (kotlin.jvm.functions.Function2) item2);
    }

    public String toString() {
        java.util.List list = this.e;
        Boolean item = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PersistentOutboundProxyPermissionBundle_N93_3707ec4543(packageNames=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", processThroughOutboundProxy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
