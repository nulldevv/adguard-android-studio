package o2;

/** SettingsEvents.kt */
public final class E0 {
    public final o2.A0 a;
    public final o2.N0 b;

    public E0(o2.A0 key, o2.N0 outcome) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        kotlin.jvm.internal.p.g((Object) outcome, "outcome");
        this.a = key;
        this.b = outcome;
    }

    public final o2.A0 a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.E0;
            if (flag) {
                o2.E0 item = (o2.E0) object;
                o2.A0 item2 = this.a;
                o2.A0 item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    o2.N0 item4 = this.b;
                    o2.N0 item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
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
        o2.A0 item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        o2.N0 item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        o2.A0 item = this.a;
        o2.N0 item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SettingRowInvalidated(key=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", outcome=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
