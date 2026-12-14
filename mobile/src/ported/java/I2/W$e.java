package I2;

/** QuickActionsViewModel.kt */
public final class W$e {
    public final X4.a a;
    public final java.util.List b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final String g;

    public W$e(X4.a headerColorStrategy, java.util.List cardInfos, int value, boolean flag, boolean flag2, boolean flag3, String privacyUrl) {
        kotlin.jvm.internal.p.g((Object) headerColorStrategy, "headerColorStrategy");
        kotlin.jvm.internal.p.g((Object) cardInfos, "cardInfos");
        kotlin.jvm.internal.p.g((Object) privacyUrl, "privacyUrl");
        this.a = headerColorStrategy;
        this.b = cardInfos;
        this.c = value;
        this.d = flag;
        this.e = flag2;
        this.f = flag3;
        this.g = privacyUrl;
    }

    public final java.util.List a() {
        return this.b;
    }

    public final boolean b() {
        return this.e;
    }

    public final boolean c() {
        return this.d;
    }

    public final X4.a d() {
        return this.a;
    }

    public final int e() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.W$e;
            if (flag) {
                I2.W$e item = (I2.W$e) object;
                X4.a item2 = this.a;
                X4.a item3 = item.a;
                if (item2 == item3) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                    if (flag2) {
                        int value = this.c;
                        int value2 = item.c;
                        if (value == value2) {
                            boolean flag3 = this.d;
                            boolean flag4 = item.d;
                            if (flag3 == flag4) {
                                boolean flag5 = this.e;
                                boolean flag6 = item.e;
                                if (flag5 == flag6) {
                                    boolean flag7 = this.f;
                                    boolean flag8 = item.f;
                                    if (flag7 == flag8) {
                                        String text = this.g;
                                        String text2 = item.g;
                                        boolean flag9 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                                        if (flag9) {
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
        return this.g;
    }

    public final boolean g() {
        return this.f;
    }

    public int hashCode() {
        X4.a item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        java.util.List list = this.b;
        int value3 = list.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        int value6 = this.c;
        int value7 = Integer.hashCode(value6);
        int value8 = (value5 + value7);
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
        String text = this.g;
        int value19 = text.hashCode();
        return (value18 + value19);
    }

    public String toString() {
        X4.a item = this.a;
        java.util.List list = this.b;
        int value = this.c;
        boolean flag = this.d;
        boolean flag2 = this.e;
        boolean flag3 = this.f;
        String text = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(headerColorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", cardInfos=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", newActionCardsCount=");
        stringBuilder.append(value);
        stringBuilder.append(", firewallProtectionEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", customFirewallRulesEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", usageAccessGiven=");
        stringBuilder.append(flag3);
        stringBuilder.append(", privacyUrl=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
