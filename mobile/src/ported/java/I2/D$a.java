package I2;

/** FirewallNotificationsSettingsViewModel.kt */
public final class D$a {
    public final int a;
    public final String b;
    public final java.util.List c;
    public final java.util.List d;
    public final boolean e;
    public final boolean f;
    public final X4.a g;
    public boolean h;

    public D$a(int value, String name, java.util.List packageNames, java.util.List appsInGroup, boolean flag, boolean flag2, X4.a colorStrategy, boolean flag3) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) packageNames, "packageNames");
        kotlin.jvm.internal.p.g((Object) appsInGroup, "appsInGroup");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = value;
        this.b = name;
        this.c = packageNames;
        this.d = appsInGroup;
        this.e = flag;
        this.f = flag2;
        this.g = colorStrategy;
        this.h = flag3;
    }

    public final java.util.List a() {
        return this.d;
    }

    public final X4.a b() {
        return this.g;
    }

    public final String c() {
        return this.b;
    }

    public final boolean d() {
        return this.e;
    }

    public final boolean e() {
        return this.h;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.D$a;
            if (flag) {
                I2.D$a item = (I2.D$a) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag2) {
                        java.util.List list = this.c;
                        java.util.List list2 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                        if (flag3) {
                            java.util.List list3 = this.d;
                            java.util.List list4 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
                            if (flag4) {
                                boolean flag5 = this.e;
                                boolean flag6 = item.e;
                                if (flag5 == flag6) {
                                    boolean flag7 = this.f;
                                    boolean flag8 = item.f;
                                    if (flag7 == flag8) {
                                        X4.a item2 = this.g;
                                        X4.a item3 = item.g;
                                        if (item2 == item3) {
                                            boolean flag9 = this.h;
                                            boolean flag10 = item.h;
                                            if (flag9 == flag10) {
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

    public final java.util.List f() {
        return this.c;
    }

    public final boolean g() {
        return this.f;
    }

    public final int h() {
        return this.a;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        String text = this.b;
        int value4 = text.hashCode();
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        java.util.List list = this.c;
        int value7 = list.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        java.util.List list2 = this.d;
        int value10 = list2.hashCode();
        int value11 = (value9 + value10);
        int value12 = (value11 * 31);
        boolean flag = this.e;
        int value13 = Boolean.hashCode(flag);
        int value14 = (value12 + value13);
        int value15 = (value14 * 31);
        boolean flag2 = this.f;
        int value16 = Boolean.hashCode(flag2);
        int value17 = (value15 + value16);
        int value18 = (value17 * 31);
        X4.a item = this.g;
        int value19 = item.hashCode();
        int value20 = (value18 + value19);
        int value21 = (value20 * 31);
        boolean flag3 = this.h;
        int value22 = Boolean.hashCode(flag3);
        return (value21 + value22);
    }

    public final void i(boolean flag) {
        this.h = flag;
    }

    public String toString() {
        int value = this.a;
        String text = this.b;
        java.util.List list = this.c;
        java.util.List list2 = this.d;
        boolean flag = this.e;
        boolean flag2 = this.f;
        X4.a item = this.g;
        boolean flag3 = this.h;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppGroupToShow(uid=");
        stringBuilder.append(value);
        stringBuilder.append(", name=");
        stringBuilder.append(text);
        stringBuilder.append(", packageNames=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", appsInGroup=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", notificationEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", trafficRoutingEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", opened=");
        stringBuilder.append(flag3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
