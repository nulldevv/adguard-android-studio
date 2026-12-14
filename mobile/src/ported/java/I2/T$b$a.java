package I2;

/** PromoViewModel.kt */
public final class T$b$a implements I2.T$b {
    public final I2.T$d a;
    public final N0.k b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public T$b$a(I2.T$d state, N0.k plusState, String buyLicenseUrl, String activateTrialUrl, String licenseUrl, String activateLicenseUrl, String adBlockerUrl) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        kotlin.jvm.internal.p.g((Object) plusState, "plusState");
        kotlin.jvm.internal.p.g((Object) buyLicenseUrl, "buyLicenseUrl");
        kotlin.jvm.internal.p.g((Object) activateTrialUrl, "activateTrialUrl");
        kotlin.jvm.internal.p.g((Object) licenseUrl, "licenseUrl");
        kotlin.jvm.internal.p.g((Object) activateLicenseUrl, "activateLicenseUrl");
        kotlin.jvm.internal.p.g((Object) adBlockerUrl, "adBlockerUrl");
        this.a = state;
        this.b = plusState;
        this.c = buyLicenseUrl;
        this.d = activateTrialUrl;
        this.e = licenseUrl;
        this.f = activateLicenseUrl;
        this.g = adBlockerUrl;
    }

    public final String a() {
        return this.f;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.g;
    }

    public final String d() {
        return this.c;
    }

    public final String e() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.T$b$a;
            if (flag) {
                I2.T$b$a item = (I2.T$b$a) object;
                I2.T$d item2 = this.a;
                I2.T$d item3 = item.a;
                if (item2 == item3) {
                    N0.k item4 = this.b;
                    N0.k item5 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                    if (flag2) {
                        String text = this.c;
                        String text2 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                        if (flag3) {
                            String text3 = this.d;
                            String text4 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                            if (flag4) {
                                String text5 = this.e;
                                String text6 = item.e;
                                boolean flag5 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
                                if (flag5) {
                                    String text7 = this.f;
                                    String text8 = item.f;
                                    boolean flag6 = kotlin.jvm.internal.p.b((Object) text7, (Object) text8);
                                    if (flag6) {
                                        String text9 = this.g;
                                        String text10 = item.g;
                                        boolean flag7 = kotlin.jvm.internal.p.b((Object) text9, (Object) text10);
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

    public final N0.k f() {
        return this.b;
    }

    public final I2.T$d g() {
        return this.a;
    }

    public int hashCode() {
        I2.T$d item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        N0.k item2 = this.b;
        int value3 = item2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text = this.c;
        int value6 = text.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        String text2 = this.d;
        int value9 = text2.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        String text3 = this.e;
        int value12 = text3.hashCode();
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        String text4 = this.f;
        int value15 = text4.hashCode();
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        String text5 = this.g;
        int value18 = text5.hashCode();
        return (value17 + value18);
    }

    public String toString() {
        I2.T$d item = this.a;
        N0.k item2 = this.b;
        String text = this.c;
        String text2 = this.d;
        String text3 = this.e;
        String text4 = this.f;
        String text5 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Config(state=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", plusState=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", buyLicenseUrl=");
        stringBuilder.append(text);
        stringBuilder.append(", activateTrialUrl=");
        stringBuilder.append(text2);
        stringBuilder.append(", licenseUrl=");
        stringBuilder.append(text3);
        stringBuilder.append(", activateLicenseUrl=");
        stringBuilder.append(text4);
        stringBuilder.append(", adBlockerUrl=");
        stringBuilder.append(text5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
