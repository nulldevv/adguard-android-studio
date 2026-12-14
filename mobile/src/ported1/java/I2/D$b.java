package I2;

/** FirewallNotificationsSettingsViewModel.kt */
public final class D$b {
    public final String a;
    public final String b;
    public final X4.a c;

    public D$b(String name, String packageName, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = name;
        this.b = packageName;
        this.c = colorStrategy;
    }

    public final X4.a a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.D$b;
            if (flag) {
                I2.D$b item = (I2.D$b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        X4.a item2 = this.c;
                        X4.a item3 = item.c;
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
        return true;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        X4.a item = this.c;
        int value6 = item.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        X4.a item = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppInGroupToShow(name=");
        stringBuilder.append(text);
        stringBuilder.append(", packageName=");
        stringBuilder.append(text2);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
