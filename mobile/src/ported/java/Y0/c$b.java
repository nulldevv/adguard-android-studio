package Y0;

/** ProtectionSettingsManager.kt */
public final class c$b {
    public final int a;
    public final com.adguard.android.storage.RoutingMode b;
    public final boolean c;
    public final java.util.List d;
    public final java.util.List e;
    public final boolean f;
    public final int g;
    public final int h;

    public c$b(int value, com.adguard.android.storage.RoutingMode routingMode, boolean flag, java.util.List excludedIPv4Routes, java.util.List excludedIPv6Routes, boolean flag2, int value2, int value3) {
        kotlin.jvm.internal.p.g((Object) routingMode, "routingMode");
        kotlin.jvm.internal.p.g((Object) excludedIPv4Routes, "excludedIPv4Routes");
        kotlin.jvm.internal.p.g((Object) excludedIPv6Routes, "excludedIPv6Routes");
        this.a = value;
        this.b = routingMode;
        this.c = flag;
        this.d = excludedIPv4Routes;
        this.e = excludedIPv6Routes;
        this.f = flag2;
        this.g = value2;
        this.h = value3;
    }

    public final java.util.List a() {
        return this.d;
    }

    public final java.util.List b() {
        return this.e;
    }

    public final boolean c() {
        return this.c;
    }

    public final int d() {
        return this.a;
    }

    public final com.adguard.android.storage.RoutingMode e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Y0.c$b;
            if (flag) {
                Y0.c$b item = (Y0.c$b) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    com.adguard.android.storage.RoutingMode routingMode = this.b;
                    com.adguard.android.storage.RoutingMode routingMode2 = item.b;
                    if (routingMode == routingMode2) {
                        boolean flag2 = this.c;
                        boolean flag3 = item.c;
                        if (flag2 == flag3) {
                            java.util.List list = this.d;
                            java.util.List list2 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                            if (flag4) {
                                java.util.List list3 = this.e;
                                java.util.List list4 = item.e;
                                boolean flag5 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
                                if (flag5) {
                                    boolean flag6 = this.f;
                                    boolean flag7 = item.f;
                                    if (flag6 == flag7) {
                                        int value3 = this.g;
                                        int value4 = item.g;
                                        if (value3 == value4) {
                                            int value5 = this.h;
                                            int value6 = item.h;
                                            if (value5 == value6) {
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
                return false;
            }
            return false;
        }
        return true;
    }

    public final int f() {
        return this.g;
    }

    public final boolean g() {
        return this.f;
    }

    public final int h() {
        return this.h;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        com.adguard.android.storage.RoutingMode routingMode = this.b;
        int value4 = routingMode.hashCode();
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        boolean flag = this.c;
        int value7 = Boolean.hashCode(flag);
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        java.util.List list = this.d;
        int value10 = list.hashCode();
        int value11 = (value9 + value10);
        int value12 = (value11 * 31);
        java.util.List list2 = this.e;
        int value13 = list2.hashCode();
        int value14 = (value12 + value13);
        int value15 = (value14 * 31);
        boolean flag2 = this.f;
        int value16 = Boolean.hashCode(flag2);
        int value17 = (value15 + value16);
        int value18 = (value17 * 31);
        int value19 = this.g;
        int value20 = Integer.hashCode(value19);
        int value21 = (value18 + value20);
        int value22 = (value21 * 31);
        int value23 = this.h;
        int value24 = Integer.hashCode(value23);
        return (value22 + value24);
    }

    public String toString() {
        int value = this.a;
        com.adguard.android.storage.RoutingMode routingMode = this.b;
        boolean flag = this.c;
        java.util.List list = this.d;
        java.util.List list2 = this.e;
        boolean flag2 = this.f;
        int value2 = this.g;
        int value3 = this.h;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForProtection(proxyPort=");
        stringBuilder.append(value);
        stringBuilder.append(", routingMode=");
        stringBuilder.append((Object) routingMode);
        stringBuilder.append(", ipv6FilteringEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", excludedIPv4Routes=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", excludedIPv6Routes=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", tcpKeepAliveProbes=");
        stringBuilder.append(flag2);
        stringBuilder.append(", tcpKeepAliveIdleTimeSeconds=");
        stringBuilder.append(value2);
        stringBuilder.append(", tcpKeepAliveTimeoutSeconds=");
        stringBuilder.append(value3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
