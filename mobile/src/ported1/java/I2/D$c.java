package I2;

/** FirewallNotificationsSettingsViewModel.kt */
public final class D$c {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final X4.a f;

    public D$c(int value, String name, String packageName, boolean flag, boolean flag2, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = value;
        this.b = name;
        this.c = packageName;
        this.d = flag;
        this.e = flag2;
        this.f = colorStrategy;
    }

    public final X4.a a() {
        return this.f;
    }

    public final String b() {
        return this.b;
    }

    public final boolean c() {
        return this.d;
    }

    public final String d() {
        return this.c;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.D$c;
            if (flag) {
                I2.D$c item = (I2.D$c) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag2) {
                        String text3 = this.c;
                        String text4 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                        if (flag3) {
                            boolean flag4 = this.d;
                            boolean flag5 = item.d;
                            if (flag4 == flag5) {
                                boolean flag6 = this.e;
                                boolean flag7 = item.e;
                                if (flag6 == flag7) {
                                    X4.a item2 = this.f;
                                    X4.a item3 = item.f;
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
            return false;
        }
        return true;
    }

    public final int f() {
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
        String text2 = this.c;
        int value7 = text2.hashCode();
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
        X4.a item = this.f;
        int value16 = item.hashCode();
        return (value15 + value16);
    }

    public String toString() {
        int value = this.a;
        String text = this.b;
        String text2 = this.c;
        boolean flag = this.d;
        boolean flag2 = this.e;
        X4.a item = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppToShow(uid=");
        stringBuilder.append(value);
        stringBuilder.append(", name=");
        stringBuilder.append(text);
        stringBuilder.append(", packageName=");
        stringBuilder.append(text2);
        stringBuilder.append(", notificationEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", trafficRoutingEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
