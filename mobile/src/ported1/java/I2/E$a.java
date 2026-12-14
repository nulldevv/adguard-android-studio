package I2;

/** FirewallRuleDetailsViewModel.kt */
public final class E$a {
    public final int a;
    public final int b;
    public final Integer c;
    public final String d;
    public final String e;
    public final long f;

    public E$a(int value, int value2, Integer integer, String versionName, String packageName, long value3) {
        kotlin.jvm.internal.p.g((Object) versionName, "versionName");
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        this.a = value;
        this.b = value2;
        this.c = integer;
        this.d = versionName;
        this.e = packageName;
        this.f = value3;
    }

    public final long a() {
        return this.f;
    }

    public final Integer b() {
        return this.c;
    }

    public final String c() {
        return this.e;
    }

    public final int d() {
        return this.b;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.E$a;
            if (flag) {
                I2.E$a item = (I2.E$a) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    int value3 = this.b;
                    int value4 = item.b;
                    if (value3 == value4) {
                        Integer integer = this.c;
                        Integer integer2 = item.c;
                        boolean flag2 = kotlin.jvm.internal.p.b((Object) integer, (Object) integer2);
                        if (flag2) {
                            String text = this.d;
                            String text2 = item.d;
                            boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                            if (flag3) {
                                String text3 = this.e;
                                String text4 = item.e;
                                boolean flag4 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                                if (flag4) {
                                    long value5 = this.f;
                                    long value6 = item.f;
                                    int value7 = Long.compare(value5, value6);
                                    if (value7 == 0) {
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

    public final String f() {
        return this.d;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        int value4 = this.b;
        int value5 = Integer.hashCode(value4);
        int value6 = (value3 + value5);
        int value7 = (value6 * 31);
        Integer integer = this.c;
        if (integer != null) {
            int value8 = integer.hashCode();
            int value9 = (value7 + value8);
            int value10 = (value9 * 31);
            String text = this.d;
            int value11 = text.hashCode();
            int value12 = (value10 + value11);
            int value13 = (value12 * 31);
            String text2 = this.e;
            int value14 = text2.hashCode();
            int value15 = (value13 + value14);
            int value16 = (value15 * 31);
            long value17 = this.f;
            int value18 = Long.hashCode(value17);
            return (value16 + value18);
        }
        int value19 = (value7 + 0);
        int value20 = (value19 * 31);
        String text3 = this.d;
        int value21 = text3.hashCode();
        int value22 = (value20 + value21);
        int value23 = (value22 * 31);
        String text4 = this.e;
        int value24 = text4.hashCode();
        int value25 = (value23 + value24);
        int value26 = (value25 * 31);
        long value27 = this.f;
        int value28 = Long.hashCode(value27);
        return (value26 + value28);
    }

    public String toString() {
        int value = this.a;
        int value2 = this.b;
        Integer integer = this.c;
        String text = this.d;
        String text2 = this.e;
        long value3 = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppInfo(uid=");
        stringBuilder.append(value);
        stringBuilder.append(", targetSdk=");
        stringBuilder.append(value2);
        stringBuilder.append(", category=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(", versionName=");
        stringBuilder.append(text);
        stringBuilder.append(", packageName=");
        stringBuilder.append(text2);
        stringBuilder.append(", buildVersion=");
        stringBuilder.append(value3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
