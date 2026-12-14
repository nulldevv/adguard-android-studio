package I2;

/** AppsOperatingThroughOutboundProxyViewModel.kt */
public final class l$e {
    public final java.util.List a;
    public final java.util.List b;
    public final boolean c;
    public final boolean d;
    public final X4.a e;

    public l$e(java.util.List appGroups, java.util.List appsToShow, boolean flag, boolean flag2, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) appGroups, "appGroups");
        kotlin.jvm.internal.p.g((Object) appsToShow, "appsToShow");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = appGroups;
        this.b = appsToShow;
        this.c = flag;
        this.d = flag2;
        this.e = colorStrategy;
    }

    public final java.util.List a() {
        return this.a;
    }

    public final java.util.List b() {
        return this.b;
    }

    public final X4.a c() {
        return this.e;
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean e() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.l$e;
            if (flag) {
                I2.l$e item = (I2.l$e) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    java.util.List list3 = this.b;
                    java.util.List list4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
                    if (flag3) {
                        boolean flag4 = this.c;
                        boolean flag5 = item.c;
                        if (flag4 == flag5) {
                            boolean flag6 = this.d;
                            boolean flag7 = item.d;
                            if (flag6 == flag7) {
                                X4.a item2 = this.e;
                                X4.a item3 = item.e;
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
        return true;
    }

    public int hashCode() {
        java.util.List list = this.a;
        int value = list.hashCode();
        int value2 = (value * 31);
        java.util.List list2 = this.b;
        int value3 = list2.hashCode();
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
        X4.a item = this.e;
        int value12 = item.hashCode();
        return (value11 + value12);
    }

    public String toString() {
        java.util.List list = this.a;
        java.util.List list2 = this.b;
        boolean flag = this.c;
        boolean flag2 = this.d;
        X4.a item = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(appGroups=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", appsToShow=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", outboundProxyEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", integrationEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
