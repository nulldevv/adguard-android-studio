package S2;

/** RoutingModeViewModel.kt */
public final class h$b {
    public java.util.List a;
    public boolean b;
    public int c;
    public final boolean d;
    public final boolean e;

    public h$b(java.util.List modes, boolean flag, int value, boolean flag2, boolean flag3) {
        kotlin.jvm.internal.p.g((Object) modes, "modes");
        this.a = modes;
        this.b = flag;
        this.c = value;
        this.d = flag2;
        this.e = flag3;
    }

    public final boolean a() {
        return this.d;
    }

    public final int b() {
        return this.c;
    }

    public final java.util.List c() {
        return this.a;
    }

    public final boolean d() {
        return this.b;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof S2.h$b;
            if (flag) {
                S2.h$b item = (S2.h$b) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
                        int value = this.c;
                        int value2 = item.c;
                        if (value == value2) {
                            boolean flag5 = this.d;
                            boolean flag6 = item.d;
                            if (flag5 == flag6) {
                                boolean flag7 = this.e;
                                boolean flag8 = item.e;
                                if (flag7 == flag8) {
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
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        int value6 = this.c;
        int value7 = Integer.hashCode(value6);
        int value8 = (value5 + value7);
        int value9 = (value8 * 31);
        boolean flag2 = this.d;
        int value10 = Boolean.hashCode(flag2);
        int value11 = (value9 + value10);
        int value12 = (value11 * 31);
        boolean flag3 = this.e;
        int value13 = Boolean.hashCode(flag3);
        return (value12 + value13);
    }

    public String toString() {
        java.util.List list = this.a;
        boolean flag = this.b;
        int value = this.c;
        boolean flag2 = this.d;
        boolean flag3 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(modes=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", portEntityEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", manualProxyPortValue=");
        stringBuilder.append(value);
        stringBuilder.append(", androidPieAndLower=");
        stringBuilder.append(flag2);
        stringBuilder.append(", isRooted=");
        stringBuilder.append(flag3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
