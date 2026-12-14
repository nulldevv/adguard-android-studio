package H;

/** FirewallNotificationRule.kt */
public final class z extends z1.k {
    public final int j;

    public z(int value) {
        super((java.util.List) null, false, 3, (kotlin.jvm.internal.h) null);
        this.j = value;
    }

    public z(int value, java.util.List packageNames, boolean flag) {
        this(value);
        kotlin.jvm.internal.p.g((Object) packageNames, "packageNames");
        this.f(packageNames);
        this.e(flag);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H.z;
            if (flag) {
                H.z item = (H.z) object;
                int value = this.j;
                int value2 = item.j;
                if (value == value2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = this.j;
        return Integer.hashCode(value);
    }

    public String toString() {
        int value = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FirewallNotificationRule(uid=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
