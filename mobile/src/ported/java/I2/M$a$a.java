package I2;

/** LicenseOrTrialExpiredViewModel.kt */
public final class M$a$a implements I2.M$a {
    public final long a;
    public final long b;
    public final boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public M$a$a(long value, long value2, boolean flag, String licenseUrl, String activateLicenseUrl, String adBlockerUrl, String buyLicenseUrl) {
        kotlin.jvm.internal.p.g((Object) licenseUrl, "licenseUrl");
        kotlin.jvm.internal.p.g((Object) activateLicenseUrl, "activateLicenseUrl");
        kotlin.jvm.internal.p.g((Object) adBlockerUrl, "adBlockerUrl");
        kotlin.jvm.internal.p.g((Object) buyLicenseUrl, "buyLicenseUrl");
        this.a = value;
        this.b = value2;
        this.c = flag;
        this.d = licenseUrl;
        this.e = activateLicenseUrl;
        this.f = adBlockerUrl;
        this.g = buyLicenseUrl;
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.f;
    }

    public final String c() {
        return this.g;
    }

    public final String d() {
        return this.d;
    }

    public final boolean e() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.M$a$a;
            if (flag) {
                I2.M$a$a item = (I2.M$a$a) object;
                long value = this.a;
                long value2 = item.a;
                int value3 = Long.compare(value, value2);
                if (value3 == 0) {
                    long value4 = this.b;
                    long value5 = item.b;
                    int value6 = Long.compare(value4, value5);
                    if (value6 == 0) {
                        boolean flag2 = this.c;
                        boolean flag3 = item.c;
                        if (flag2 == flag3) {
                            String text = this.d;
                            String text2 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                            if (flag4) {
                                String text3 = this.e;
                                String text4 = item.e;
                                boolean flag5 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                                if (flag5) {
                                    String text5 = this.f;
                                    String text6 = item.f;
                                    boolean flag6 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
                                    if (flag6) {
                                        String text7 = this.g;
                                        String text8 = item.g;
                                        boolean flag7 = kotlin.jvm.internal.p.b((Object) text7, (Object) text8);
                                        if (flag7) {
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

    public final long f() {
        return this.a;
    }

    public final long g() {
        return this.b;
    }

    public int hashCode() {
        long value = this.a;
        int value2 = Long.hashCode(value);
        int value3 = (value2 * 31);
        long value4 = this.b;
        int value5 = Long.hashCode(value4);
        int value6 = (value3 + value5);
        int value7 = (value6 * 31);
        boolean flag = this.c;
        int value8 = Boolean.hashCode(flag);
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
        String text3 = this.f;
        int value17 = text3.hashCode();
        int value18 = (value16 + value17);
        int value19 = (value18 * 31);
        String text4 = this.g;
        int value20 = text4.hashCode();
        return (value19 + value20);
    }

    public String toString() {
        long value = this.a;
        long value2 = this.b;
        boolean flag = this.c;
        String text = this.d;
        String text2 = this.e;
        String text3 = this.f;
        String text4 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Config(savedDataUsage=");
        stringBuilder.append(value);
        stringBuilder.append(", totalBlocked=");
        stringBuilder.append(value2);
        stringBuilder.append(", paid=");
        stringBuilder.append(flag);
        stringBuilder.append(", licenseUrl=");
        stringBuilder.append(text);
        stringBuilder.append(", activateLicenseUrl=");
        stringBuilder.append(text2);
        stringBuilder.append(", adBlockerUrl=");
        stringBuilder.append(text3);
        stringBuilder.append(", buyLicenseUrl=");
        stringBuilder.append(text4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
