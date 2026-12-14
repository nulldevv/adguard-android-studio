package V2;

/** ApplicationStatisticsViewModel.kt */
public final class e$a {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public e$a(boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5, boolean flag6, boolean flag7, boolean flag8, boolean flag9) {
        this.a = flag;
        this.b = flag2;
        this.c = flag3;
        this.d = flag4;
        this.e = flag5;
        this.f = flag6;
        this.g = flag7;
        this.h = flag8;
        this.i = flag9;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean b() {
        return this.f;
    }

    public final boolean c() {
        return this.h;
    }

    public final boolean d() {
        return this.c;
    }

    public final boolean e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof V2.e$a;
            if (flag) {
                V2.e$a item = (V2.e$a) object;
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
                                boolean flag10 = this.e;
                                boolean flag11 = item.e;
                                if (flag10 == flag11) {
                                    boolean flag12 = this.f;
                                    boolean flag13 = item.f;
                                    if (flag12 == flag13) {
                                        boolean flag14 = this.g;
                                        boolean flag15 = item.g;
                                        if (flag14 == flag15) {
                                            boolean flag16 = this.h;
                                            boolean flag17 = item.h;
                                            if (flag16 == flag17) {
                                                boolean flag18 = this.i;
                                                boolean flag19 = item.i;
                                                if (flag18 == flag19) {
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
        return this.d;
    }

    public final boolean g() {
        return this.i;
    }

    public final boolean h() {
        return this.e;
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
        boolean flag5 = this.e;
        int value12 = Boolean.hashCode(flag5);
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        boolean flag6 = this.f;
        int value15 = Boolean.hashCode(flag6);
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        boolean flag7 = this.g;
        int value18 = Boolean.hashCode(flag7);
        int value19 = (value17 + value18);
        int value20 = (value19 * 31);
        boolean flag8 = this.h;
        int value21 = Boolean.hashCode(flag8);
        int value22 = (value20 + value21);
        int value23 = (value22 * 31);
        boolean flag9 = this.i;
        int value24 = Boolean.hashCode(flag9);
        return (value23 + value24);
    }

    public final boolean i() {
        return this.g;
    }

    public String toString() {
        boolean flag = this.a;
        boolean flag2 = this.b;
        boolean flag3 = this.c;
        boolean flag4 = this.d;
        boolean flag5 = this.e;
        boolean flag6 = this.f;
        boolean flag7 = this.g;
        boolean flag8 = this.h;
        boolean flag9 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppManagementSettings(blockAdsAllowed=");
        stringBuilder.append(flag);
        stringBuilder.append(", filterTrafficAllowed=");
        stringBuilder.append(flag2);
        stringBuilder.append(", filterHttpsTraffic=");
        stringBuilder.append(flag3);
        stringBuilder.append(", processThroughOutboundProxyAllowed=");
        stringBuilder.append(flag4);
        stringBuilder.append(", wifiAccessAllowed=");
        stringBuilder.append(flag5);
        stringBuilder.append(", cellularAccessAllowed=");
        stringBuilder.append(flag6);
        stringBuilder.append(", wifiAccessWhenScreenIsOffAllowed=");
        stringBuilder.append(flag7);
        stringBuilder.append(", cellularAccessWhenScreenIsOffAllowed=");
        stringBuilder.append(flag8);
        stringBuilder.append(", roamingAccessAllowed=");
        stringBuilder.append(flag9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
