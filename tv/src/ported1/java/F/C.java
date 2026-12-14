package F;

/** NetworkActivityEvent.kt */
public final class C {
    public final int a;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType b;

    public C(int value, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType) {
        kotlin.jvm.internal.p.f((Object) networkType, "networkType");
        this.a = value;
        this.b = networkType;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof F.C;
            if (flag) {
                F.C item = (F.C) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.b;
                    com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType2 = item.b;
                    if (networkType == networkType2) {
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
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.b;
        int value4 = networkType.hashCode();
        return (value3 + value4);
    }

    public String toString() {
        int value = this.a;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NetworkActivityEvent(uid=");
        stringBuilder.append(value);
        stringBuilder.append(", networkType=");
        stringBuilder.append((Object) networkType);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
