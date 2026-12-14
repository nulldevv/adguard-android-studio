package b2;

/** TvAboutLicenseViewModel.kt */
public final class a$c$c$g extends b2.a$c$c {
    public final H0.i$r a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final java.util.Date f;
    public final H0.i$q g;
    public final boolean h;
    public final String i;

    public a$c$c$g(H0.i$r subscriptionType, int value, int value2, String text, String licenseKey, java.util.Date nextBillDate, H0.i$q duration, boolean flag, String text2) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) subscriptionType, "subscriptionType");
        kotlin.jvm.internal.p.f((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.f((Object) nextBillDate, "nextBillDate");
        kotlin.jvm.internal.p.f((Object) duration, "duration");
        this.a = subscriptionType;
        this.b = value;
        this.c = value2;
        this.d = text;
        this.e = licenseKey;
        this.f = nextBillDate;
        this.g = duration;
        this.h = flag;
        this.i = text2;
    }

    public final String a() {
        return this.i;
    }

    public final H0.i$q b() {
        return this.g;
    }

    public final int c() {
        return this.b;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.a$c$c$g;
            if (flag) {
                b2.a$c$c$g item = (b2.a$c$c$g) object;
                H0.i$r item2 = this.a;
                H0.i$r item3 = item.a;
                if (item2 == item3) {
                    int value = this.b;
                    int value2 = item.b;
                    if (value == value2) {
                        int value3 = this.c;
                        int value4 = item.c;
                        if (value3 == value4) {
                            String text = this.d;
                            String text2 = item.d;
                            boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                            if (flag2) {
                                String text3 = this.e;
                                String text4 = item.e;
                                boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                                if (flag3) {
                                    java.util.Date date = this.f;
                                    java.util.Date date2 = item.f;
                                    boolean flag4 = kotlin.jvm.internal.p.a((Object) date, (Object) date2);
                                    if (flag4) {
                                        H0.i$q item4 = this.g;
                                        H0.i$q item5 = item.g;
                                        if (item4 == item5) {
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

    public final int f() {
        return this.c;
    }

    public final java.util.Date g() {
        return this.f;
    }

    public final H0.i$r h() {
        return this.a;
    }

    public int hashCode() {
        H0.i$r item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        int value3 = this.b;
        int value4 = Integer.hashCode(value3);
        int value5 = (value2 + value4);
        int value6 = (value5 * 31);
        int value7 = this.c;
        int value8 = Integer.hashCode(value7);
        int value9 = (value6 + value8);
        int value10 = (value9 * 31);
        String text = this.d;
        if (text != null) {
            int value11 = text.hashCode();
            int value12 = (value10 + value11);
            int value13 = (value12 * 31);
            String text2 = this.e;
            int value14 = text2.hashCode();
            int value15 = (value13 + value14);
            int value16 = (value15 * 31);
            java.util.Date date = this.f;
            int value17 = date.hashCode();
            int value18 = (value16 + value17);
            int value19 = (value18 * 31);
            H0.i$q item2 = this.g;
            int value20 = item2.hashCode();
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
        int value27 = (value10 + 0);
        int value28 = (value27 * 31);
        String text4 = this.e;
        int value29 = text4.hashCode();
        int value30 = (value28 + value29);
        int value31 = (value30 * 31);
        java.util.Date date2 = this.f;
        int value32 = date2.hashCode();
        int value33 = (value31 + value32);
        int value34 = (value33 * 31);
        H0.i$q item3 = this.g;
        int value35 = item3.hashCode();
        int value36 = (value34 + value35);
        int value37 = (value36 * 31);
        boolean flag2 = this.h;
        int value38 = Boolean.hashCode(flag2);
        int value39 = (value37 + value38);
        int value40 = (value39 * 31);
        String text5 = this.i;
        if (text5 != null) {
            int value41 = text5.hashCode();
            return (value40 + value41);
        }
        return (value40 + 0);
    }

    public final boolean i() {
        return this.h;
    }

    public String toString() {
        H0.i$r item = this.a;
        int value = this.b;
        int value2 = this.c;
        String text = this.d;
        String text2 = this.e;
        java.util.Date date = this.f;
        H0.i$q item2 = this.g;
        boolean flag = this.h;
        String text3 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PastDueSubscription(subscriptionType=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", licenseDeviceCount=");
        stringBuilder.append(value);
        stringBuilder.append(", licenseMaxDeviceCount=");
        stringBuilder.append(value2);
        stringBuilder.append(", licenseKeyOwner=");
        stringBuilder.append(text);
        stringBuilder.append(", licenseKey=");
        stringBuilder.append(text2);
        stringBuilder.append(", nextBillDate=");
        stringBuilder.append((Object) date);
        stringBuilder.append(", duration=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", upgradedFromTrial=");
        stringBuilder.append(flag);
        stringBuilder.append(", bindLicenseUrl=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
