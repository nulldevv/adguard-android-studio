package I2;

/** FirewallAppRulesViewModel.kt */
public final class B$c {
    public final int a;
    public final java.util.List b;
    public final I2.B$g c;
    public boolean d;

    public B$c(int value, java.util.List apps, I2.B$g firewallAppSettings, boolean flag) {
        kotlin.jvm.internal.p.g((Object) apps, "apps");
        kotlin.jvm.internal.p.g((Object) firewallAppSettings, "firewallAppSettings");
        this.a = value;
        this.b = apps;
        this.c = firewallAppSettings;
        this.d = flag;
    }

    public final java.util.List a() {
        return this.b;
    }

    public final I2.B$g b() {
        return this.c;
    }

    public final boolean c() {
        return this.d;
    }

    public final int d() {
        return this.a;
    }

    public final void e(boolean flag) {
        this.d = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.B$c;
            if (flag) {
                I2.B$c item = (I2.B$c) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                    if (flag2) {
                        I2.B$g item2 = this.c;
                        I2.B$g item3 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                        if (flag3) {
                            boolean flag4 = this.d;
                            boolean flag5 = item.d;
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
        I2.B$g item = this.c;
        int value7 = item.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        boolean flag = this.d;
        int value10 = Boolean.hashCode(flag);
        return (value9 + value10);
    }

    public String toString() {
        int value = this.a;
        java.util.List list = this.b;
        I2.B$g item = this.c;
        boolean flag = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppGroupToShow(uid=");
        stringBuilder.append(value);
        stringBuilder.append(", apps=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", firewallAppSettings=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", opened=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
