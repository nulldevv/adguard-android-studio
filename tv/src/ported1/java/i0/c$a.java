package i0;

/** IntegrationManager.kt */
public final class c$a {
    public final boolean a;

    public c$a(boolean flag) {
        this.a = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof i0.c$a;
            if (flag) {
                i0.c$a item = (i0.c$a) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        boolean flag = this.a;
        return Boolean.hashCode(flag);
    }

    public String toString() {
        boolean flag = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IntegrationEnabledStateSynchronizedEvent(isIntegrationEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
