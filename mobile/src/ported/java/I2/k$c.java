package I2;

/** AppsManagementViewModel.kt */
public final class k$c {
    public final int a;
    public final java.util.List b;
    public final X4.a c;
    public final boolean d;
    public boolean e;
    public final boolean f;
    public boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    public k$c(int value, java.util.List apps, X4.a iconColorStrategy, boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5, boolean flag6, boolean flag7) {
        kotlin.jvm.internal.p.g((Object) apps, "apps");
        kotlin.jvm.internal.p.g((Object) iconColorStrategy, "iconColorStrategy");
        this.a = value;
        this.b = apps;
        this.c = iconColorStrategy;
        this.d = flag;
        this.e = flag2;
        this.f = flag3;
        this.g = flag4;
        this.h = flag5;
        this.i = flag6;
        this.j = flag7;
    }

    public final boolean a() {
        return this.f;
    }

    public final java.util.List b() {
        return this.b;
    }

    public final boolean c() {
        return this.g;
    }

    public final boolean d() {
        return this.j;
    }

    public final boolean e() {
        return this.h;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.k$c;
            if (flag) {
                I2.k$c item = (I2.k$c) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                    if (flag2) {
                        X4.a item2 = this.c;
                        X4.a item3 = item.c;
                        if (item2 == item3) {
                            boolean flag3 = this.d;
                            boolean flag4 = item.d;
                            if (flag3 == flag4) {
                                boolean flag5 = this.e;
                                boolean flag6 = item.e;
                                if (flag5 == flag6) {
                                    boolean flag7 = this.f;
                                    boolean flag8 = item.f;
                                    if (flag7 == flag8) {
                                        boolean flag9 = this.g;
                                        boolean flag10 = item.g;
                                        if (flag9 == flag10) {
                                            boolean flag11 = this.h;
                                            boolean flag12 = item.h;
                                            if (flag11 == flag12) {
                                                boolean flag13 = this.i;
                                                boolean flag14 = item.i;
                                                if (flag13 == flag14) {
                                                    boolean flag15 = this.j;
                                                    boolean flag16 = item.j;
                                                    if (flag15 == flag16) {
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

    public final X4.a f() {
        return this.c;
    }

    public final boolean g() {
        return this.i;
    }

    public final boolean h() {
        return this.d;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        java.util.List list = this.b;
        int value4 = list.hashCode();
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        X4.a item = this.c;
        int value7 = item.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        boolean flag = this.d;
        int value10 = Boolean.hashCode(flag);
        int value11 = (value9 + value10);
        int value12 = (value11 * 31);
        boolean flag2 = this.e;
        int value13 = Boolean.hashCode(flag2);
        int value14 = (value12 + value13);
        int value15 = (value14 * 31);
        boolean flag3 = this.f;
        int value16 = Boolean.hashCode(flag3);
        int value17 = (value15 + value16);
        int value18 = (value17 * 31);
        boolean flag4 = this.g;
        int value19 = Boolean.hashCode(flag4);
        int value20 = (value18 + value19);
        int value21 = (value20 * 31);
        boolean flag5 = this.h;
        int value22 = Boolean.hashCode(flag5);
        int value23 = (value21 + value22);
        int value24 = (value23 * 31);
        boolean flag6 = this.i;
        int value25 = Boolean.hashCode(flag6);
        int value26 = (value24 + value25);
        int value27 = (value26 * 31);
        boolean flag7 = this.j;
        int value28 = Boolean.hashCode(flag7);
        return (value27 + value28);
    }

    public final int i() {
        return this.a;
    }

    public String toString() {
        int value = this.a;
        java.util.List list = this.b;
        X4.a item = this.c;
        boolean flag = this.d;
        boolean flag2 = this.e;
        boolean flag3 = this.f;
        boolean flag4 = this.g;
        boolean flag5 = this.h;
        boolean flag6 = this.i;
        boolean flag7 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppGroupToShow(uid=");
        stringBuilder.append(value);
        stringBuilder.append(", apps=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", iconColorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", trafficRoutingEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", blockAdsAllowed=");
        stringBuilder.append(flag2);
        stringBuilder.append(", adBlockingEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", filterTrafficAllowed=");
        stringBuilder.append(flag4);
        stringBuilder.append(", httpsFilteringEnabled=");
        stringBuilder.append(flag5);
        stringBuilder.append(", proxyEnabled=");
        stringBuilder.append(flag6);
        stringBuilder.append(", firewallEnabled=");
        stringBuilder.append(flag7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
