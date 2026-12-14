package i0;

/** IntegrationManager.kt */
public final class c$b {
    public final boolean a;
    public final boolean b;

    public c$b(boolean flag, boolean flag2) {
        this.a = flag;
        this.b = flag2;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof i0.c$b;
            if (flag) {
                i0.c$b item = (i0.c$b) object;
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
        stringBuilder.append("IntegrationWorkStateSynchronizedEvent(isIntegrationEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", isCollectiveWorkState=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
