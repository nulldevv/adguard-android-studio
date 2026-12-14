package P2;

/** LowLevelPreferencesFilterSecureDnsViewModel.kt */
public final class d$b {
    public final boolean a;
    public final com.adguard.android.storage.FilterSecureDnsType b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final X4.a f;

    public d$b(boolean flag, com.adguard.android.storage.FilterSecureDnsType filterSecureDnsType, boolean flag2, boolean flag3, boolean flag4, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) filterSecureDnsType, "filterSecureDnsType");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = flag;
        this.b = filterSecureDnsType;
        this.c = flag2;
        this.d = flag3;
        this.e = flag4;
        this.f = colorStrategy;
    }

    public final X4.a a() {
        return this.f;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.a;
    }

    public final com.adguard.android.storage.FilterSecureDnsType d() {
        return this.b;
    }

    public final boolean e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof P2.d$b;
            if (flag) {
                P2.d$b item = (P2.d$b) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    com.adguard.android.storage.FilterSecureDnsType filterSecureDnsType = this.b;
                    com.adguard.android.storage.FilterSecureDnsType filterSecureDnsType2 = item.b;
                    if (filterSecureDnsType == filterSecureDnsType2) {
                        boolean flag4 = this.c;
                        boolean flag5 = item.c;
                        if (flag4 == flag5) {
                            boolean flag6 = this.d;
                            boolean flag7 = item.d;
                            if (flag6 == flag7) {
                                boolean flag8 = this.e;
                                boolean flag9 = item.e;
                                if (flag8 == flag9) {
                                    X4.a item2 = this.f;
                                    X4.a item3 = item.f;
                                    if (item2 == item3) {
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
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        return this.e;
    }

    public int hashCode() {
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        com.adguard.android.storage.FilterSecureDnsType filterSecureDnsType = this.b;
        int value3 = filterSecureDnsType.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag2 = this.c;
        int value6 = Boolean.hashCode(flag2);
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        boolean flag3 = this.d;
        int value9 = Boolean.hashCode(flag3);
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        boolean flag4 = this.e;
        int value12 = Boolean.hashCode(flag4);
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        X4.a item = this.f;
        int value15 = item.hashCode();
        return (value14 + value15);
    }

    public String toString() {
        boolean flag = this.a;
        com.adguard.android.storage.FilterSecureDnsType filterSecureDnsType = this.b;
        boolean flag2 = this.c;
        boolean flag3 = this.d;
        boolean flag4 = this.e;
        X4.a item = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(filterSecureDnsEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", filterSecureDnsType=");
        stringBuilder.append((Object) filterSecureDnsType);
        stringBuilder.append(", dnsProtectionEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", manualProxyEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", privateDnsEnabled=");
        stringBuilder.append(flag4);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
