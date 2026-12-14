package P2;

/** LowLevelPreferencesBlockingModeViewModel.kt */
public final class a$b {
    public final com.adguard.android.ui.preferences.catalog.BlockingModeType a;
    public final com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final String g;
    public final X4.a h;

    public a$b(com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType, com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode selectedBlockingMode, boolean flag, boolean flag2, boolean flag3, String customBlockingIpv4, String customBlockingIpv6, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) blockingModeType, "blockingModeType");
        kotlin.jvm.internal.p.g((Object) selectedBlockingMode, "selectedBlockingMode");
        kotlin.jvm.internal.p.g((Object) customBlockingIpv4, "customBlockingIpv4");
        kotlin.jvm.internal.p.g((Object) customBlockingIpv6, "customBlockingIpv6");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = blockingModeType;
        this.b = selectedBlockingMode;
        this.c = flag;
        this.d = flag2;
        this.e = flag3;
        this.f = customBlockingIpv4;
        this.g = customBlockingIpv6;
        this.h = colorStrategy;
    }

    public final com.adguard.android.ui.preferences.catalog.BlockingModeType a() {
        return this.a;
    }

    public final X4.a b() {
        return this.h;
    }

    public final String c() {
        return this.f;
    }

    public final String d() {
        return this.g;
    }

    public final boolean e() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof P2.a$b;
            if (flag) {
                P2.a$b item = (P2.a$b) object;
                com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType = this.a;
                com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType2 = item.a;
                if (blockingModeType == blockingModeType2) {
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode = this.b;
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode2 = item.b;
                    if (blockingMode == blockingMode2) {
                        boolean flag2 = this.c;
                        boolean flag3 = item.c;
                        if (flag2 == flag3) {
                            boolean flag4 = this.d;
                            boolean flag5 = item.d;
                            if (flag4 == flag5) {
                                boolean flag6 = this.e;
                                boolean flag7 = item.e;
                                if (flag6 == flag7) {
                                    String text = this.f;
                                    String text2 = item.f;
                                    boolean flag8 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                                    if (flag8) {
                                        String text3 = this.g;
                                        String text4 = item.g;
                                        boolean flag9 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                                        if (flag9) {
                                            X4.a item2 = this.h;
                                            X4.a item3 = item.h;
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
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        return this.d;
    }

    public final boolean g() {
        return this.e;
    }

    public final com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode h() {
        return this.b;
    }

    public int hashCode() {
        com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType = this.a;
        int value = blockingModeType.hashCode();
        int value2 = (value * 31);
        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode = this.b;
        int value3 = blockingMode.hashCode();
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
        String text = this.f;
        int value15 = text.hashCode();
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        String text2 = this.g;
        int value18 = text2.hashCode();
        int value19 = (value17 + value18);
        int value20 = (value19 * 31);
        X4.a item = this.h;
        int value21 = item.hashCode();
        return (value20 + value21);
    }

    public String toString() {
        com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType = this.a;
        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode = this.b;
        boolean flag = this.c;
        boolean flag2 = this.d;
        boolean flag3 = this.e;
        String text = this.f;
        String text2 = this.g;
        X4.a item = this.h;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(blockingModeType=");
        stringBuilder.append((Object) blockingModeType);
        stringBuilder.append(", selectedBlockingMode=");
        stringBuilder.append((Object) blockingMode);
        stringBuilder.append(", dnsProtectionEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", manualProxyEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", privateDnsEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", customBlockingIpv4=");
        stringBuilder.append(text);
        stringBuilder.append(", customBlockingIpv6=");
        stringBuilder.append(text2);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
