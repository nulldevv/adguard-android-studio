package l1;

/** VpnSettingsManager.kt */
public final class a$a {
    public final int a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final boolean g;

    public a$a(int value, String ipv4Address, boolean flag, boolean flag2, boolean flag3, String ipv6Address, boolean flag4) {
        kotlin.jvm.internal.p.g((Object) ipv4Address, "ipv4Address");
        kotlin.jvm.internal.p.g((Object) ipv6Address, "ipv6Address");
        this.a = value;
        this.b = ipv4Address;
        this.c = flag;
        this.d = flag2;
        this.e = flag3;
        this.f = ipv6Address;
        this.g = flag4;
    }

    public final boolean a() {
        return this.e;
    }

    public final boolean b() {
        return this.d;
    }

    public final boolean c() {
        return this.c;
    }

    public final String d() {
        return this.b;
    }

    public final String e() {
        return this.f;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof l1.a$a;
            if (flag) {
                l1.a$a item = (l1.a$a) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag2) {
                        boolean flag3 = this.c;
                        boolean flag4 = item.c;
                        if (flag3 == flag4) {
                            boolean flag5 = this.d;
                            boolean flag6 = item.d;
                            if (flag5 == flag6) {
                                boolean flag7 = this.e;
                                boolean flag8 = item.e;
                                if (flag7 == flag8) {
                                    String text3 = this.f;
                                    String text4 = item.f;
                                    boolean flag9 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                                    if (flag9) {
                                        boolean flag10 = this.g;
                                        boolean flag11 = item.g;
                                        if (flag10 == flag11) {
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

    public final int f() {
        return this.a;
    }

    public final boolean g() {
        return this.g;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        String text = this.b;
        int value4 = text.hashCode();
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        boolean flag = this.c;
        int value7 = Boolean.hashCode(flag);
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        boolean flag2 = this.d;
        int value10 = Boolean.hashCode(flag2);
        int value11 = (value9 + value10);
        int value12 = (value11 * 31);
        boolean flag3 = this.e;
        int value13 = Boolean.hashCode(flag3);
        int value14 = (value12 + value13);
        int value15 = (value14 * 31);
        String text2 = this.f;
        int value16 = text2.hashCode();
        int value17 = (value15 + value16);
        int value18 = (value17 * 31);
        boolean flag4 = this.g;
        int value19 = Boolean.hashCode(flag4);
        return (value18 + value19);
    }

    public String toString() {
        int value = this.a;
        String text = this.b;
        boolean flag = this.c;
        boolean flag2 = this.d;
        boolean flag3 = this.e;
        String text2 = this.f;
        boolean flag4 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForProtection(mtu=");
        stringBuilder.append(value);
        stringBuilder.append(", ipv4Address=");
        stringBuilder.append(text);
        stringBuilder.append(", includeGateway=");
        stringBuilder.append(flag);
        stringBuilder.append(", forceIPv4DefaultRoute=");
        stringBuilder.append(flag2);
        stringBuilder.append(", forceIPv4ComplexRoute=");
        stringBuilder.append(flag3);
        stringBuilder.append(", ipv6Address=");
        stringBuilder.append(text2);
        stringBuilder.append(", writePcap=");
        stringBuilder.append(flag4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
