package I2;

/** FirewallNotificationsSettingsViewModel.kt */
public final class D$e {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final X4.a d;
    public final String e;
    public final java.util.List f;
    public final java.util.List g;

    public D$e(boolean flag, boolean flag2, boolean flag3, X4.a colorStrategy, String privacyUrl, java.util.List apps, java.util.List appGroups) {
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        kotlin.jvm.internal.p.g((Object) privacyUrl, "privacyUrl");
        kotlin.jvm.internal.p.g((Object) apps, "apps");
        kotlin.jvm.internal.p.g((Object) appGroups, "appGroups");
        this.a = flag;
        this.b = flag2;
        this.c = flag3;
        this.d = colorStrategy;
        this.e = privacyUrl;
        this.f = apps;
        this.g = appGroups;
    }

    public final java.util.List a() {
        return this.g;
    }

    public final java.util.List b() {
        return this.f;
    }

    public final X4.a c() {
        return this.d;
    }

    public final boolean d() {
        return this.b;
    }

    public final boolean e() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.D$e;
            if (flag) {
                I2.D$e item = (I2.D$e) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    boolean flag4 = this.b;
                    boolean flag5 = item.b;
                    if (flag4 == flag5) {
                        boolean flag6 = this.c;
                        boolean flag7 = item.c;
                        if (flag6 == flag7) {
                            X4.a item2 = this.d;
                            X4.a item3 = item.d;
                            if (item2 == item3) {
                                String text = this.e;
                                String text2 = item.e;
                                boolean flag8 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                                if (flag8) {
                                    java.util.List list = this.f;
                                    java.util.List list2 = item.f;
                                    boolean flag9 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                                    if (flag9) {
                                        java.util.List list3 = this.g;
                                        java.util.List list4 = item.g;
                                        boolean flag10 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
                                        if (flag10) {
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
        return true;
    }

    public final String f() {
        return this.e;
    }

    public final boolean g() {
        return this.a;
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
        X4.a item = this.d;
        int value9 = item.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        String text = this.e;
        int value12 = text.hashCode();
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        java.util.List list = this.f;
        int value15 = list.hashCode();
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        java.util.List list2 = this.g;
        int value18 = list2.hashCode();
        return (value17 + value18);
    }

    public String toString() {
        boolean flag = this.a;
        boolean flag2 = this.b;
        boolean flag3 = this.c;
        X4.a item = this.d;
        String text = this.e;
        java.util.List list = this.f;
        java.util.List list2 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(usageAccessProvided=");
        stringBuilder.append(flag);
        stringBuilder.append(", firewallEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", notificationsEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", privacyUrl=");
        stringBuilder.append(text);
        stringBuilder.append(", apps=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", appGroups=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
