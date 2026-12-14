package L2;

/** DnsModuleViewModel.kt */
public final class d$b {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final I0.c e;
    public final boolean f;
    public final L2.d$c g;
    public final X4.a h;

    public d$b(boolean flag, boolean flag2, boolean flag3, boolean flag4, I0.c item, boolean flag5, L2.d$c selectedServer, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) selectedServer, "selectedServer");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = flag;
        this.b = flag2;
        this.c = flag3;
        this.d = flag4;
        this.e = item;
        this.f = flag5;
        this.g = selectedServer;
        this.h = colorStrategy;
    }

    public final X4.a a() {
        return this.h;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.a;
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean e() {
        return this.f;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L2.d$b;
            if (flag) {
                L2.d$b item = (L2.d$b) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    boolean flag4 = this.b;
                    boolean flag5 = item.b;
                    if (flag4 == flag5) {
                        boolean flag6 = this.c;
                        boolean flag7 = item.c;
                        if (flag6 == flag7) {
                            boolean flag8 = this.d;
                            boolean flag9 = item.d;
                            if (flag8 == flag9) {
                                I0.c item2 = this.e;
                                I0.c item3 = item.e;
                                boolean flag10 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                                if (flag10) {
                                    boolean flag11 = this.f;
                                    boolean flag12 = item.f;
                                    if (flag11 == flag12) {
                                        L2.d$c item4 = this.g;
                                        L2.d$c item5 = item.g;
                                        boolean flag13 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                                        if (flag13) {
                                            X4.a item6 = this.h;
                                            X4.a item7 = item.h;
                                            if (item6 == item7) {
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
        return this.c;
    }

    public final I0.c g() {
        return this.e;
    }

    public final L2.d$c h() {
        return this.g;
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
        boolean flag4 = this.d;
        int value9 = Boolean.hashCode(flag4);
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        I0.c item = this.e;
        if (item != null) {
            int value12 = item.hashCode();
            int value13 = (value11 + value12);
            int value14 = (value13 * 31);
            boolean flag5 = this.f;
            int value15 = Boolean.hashCode(flag5);
            int value16 = (value14 + value15);
            int value17 = (value16 * 31);
            L2.d$c item2 = this.g;
            int value18 = item2.hashCode();
            int value19 = (value17 + value18);
            int value20 = (value19 * 31);
            X4.a item3 = this.h;
            int value21 = item3.hashCode();
            return (value20 + value21);
        }
        int value22 = (value11 + 0);
        int value23 = (value22 * 31);
        boolean flag6 = this.f;
        int value24 = Boolean.hashCode(flag6);
        int value25 = (value23 + value24);
        int value26 = (value25 * 31);
        L2.d$c item4 = this.g;
        int value27 = item4.hashCode();
        int value28 = (value26 + value27);
        int value29 = (value28 * 31);
        X4.a item5 = this.h;
        int value30 = item5.hashCode();
        return (value29 + value30);
    }

    public String toString() {
        boolean flag = this.a;
        boolean flag2 = this.b;
        boolean flag3 = this.c;
        boolean flag4 = this.d;
        I0.c item = this.e;
        boolean flag5 = this.f;
        L2.d$c item2 = this.g;
        X4.a item3 = this.h;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(dnsProtectionEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", dnsFilteringEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", privateDnsEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", fakeDnsEnabled=");
        stringBuilder.append(flag4);
        stringBuilder.append(", selectedProxy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", manualProxyEnabled=");
        stringBuilder.append(flag5);
        stringBuilder.append(", selectedServer=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
