package I2;

/** AppsOperatingThroughOutboundProxyViewModel.kt */
public final class l$c {
    public final int a;
    public final java.util.List b;
    public final boolean c;
    public boolean d;

    public l$c(int value, java.util.List apps, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) apps, "apps");
        this.a = value;
        this.b = apps;
        this.c = flag;
        this.d = flag2;
    }

    public final java.util.List a() {
        return this.b;
    }

    public final boolean b() {
        return this.d;
    }

    public final boolean c() {
        return this.c;
    }

    public final int d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.l$c;
            if (flag) {
                I2.l$c item = (I2.l$c) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                    if (flag2) {
                        boolean flag3 = this.c;
                        boolean flag4 = item.c;
                        if (flag3 == flag4) {
                            boolean flag5 = this.d;
                            boolean flag6 = item.d;
                            if (flag5 == flag6) {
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
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        boolean flag2 = this.d;
        int value10 = Boolean.hashCode(flag2);
        return (value9 + value10);
    }

    public String toString() {
        int value = this.a;
        java.util.List list = this.b;
        boolean flag = this.c;
        boolean flag2 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppGroupToShow(uid=");
        stringBuilder.append(value);
        stringBuilder.append(", apps=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", trafficRoutingEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", operatingThroughOutboundProxyAllowed=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
