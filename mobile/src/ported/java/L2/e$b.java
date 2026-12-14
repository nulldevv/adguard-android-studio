package L2;

/** DnsProviderDetailsViewModel.kt */
public final class e$b {
    public final I3.a a;
    public final I3.b b;
    public final java.util.List c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final I0.c i;
    public final X4.a j;

    public e$b(I3.a provider, I3.b preferredServer, java.util.List preferredServerFeatures, boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5, I0.c item, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) provider, "provider");
        kotlin.jvm.internal.p.g((Object) preferredServer, "preferredServer");
        kotlin.jvm.internal.p.g((Object) preferredServerFeatures, "preferredServerFeatures");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = provider;
        this.b = preferredServer;
        this.c = preferredServerFeatures;
        this.d = flag;
        this.e = flag2;
        this.f = flag3;
        this.g = flag4;
        this.h = flag5;
        this.i = item;
        this.j = colorStrategy;
    }

    public final X4.a a() {
        return this.j;
    }

    public final boolean b() {
        return this.e;
    }

    public final boolean c() {
        return this.h;
    }

    public final boolean d() {
        return this.f;
    }

    public final I3.b e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L2.e$b;
            if (flag) {
                L2.e$b item = (L2.e$b) object;
                I3.a item2 = this.a;
                I3.a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    I3.b item4 = this.b;
                    I3.b item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                    if (flag3) {
                        java.util.List list = this.c;
                        java.util.List list2 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                        if (flag4) {
                            boolean flag5 = this.d;
                            boolean flag6 = item.d;
                            if (flag5 == flag6) {
                                boolean flag7 = this.e;
                                boolean flag8 = item.e;
                                if (flag7 == flag8) {
                                    boolean flag9 = this.f;
                                    boolean flag10 = item.f;
                                    if (flag9 == flag10) {
                                        boolean flag11 = this.g;
                                        boolean flag12 = item.g;
                                        if (flag11 == flag12) {
                                            boolean flag13 = this.h;
                                            boolean flag14 = item.h;
                                            if (flag13 == flag14) {
                                                I0.c item6 = this.i;
                                                I0.c item7 = item.i;
                                                boolean flag15 = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
                                                if (flag15) {
                                                    X4.a item8 = this.j;
                                                    X4.a item9 = item.j;
                                                    if (item8 == item9) {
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
            return false;
        }
        return true;
    }

    public final java.util.List f() {
        return this.c;
    }

    public final boolean g() {
        return this.g;
    }

    public final I3.a h() {
        return this.a;
    }

    public int hashCode() {
        I3.a item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        I3.b item2 = this.b;
        int value3 = item2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        java.util.List list = this.c;
        int value6 = list.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        boolean flag = this.d;
        int value9 = Boolean.hashCode(flag);
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        boolean flag2 = this.e;
        int value12 = Boolean.hashCode(flag2);
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        boolean flag3 = this.f;
        int value15 = Boolean.hashCode(flag3);
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        boolean flag4 = this.g;
        int value18 = Boolean.hashCode(flag4);
        int value19 = (value17 + value18);
        int value20 = (value19 * 31);
        boolean flag5 = this.h;
        int value21 = Boolean.hashCode(flag5);
        int value22 = (value20 + value21);
        int value23 = (value22 * 31);
        I0.c item3 = this.i;
        if (item3 != null) {
            int value24 = item3.hashCode();
            int value25 = (value23 + value24);
            int value26 = (value25 * 31);
            X4.a item4 = this.j;
            int value27 = item4.hashCode();
            return (value26 + value27);
        }
        int value28 = (value23 + 0);
        int value29 = (value28 * 31);
        X4.a item5 = this.j;
        int value30 = item5.hashCode();
        return (value29 + value30);
    }

    public final boolean i() {
        return this.d;
    }

    public final I0.c j() {
        return this.i;
    }

    public String toString() {
        I3.a item = this.a;
        I3.b item2 = this.b;
        java.util.List list = this.c;
        boolean flag = this.d;
        boolean flag2 = this.e;
        boolean flag3 = this.f;
        boolean flag4 = this.g;
        boolean flag5 = this.h;
        I0.c item3 = this.i;
        X4.a item4 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(provider=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", preferredServer=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", preferredServerFeatures=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", providerSelected=");
        stringBuilder.append(flag);
        stringBuilder.append(", dnsProtectionEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", manualProxyEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", privateDnsEnabled=");
        stringBuilder.append(flag4);
        stringBuilder.append(", fakeDnsEnabled=");
        stringBuilder.append(flag5);
        stringBuilder.append(", selectedProxy=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
