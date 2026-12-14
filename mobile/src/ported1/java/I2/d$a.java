package I2;

/** AdBlockingViewModel.kt */
public final class d$a {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final java.util.List d;
    public final X4.a e;

    public d$a(boolean flag, boolean flag2, boolean flag3, java.util.List list, X4.a itemsColorStrategy) {
        kotlin.jvm.internal.p.g((Object) itemsColorStrategy, "itemsColorStrategy");
        this.a = flag;
        this.b = flag2;
        this.c = flag3;
        this.d = list;
        this.e = itemsColorStrategy;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final X4.a c() {
        return this.e;
    }

    public final boolean d() {
        return this.c;
    }

    public final java.util.List e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.d$a;
            if (flag) {
                I2.d$a item = (I2.d$a) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    boolean flag4 = this.b;
                    boolean flag5 = item.b;
                    if (flag4 == flag5) {
                        boolean flag6 = this.c;
                        boolean flag7 = item.c;
                        if (flag6 == flag7) {
                            java.util.List list = this.d;
                            java.util.List list2 = item.d;
                            boolean flag8 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                            if (flag8) {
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
        java.util.List list = this.d;
        if (list != null) {
            int value9 = list.hashCode();
            int value10 = (value8 + value9);
            int value11 = (value10 * 31);
            X4.a item = this.e;
            int value12 = item.hashCode();
            return (value11 + value12);
        }
        int value13 = (value8 + 0);
        int value14 = (value13 * 31);
        X4.a item2 = this.e;
        int value15 = item2.hashCode();
        return (value14 + value15);
    }

    public String toString() {
        boolean flag = this.a;
        boolean flag2 = this.b;
        boolean flag3 = this.c;
        java.util.List list = this.d;
        X4.a item = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(adBlockingEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", baseProtectionEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", languageSpecificAdBlockingEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", otherEnabledFilters=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", itemsColorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
