package H1;

/** PersistentOutboundProxyPermissionBundle_N86_4509e61d.kt */
public final class t implements X3.b {
    public static final H1.t$a j;
    public java.util.List e;
    public Boolean i;

    static {
        H1.t$a item = new H1.t$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public t(java.util.List packageNames, Boolean item) {
        kotlin.jvm.internal.p.g((Object) packageNames, "packageNames");
        this.e = packageNames;
        this.i = item;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H1.t;
            if (flag) {
                H1.t item = (H1.t) object;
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
        H1.t$b item2 = H1.t$b.e;
        view.h("packageNames", (Iterable) list, (kotlin.jvm.functions.Function2) item2);
    }

    public String toString() {
        java.util.List list = this.e;
        Boolean item = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PersistentOutboundProxyPermissionBundle_N86_4509e61d(packageNames=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", processThroughOutboundProxy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
