package W2;

/** AppStatisticsToShow.kt */
public final class b {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final long e;

    public b(String packageName, String appName, long value, long value2, long value3) {
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) appName, "appName");
        this.a = packageName;
        this.b = appName;
        this.c = value;
        this.d = value2;
        this.e = value3;
    }

    public final String a() {
        return this.b;
    }

    public final long b() {
        return this.c;
    }

    public final long c() {
        return this.d;
    }

    public final String d() {
        return this.a;
    }

    public final long e() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof W2.b;
            if (flag) {
                W2.b item = (W2.b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        long value = this.c;
                        long value2 = item.c;
                        int value3 = Long.compare(value, value2);
                        if (value3 == 0) {
                            long value4 = this.d;
                            long value5 = item.d;
                            int value6 = Long.compare(value4, value5);
                            if (value6 == 0) {
                                long value7 = this.e;
                                long value8 = item.e;
                                int value9 = Long.compare(value7, value8);
                                if (value9 == 0) {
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
        String text2 = this.b;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        long value6 = this.c;
        int value7 = Long.hashCode(value6);
        int value8 = (value5 + value7);
        int value9 = (value8 * 31);
        long value10 = this.d;
        int value11 = Long.hashCode(value10);
        int value12 = (value9 + value11);
        int value13 = (value12 * 31);
        long value14 = this.e;
        int value15 = Long.hashCode(value14);
        return (value13 + value15);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        long value = this.c;
        long value2 = this.d;
        long value3 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppStatisticsToShow(packageName=");
        stringBuilder.append(text);
        stringBuilder.append(", appName=");
        stringBuilder.append(text2);
        stringBuilder.append(", blockedAds=");
        stringBuilder.append(value);
        stringBuilder.append(", blockedTrackers=");
        stringBuilder.append(value2);
        stringBuilder.append(", totalRequests=");
        stringBuilder.append(value3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
