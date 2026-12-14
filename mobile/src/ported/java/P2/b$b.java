package P2;

/** LowLevelPreferencesBootstrapUpstreamsViewModel.kt */
public final class b$b {
    public final com.adguard.android.storage.DnsBootstrapUpstreamsType a;
    public final java.util.List b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final X4.a f;

    public b$b(com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType, java.util.List dnsUpstreams, boolean flag, boolean flag2, boolean flag3, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) dnsBootstrapUpstreamsType, "dnsBootstrapUpstreamsType");
        kotlin.jvm.internal.p.g((Object) dnsUpstreams, "dnsUpstreams");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = dnsBootstrapUpstreamsType;
        this.b = dnsUpstreams;
        this.c = flag;
        this.d = flag2;
        this.e = flag3;
        this.f = colorStrategy;
    }

    public final X4.a a() {
        return this.f;
    }

    public final com.adguard.android.storage.DnsBootstrapUpstreamsType b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public final java.util.List d() {
        return this.b;
    }

    public final boolean e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof P2.b$b;
            if (flag) {
                P2.b$b item = (P2.b$b) object;
                com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = this.a;
                com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType2 = item.a;
                if (dnsBootstrapUpstreamsType == dnsBootstrapUpstreamsType2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                    if (flag2) {
                        boolean flag3 = this.c;
                        boolean flag4 = item.c;
                        if (flag3 == flag4) {
                            boolean flag5 = this.d;
                            boolean flag6 = item.d;
                            if (flag5 == flag6) {
                                boolean flag7 = this.e;
                                boolean flag8 = item.e;
                                if (flag7 == flag8) {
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
        com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = this.a;
        int value = dnsBootstrapUpstreamsType.hashCode();
        int value2 = (value * 31);
        java.util.List list = this.b;
        int value3 = list.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag = this.c;
        int value6 = Boolean.hashCode(flag);
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        boolean flag2 = this.d;
        int value9 = Boolean.hashCode(flag2);
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        boolean flag3 = this.e;
        int value12 = Boolean.hashCode(flag3);
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        X4.a item = this.f;
        int value15 = item.hashCode();
        return (value14 + value15);
    }

    public String toString() {
        com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = this.a;
        java.util.List list = this.b;
        boolean flag = this.c;
        boolean flag2 = this.d;
        boolean flag3 = this.e;
        X4.a item = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(dnsBootstrapUpstreamsType=");
        stringBuilder.append((Object) dnsBootstrapUpstreamsType);
        stringBuilder.append(", dnsUpstreams=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", dnsProtectionEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", manualProxyEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", privateDnsEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
