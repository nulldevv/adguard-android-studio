package I2;

/** DnsFilterDetailsViewModel.kt */
public final class t$b {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final o1.b e;
    public final Integer f;
    public final java.util.Map g;
    public final boolean h;
    public final boolean i;
    public final I0.c j;
    public final X4.a k;

    public t$b(boolean flag, boolean flag2, boolean flag3, boolean flag4, o1.b dnsFilterWithMeta, Integer integer, java.util.Map tags, boolean flag5, boolean flag6, I0.c item, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) dnsFilterWithMeta, "dnsFilterWithMeta");
        kotlin.jvm.internal.p.g((Object) tags, "tags");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = flag;
        this.b = flag2;
        this.c = flag3;
        this.d = flag4;
        this.e = dnsFilterWithMeta;
        this.f = integer;
        this.g = tags;
        this.h = flag5;
        this.i = flag6;
        this.j = item;
        this.k = colorStrategy;
    }

    public final X4.a a() {
        return this.k;
    }

    public final o1.b b() {
        return this.e;
    }

    public final boolean c() {
        return this.a;
    }

    public final boolean d() {
        return this.b;
    }

    public final boolean e() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.t$b;
            if (flag) {
                I2.t$b item = (I2.t$b) object;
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
                                o1.b item2 = this.e;
                                o1.b item3 = item.e;
                                boolean flag10 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                                if (flag10) {
                                    Integer integer = this.f;
                                    Integer integer2 = item.f;
                                    boolean flag11 = kotlin.jvm.internal.p.b((Object) integer, (Object) integer2);
                                    if (flag11) {
                                        java.util.Map map = this.g;
                                        java.util.Map map2 = item.g;
                                        boolean flag12 = kotlin.jvm.internal.p.b((Object) map, (Object) map2);
                                        if (flag12) {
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
        return this.c;
    }

    public final boolean g() {
        return this.d;
    }

    public final Integer h() {
        return this.f;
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
        o1.b item = this.e;
        int value12 = item.hashCode();
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        Integer integer = this.f;
        if (integer != null) {
            int value15 = integer.hashCode();
            int value16 = (value14 + value15);
            int value17 = (value16 * 31);
            java.util.Map map = this.g;
            int value18 = map.hashCode();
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
        int value34 = (value14 + 0);
        int value35 = (value34 * 31);
        java.util.Map map2 = this.g;
        int value36 = map2.hashCode();
        int value37 = (value35 + value36);
        int value38 = (value37 * 31);
        boolean flag7 = this.h;
        int value39 = Boolean.hashCode(flag7);
        int value40 = (value38 + value39);
        int value41 = (value40 * 31);
        boolean flag8 = this.i;
        int value42 = Boolean.hashCode(flag8);
        int value43 = (value41 + value42);
        int value44 = (value43 * 31);
        I0.c item5 = this.j;
        if (item5 != null) {
            int value45 = item5.hashCode();
            int value46 = (value44 + value45);
            int value47 = (value46 * 31);
            X4.a item6 = this.k;
            int value48 = item6.hashCode();
            return (value47 + value48);
        }
        int value49 = (value44 + 0);
        int value50 = (value49 * 31);
        X4.a item7 = this.k;
        int value51 = item7.hashCode();
        return (value50 + value51);
    }

    public final I0.c i() {
        return this.j;
    }

    public final java.util.Map j() {
        return this.g;
    }

    public final boolean k() {
        return this.h;
    }

    public String toString() {
        boolean flag = this.a;
        boolean flag2 = this.b;
        boolean flag3 = this.c;
        boolean flag4 = this.d;
        o1.b item = this.e;
        Integer integer = this.f;
        java.util.Map map = this.g;
        boolean flag5 = this.h;
        boolean flag6 = this.i;
        I0.c item2 = this.j;
        X4.a item3 = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(dnsFilteringEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", dnsProtectionEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", manualProxyEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", privateDnsEnabled=");
        stringBuilder.append(flag4);
        stringBuilder.append(", dnsFilterWithMeta=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", rulesCount=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(", tags=");
        stringBuilder.append((Object) map);
        stringBuilder.append(", isCustomFilter=");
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
