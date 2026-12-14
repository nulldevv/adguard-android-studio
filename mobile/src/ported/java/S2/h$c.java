package S2;

/** RoutingModeViewModel.kt */
public final class h$c {
    public final com.adguard.android.storage.RoutingMode a;
    public final boolean b;
    public final boolean c;

    public h$c(com.adguard.android.storage.RoutingMode mode, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) mode, "mode");
        this.a = mode;
        this.b = flag;
        this.c = flag2;
    }

    public final boolean a() {
        return this.c;
    }

    public final com.adguard.android.storage.RoutingMode b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof S2.h$c;
            if (flag) {
                S2.h$c item = (S2.h$c) object;
                com.adguard.android.storage.RoutingMode routingMode = this.a;
                com.adguard.android.storage.RoutingMode routingMode2 = item.a;
                if (routingMode == routingMode2) {
                    boolean flag2 = this.b;
                    boolean flag3 = item.b;
                    if (flag2 == flag3) {
                        boolean flag4 = this.c;
                        boolean flag5 = item.c;
                        if (flag4 == flag5) {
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
        com.adguard.android.storage.RoutingMode routingMode = this.a;
        int value = routingMode.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag2 = this.c;
        int value6 = Boolean.hashCode(flag2);
        return (value5 + value6);
    }

    public String toString() {
        com.adguard.android.storage.RoutingMode routingMode = this.a;
        boolean flag = this.b;
        boolean flag2 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ModeToShow(mode=");
        stringBuilder.append((Object) routingMode);
        stringBuilder.append(", selected=");
        stringBuilder.append(flag);
        stringBuilder.append(", enabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
