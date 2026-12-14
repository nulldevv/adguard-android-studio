package b2;

/** TvAboutLicenseViewModel.kt */
public final class a$c$c$e extends b2.a$c$c {
    public final H0.i$m a;
    public final H0.i$l b;
    public final int c;
    public final int d;
    public final String e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final String i;

    public a$c$c$e(H0.i$m licenseType, H0.i$l duration, int value, int value2, String text, String licenseKey, boolean flag, boolean flag2, String text2) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) licenseType, "licenseType");
        kotlin.jvm.internal.p.f((Object) duration, "duration");
        kotlin.jvm.internal.p.f((Object) licenseKey, "licenseKey");
        this.a = licenseType;
        this.b = duration;
        this.c = value;
        this.d = value2;
        this.e = text;
        this.f = licenseKey;
        this.g = flag;
        this.h = flag2;
        this.i = text2;
    }

    public final String a() {
        return this.i;
    }

    public final H0.i$l b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final String d() {
        return this.f;
    }

    public final String e() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.a$c$c$e;
            if (flag) {
                b2.a$c$c$e item = (b2.a$c$c$e) object;
                H0.i$m item2 = this.a;
                H0.i$m item3 = item.a;
                if (item2 == item3) {
                    H0.i$l item4 = this.b;
                    H0.i$l item5 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                    if (flag2) {
                        int value = this.c;
                        int value2 = item.c;
                        if (value == value2) {
                            int value3 = this.d;
                            int value4 = item.d;
                            if (value3 == value4) {
                                String text = this.e;
                                String text2 = item.e;
                                boolean flag3 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                                if (flag3) {
                                    String text3 = this.f;
                                    String text4 = item.f;
                                    boolean flag4 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                                    if (flag4) {
                                        boolean flag5 = this.g;
                                        boolean flag6 = item.g;
                                        if (flag5 == flag6) {
                                            boolean flag7 = this.h;
                                            boolean flag8 = item.h;
                                            if (flag7 == flag8) {
                                                String text5 = this.i;
                                                String text6 = item.i;
                                                boolean flag9 = kotlin.jvm.internal.p.a((Object) text5, (Object) text6);
                                                if (flag9) {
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
        return this.d;
    }

    public final H0.i$m g() {
        return this.a;
    }

    public final boolean h() {
        return this.h;
    }

    public int hashCode() {
        H0.i$m item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        H0.i$l item2 = this.b;
        int value3 = item2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        int value6 = this.c;
        int value7 = Integer.hashCode(value6);
        int value8 = (value5 + value7);
        int value9 = (value8 * 31);
        int value10 = this.d;
        int value11 = Integer.hashCode(value10);
        int value12 = (value9 + value11);
        int value13 = (value12 * 31);
        String text = this.e;
        if (text != null) {
            int value14 = text.hashCode();
            int value15 = (value13 + value14);
            int value16 = (value15 * 31);
            String text2 = this.f;
            int value17 = text2.hashCode();
            int value18 = (value16 + value17);
            int value19 = (value18 * 31);
            boolean flag = this.g;
            int value20 = Boolean.hashCode(flag);
            int value21 = (value19 + value20);
            int value22 = (value21 * 31);
            boolean flag2 = this.h;
            int value23 = Boolean.hashCode(flag2);
            int value24 = (value22 + value23);
            int value25 = (value24 * 31);
            String text3 = this.i;
            if (text3 != null) {
                int value26 = text3.hashCode();
                return (value25 + value26);
            }
            return (value25 + 0);
        }
        int value27 = (value13 + 0);
        int value28 = (value27 * 31);
        String text4 = this.f;
        int value29 = text4.hashCode();
        int value30 = (value28 + value29);
        int value31 = (value30 * 31);
        boolean flag3 = this.g;
        int value32 = Boolean.hashCode(flag3);
        int value33 = (value31 + value32);
        int value34 = (value33 * 31);
        boolean flag4 = this.h;
        int value35 = Boolean.hashCode(flag4);
        int value36 = (value34 + value35);
        int value37 = (value36 * 31);
        String text5 = this.i;
        if (text5 != null) {
            int value38 = text5.hashCode();
            return (value37 + value38);
        }
        return (value37 + 0);
    }

    public final boolean i() {
        return this.g;
    }

    public String toString() {
        H0.i$m item = this.a;
        H0.i$l item2 = this.b;
        int value = this.c;
        int value2 = this.d;
        String text = this.e;
        String text2 = this.f;
        boolean flag = this.g;
        boolean flag2 = this.h;
        String text3 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PaidLicense(licenseType=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", duration=");
        stringBuilder.append((Object) item2);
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
        stringBuilder.append(", needHidePositiveButton=");
        stringBuilder.append(flag2);
        stringBuilder.append(", bindLicenseUrl=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
