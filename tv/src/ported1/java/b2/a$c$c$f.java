package b2;

/** TvAboutLicenseViewModel.kt */
public final class a$c$c$f extends b2.a$c$c {
    public final H0.i$r a;
    public final H0.i$q b;
    public final java.util.Date c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final boolean h;
    public final String i;

    public a$c$c$f(H0.i$r subscriptionType, H0.i$q duration, java.util.Date expirationDate, int value, int value2, String text, String licenseKey, boolean flag, String text2) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) subscriptionType, "subscriptionType");
        kotlin.jvm.internal.p.f((Object) duration, "duration");
        kotlin.jvm.internal.p.f((Object) expirationDate, "expirationDate");
        kotlin.jvm.internal.p.f((Object) licenseKey, "licenseKey");
        this.a = subscriptionType;
        this.b = duration;
        this.c = expirationDate;
        this.d = value;
        this.e = value2;
        this.f = text;
        this.g = licenseKey;
        this.h = flag;
        this.i = text2;
    }

    public final String a() {
        return this.i;
    }

    public final H0.i$q b() {
        return this.b;
    }

    public final java.util.Date c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    public final String e() {
        return this.g;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.a$c$c$f;
            if (flag) {
                b2.a$c$c$f item = (b2.a$c$c$f) object;
                H0.i$r item2 = this.a;
                H0.i$r item3 = item.a;
                if (item2 == item3) {
                    H0.i$q item4 = this.b;
                    H0.i$q item5 = item.b;
                    if (item4 == item5) {
                        java.util.Date date = this.c;
                        java.util.Date date2 = item.c;
                        boolean flag2 = kotlin.jvm.internal.p.a((Object) date, (Object) date2);
                        if (flag2) {
                            int value = this.d;
                            int value2 = item.d;
                            if (value == value2) {
                                int value3 = this.e;
                                int value4 = item.e;
                                if (value3 == value4) {
                                    String text = this.f;
                                    String text2 = item.f;
                                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                                    if (flag3) {
                                        String text3 = this.g;
                                        String text4 = item.g;
                                        boolean flag4 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                                        if (flag4) {
                                            boolean flag5 = this.h;
                                            boolean flag6 = item.h;
                                            if (flag5 == flag6) {
                                                String text5 = this.i;
                                                String text6 = item.i;
                                                boolean flag7 = kotlin.jvm.internal.p.a((Object) text5, (Object) text6);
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
                return false;
            }
            return false;
        }
        return true;
    }

    public final String f() {
        return this.f;
    }

    public final int g() {
        return this.e;
    }

    public final H0.i$r h() {
        return this.a;
    }

    public int hashCode() {
        H0.i$r item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        H0.i$q item2 = this.b;
        int value3 = item2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        java.util.Date date = this.c;
        int value6 = date.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        int value9 = this.d;
        int value10 = Integer.hashCode(value9);
        int value11 = (value8 + value10);
        int value12 = (value11 * 31);
        int value13 = this.e;
        int value14 = Integer.hashCode(value13);
        int value15 = (value12 + value14);
        int value16 = (value15 * 31);
        String text = this.f;
        if (text != null) {
            int value17 = text.hashCode();
            int value18 = (value16 + value17);
            int value19 = (value18 * 31);
            String text2 = this.g;
            int value20 = text2.hashCode();
            int value21 = (value19 + value20);
            int value22 = (value21 * 31);
            boolean flag = this.h;
            int value23 = Boolean.hashCode(flag);
            int value24 = (value22 + value23);
            int value25 = (value24 * 31);
            String text3 = this.i;
            if (text3 != null) {
                int value26 = text3.hashCode();
                return (value25 + value26);
            }
            return (value25 + 0);
        }
        int value27 = (value16 + 0);
        int value28 = (value27 * 31);
        String text4 = this.g;
        int value29 = text4.hashCode();
        int value30 = (value28 + value29);
        int value31 = (value30 * 31);
        boolean flag2 = this.h;
        int value32 = Boolean.hashCode(flag2);
        int value33 = (value31 + value32);
        int value34 = (value33 * 31);
        String text5 = this.i;
        if (text5 != null) {
            int value35 = text5.hashCode();
            return (value34 + value35);
        }
        return (value34 + 0);
    }

    public final boolean i() {
        return this.h;
    }

    public String toString() {
        H0.i$r item = this.a;
        H0.i$q item2 = this.b;
        java.util.Date date = this.c;
        int value = this.d;
        int value2 = this.e;
        String text = this.f;
        String text2 = this.g;
        boolean flag = this.h;
        String text3 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PaidSubscription(subscriptionType=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", duration=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", expirationDate=");
        stringBuilder.append((Object) date);
        stringBuilder.append(", licenseDeviceCount=");
        stringBuilder.append(value);
        stringBuilder.append(", licenseMaxDeviceCount=");
        stringBuilder.append(value2);
        stringBuilder.append(", licenseKeyOwner=");
        stringBuilder.append(text);
        stringBuilder.append(", licenseKey=");
        stringBuilder.append(text2);
        stringBuilder.append(", upgradedFromTrial=");
        stringBuilder.append(flag);
        stringBuilder.append(", bindLicenseUrl=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
