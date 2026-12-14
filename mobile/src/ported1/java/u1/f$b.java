package u1;

/** SystemLocaleChangeReceiver.kt */
public final class f$b {
    public final boolean a;

    public f$b(boolean flag) {
        this.a = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof u1.f$b;
            if (flag) {
                u1.f$b item = (u1.f$b) object;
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
        stringBuilder.append("SystemLocaleChangedEvent(perAppLocaleChanged=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
