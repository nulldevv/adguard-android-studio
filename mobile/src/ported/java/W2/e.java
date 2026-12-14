package W2;

/** CompanyStatisticsToShow.kt */
public final class e {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;

    public e(String name, String displayName, String text, long value, long value2, long value3) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) displayName, "displayName");
        this.a = name;
        this.b = displayName;
        this.c = text;
        this.d = value;
        this.e = value2;
        this.f = value3;
    }

    public final long a() {
        return this.d;
    }

    public final long b() {
        return this.e;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.c;
    }

    public final String e() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof W2.e;
            if (flag) {
                W2.e item = (W2.e) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        String text5 = this.c;
                        String text6 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
                        if (flag4) {
                            long value = this.d;
                            long value2 = item.d;
                            int value3 = Long.compare(value, value2);
                            if (value3 == 0) {
                                long value4 = this.e;
                                long value5 = item.e;
                                int value6 = Long.compare(value4, value5);
                                if (value6 == 0) {
                                    long value7 = this.f;
                                    long value8 = item.f;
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
            return false;
        }
        return true;
    }

    public final long f() {
        return this.f;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text3 = this.c;
        if (text3 != null) {
            int value6 = text3.hashCode();
            int value7 = (value5 + value6);
            int value8 = (value7 * 31);
            long value9 = this.d;
            int value10 = Long.hashCode(value9);
            int value11 = (value8 + value10);
            int value12 = (value11 * 31);
            long value13 = this.e;
            int value14 = Long.hashCode(value13);
            int value15 = (value12 + value14);
            int value16 = (value15 * 31);
            long value17 = this.f;
            int value18 = Long.hashCode(value17);
            return (value16 + value18);
        }
        int value19 = (value5 + 0);
        int value20 = (value19 * 31);
        long value21 = this.d;
        int value22 = Long.hashCode(value21);
        int value23 = (value20 + value22);
        int value24 = (value23 * 31);
        long value25 = this.e;
        int value26 = Long.hashCode(value25);
        int value27 = (value24 + value26);
        int value28 = (value27 * 31);
        long value29 = this.f;
        int value30 = Long.hashCode(value29);
        return (value28 + value30);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        long value = this.d;
        long value2 = this.e;
        long value3 = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CompanyStatisticsToShow(name=");
        stringBuilder.append(text);
        stringBuilder.append(", displayName=");
        stringBuilder.append(text2);
        stringBuilder.append(", iconUrl=");
        stringBuilder.append(text3);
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
