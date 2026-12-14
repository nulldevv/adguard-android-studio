package L2;

/** AutomaticDnsViewModel.kt */
public final class a$d {
    public final L2.a$e a;
    public final java.util.List b;
    public final java.util.List c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final I0.c j;
    public final X4.a k;

    public a$d(L2.a$e systemUpstreams, java.util.List outboundProxyUpstreams, java.util.List defaultOutboundProxyUpstreams, boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5, boolean flag6, I0.c item, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) systemUpstreams, "systemUpstreams");
        kotlin.jvm.internal.p.g((Object) outboundProxyUpstreams, "outboundProxyUpstreams");
        kotlin.jvm.internal.p.g((Object) defaultOutboundProxyUpstreams, "defaultOutboundProxyUpstreams");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = systemUpstreams;
        this.b = outboundProxyUpstreams;
        this.c = defaultOutboundProxyUpstreams;
        this.d = flag;
        this.e = flag2;
        this.f = flag3;
        this.g = flag4;
        this.h = flag5;
        this.i = flag6;
        this.j = item;
        this.k = colorStrategy;
    }

    public final X4.a a() {
        return this.k;
    }

    public final java.util.List b() {
        return this.c;
    }

    public final boolean c() {
        return this.f;
    }

    public final boolean d() {
        return this.i;
    }

    public final boolean e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L2.a$d;
            if (flag) {
                L2.a$d item = (L2.a$d) object;
                L2.a$e item2 = this.a;
                L2.a$e item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                    if (flag3) {
                        java.util.List list3 = this.c;
                        java.util.List list4 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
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
                                                boolean flag15 = this.i;
                                                boolean flag16 = item.i;
                                                if (flag15 == flag16) {
                                                    I0.c item4 = this.j;
                                                    I0.c item5 = item.j;
                                                    boolean flag17 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                                                    if (flag17) {
                                                        X4.a item6 = this.k;
                                                        X4.a item7 = item.k;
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
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        return this.h;
    }

    public final java.util.List g() {
        return this.b;
    }

    public final boolean h() {
        return this.g;
    }

    public int hashCode() {
        L2.a$e item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        java.util.List list = this.b;
        int value3 = list.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        java.util.List list2 = this.c;
        int value6 = list2.hashCode();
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
        boolean flag6 = this.i;
        int value24 = Boolean.hashCode(flag6);
        int value25 = (value23 + value24);
        int value26 = (value25 * 31);
        I0.c item2 = this.j;
        if (item2 != null) {
            int value27 = item2.hashCode();
            int value28 = (value26 + value27);
            int value29 = (value28 * 31);
            X4.a item3 = this.k;
            int value30 = item3.hashCode();
            return (value29 + value30);
        }
        int value31 = (value26 + 0);
        int value32 = (value31 * 31);
        X4.a item4 = this.k;
        int value33 = item4.hashCode();
        return (value32 + value33);
    }

    public final boolean i() {
        return this.e;
    }

    public final I0.c j() {
        return this.j;
    }

    public final L2.a$e k() {
        return this.a;
    }

    public String toString() {
        L2.a$e item = this.a;
        java.util.List list = this.b;
        java.util.List list2 = this.c;
        boolean flag = this.d;
        boolean flag2 = this.e;
        boolean flag3 = this.f;
        boolean flag4 = this.g;
        boolean flag5 = this.h;
        boolean flag6 = this.i;
        I0.c item2 = this.j;
        X4.a item3 = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(systemUpstreams=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", outboundProxyUpstreams=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", defaultOutboundProxyUpstreams=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", integrationOrOutboundProxyEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", selected=");
        stringBuilder.append(flag2);
        stringBuilder.append(", dnsModuleEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", privateDnsEnabled=");
        stringBuilder.append(flag4);
        stringBuilder.append(", manualProxyEnabled=");
        stringBuilder.append(flag5);
        stringBuilder.append(", fakeDnsEnabled=");
        stringBuilder.append(flag6);
        stringBuilder.append(", selectedProxy=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
