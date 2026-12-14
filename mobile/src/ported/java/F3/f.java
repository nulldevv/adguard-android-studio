package F3;

/** ConnectivityState.kt */
public abstract class f {
    public final F3.j a;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType b;
    public final boolean c;

    public f(F3.j item, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, boolean flag) {
        this.a = item;
        this.b = networkType;
        this.c = flag;
    }

    public f(F3.j item, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, boolean flag, kotlin.jvm.internal.h item2) {
        this(item, networkType, flag);
    }

    public final F3.j a() {
        return this.a;
    }

    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof F3.f;
            if (flag) {
                F3.j item = this.a;
                F3.f item2 = (F3.f) object;
                F3.j item3 = item2.a;
                if (item == item3) {
                    com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.b;
                    com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType2 = item2.b;
                    if (networkType == networkType2) {
                        boolean flag2 = this.c;
                        boolean flag3 = item2.c;
                        if (flag2 == flag3) {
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
        return true;
    }

    public int hashCode() {
        F3.j item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.b;
        int value3 = networkType.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag = this.c;
        int value6 = Boolean.hashCode(flag);
        return (value5 + value6);
    }

    public String toString() {
        F3.j item = this.a;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.b;
        boolean flag = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[internet state: ");
        stringBuilder.append((Object) item);
        stringBuilder.append(", network type: ");
        stringBuilder.append((Object) networkType);
        stringBuilder.append(", roaming: ");
        stringBuilder.append(flag);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
