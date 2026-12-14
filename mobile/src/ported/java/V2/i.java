package V2;

/** FilterRequestsViewModel.kt */
public final class i {
    public final boolean a;
    public final boolean b;

    public i(boolean flag, boolean flag2) {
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
            boolean flag = object instanceof V2.i;
            if (flag) {
                V2.i item = (V2.i) object;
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
        stringBuilder.append("ConnectionGroupSelection(isFirewallSelected=");
        stringBuilder.append(flag);
        stringBuilder.append(", isConnectionSelected=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
