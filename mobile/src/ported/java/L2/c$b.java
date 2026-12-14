package L2;

/** DnsFilterViewModel.kt */
public final class c$b {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final java.util.List d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final I0.c h;
    public final X4.a i;

    public c$b(boolean flag, boolean flag2, boolean flag3, java.util.List dnsFilters, boolean flag4, boolean flag5, boolean flag6, I0.c item, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) dnsFilters, "dnsFilters");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = flag;
        this.b = flag2;
        this.c = flag3;
        this.d = dnsFilters;
        this.e = flag4;
        this.f = flag5;
        this.g = flag6;
        this.h = item;
        this.i = colorStrategy;
    }

    public final X4.a a() {
        return this.i;
    }

    public final boolean b() {
        return this.e;
    }

    public final java.util.List c() {
        return this.d;
    }

    public final boolean d() {
        return this.a;
    }

    public final boolean e() {
        return this.g;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L2.c$b;
            if (flag) {
                L2.c$b item = (L2.c$b) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    boolean flag4 = this.b;
                    boolean flag5 = item.b;
                    if (flag4 == flag5) {
                        boolean flag6 = this.c;
                        boolean flag7 = item.c;
                        if (flag6 == flag7) {
                            java.util.List list = this.d;
                            java.util.List list2 = item.d;
                            boolean flag8 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                            if (flag8) {
                                boolean flag9 = this.e;
                                boolean flag10 = item.e;
                                if (flag9 == flag10) {
                                    boolean flag11 = this.f;
                                    boolean flag12 = item.f;
                                    if (flag11 == flag12) {
                                        boolean flag13 = this.g;
                                        boolean flag14 = item.g;
                                        if (flag13 == flag14) {
                                            I0.c item2 = this.h;
                                            I0.c item3 = item.h;
                                            boolean flag15 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                                            if (flag15) {
                                                X4.a item4 = this.i;
                                                X4.a item5 = item.i;
                                                if (item4 == item5) {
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
            return false;
        }
        return true;
    }

    public final boolean f() {
        return this.b;
    }

    public final boolean g() {
        return this.c;
    }

    public final I0.c h() {
        return this.h;
    }

    public int hashCode() {
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        boolean flag2 = this.b;
        int value3 = Boolean.hashCode(flag2);
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag3 = this.c;
        int value6 = Boolean.hashCode(flag3);
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        java.util.List list = this.d;
        int value9 = list.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        boolean flag4 = this.e;
        int value12 = Boolean.hashCode(flag4);
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        boolean flag5 = this.f;
        int value15 = Boolean.hashCode(flag5);
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        boolean flag6 = this.g;
        int value18 = Boolean.hashCode(flag6);
        int value19 = (value17 + value18);
        int value20 = (value19 * 31);
        I0.c item = this.h;
        if (item != null) {
            int value21 = item.hashCode();
            int value22 = (value20 + value21);
            int value23 = (value22 * 31);
            X4.a item2 = this.i;
            int value24 = item2.hashCode();
            return (value23 + value24);
        }
        int value25 = (value20 + 0);
        int value26 = (value25 * 31);
        X4.a item3 = this.i;
        int value27 = item3.hashCode();
        return (value26 + value27);
    }

    public final boolean i() {
        return this.f;
    }

    public String toString() {
        boolean flag = this.a;
        boolean flag2 = this.b;
        boolean flag3 = this.c;
        java.util.List list = this.d;
        boolean flag4 = this.e;
        boolean flag5 = this.f;
        boolean flag6 = this.g;
        I0.c item = this.h;
        X4.a item2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(dnsProtectionEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", manualProxyEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", privateDnsEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", dnsFilters=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", dnsFilteringEnabled=");
        stringBuilder.append(flag4);
        stringBuilder.append(", userRulesEnabled=");
        stringBuilder.append(flag5);
        stringBuilder.append(", fakeDnsEnabled=");
        stringBuilder.append(flag6);
        stringBuilder.append(", selectedProxy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
