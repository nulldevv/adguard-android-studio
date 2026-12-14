package O2;

/** ImportUiState.kt */
public final class k$j implements O2.k {
    public final boolean a;
    public final boolean b;

    public k$j(boolean flag, boolean flag2) {
        this.a = flag;
        this.b = flag2;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.k$j;
            if (flag) {
                O2.k$j item = (O2.k$j) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    boolean flag4 = this.b;
                    boolean flag5 = item.b;
                    if (flag4 == flag5) {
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
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        boolean flag2 = this.b;
        int value3 = Boolean.hashCode(flag2);
        return (value2 + value3);
    }

    public String toString() {
        boolean flag = this.a;
        boolean flag2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SamsungPayPermissions(hasUsageStatsPermission=");
        stringBuilder.append(flag);
        stringBuilder.append(", hasAlarmsPermission=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
