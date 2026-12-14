package I2;
import H.w;

/** AssistantViewModel.kt */
public final class m$a {
    public final String a;
    public final int b;
    public final String c;
    public final long d;
    public final w e;

    public m$a(String packageName, int value, String appName, long value2, w item) {
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) appName, "appName");
        this.a = packageName;
        this.b = value;
        this.c = appName;
        this.d = value2;
        this.e = item;
    }

    public final String a() {
        return this.c;
    }

    public final w b() {
        return this.e;
    }

    public final String c() {
        return this.a;
    }

    public final long d() {
        return this.d;
    }

    public final int e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.m$a;
            if (flag) {
                I2.m$a item = (I2.m$a) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    int value = this.b;
                    int value2 = item.b;
                    if (value == value2) {
                        String text3 = this.c;
                        String text4 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                        if (flag3) {
                            long value3 = this.d;
                            long value4 = item.d;
                            int value5 = Long.compare(value3, value4);
                            if (value5 == 0) {
                                w item2 = this.e;
                                w item3 = item.e;
                                boolean flag4 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                                if (flag4) {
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
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        int value3 = this.b;
        int value4 = Integer.hashCode(value3);
        int value5 = (value2 + value4);
        int value6 = (value5 * 31);
        String text2 = this.c;
        int value7 = text2.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        long value10 = this.d;
        int value11 = Long.hashCode(value10);
        int value12 = (value9 + value11);
        int value13 = (value12 * 31);
        w item = this.e;
        if (item != null) {
            int value14 = item.hashCode();
            return (value13 + value14);
        }
        return (value13 + 0);
    }

    public String toString() {
        String text = this.a;
        int value = this.b;
        String text2 = this.c;
        long value2 = this.d;
        w item = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("App(packageName=");
        stringBuilder.append(text);
        stringBuilder.append(", uid=");
        stringBuilder.append(value);
        stringBuilder.append(", appName=");
        stringBuilder.append(text2);
        stringBuilder.append(", time=");
        stringBuilder.append(value2);
        stringBuilder.append(", firewallBlockingStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
