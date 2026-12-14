package H;

/** CertificateInfo.kt */
public final class b {
    public final H.c a;
    public final String b;
    public final String c;
    public final H.a d;
    public final java.util.Date e;
    public final H.a f;
    public final java.util.Date g;

    public b(H.c state, String personalName, String intermediateName, H.a certKeyPair, java.util.Date date, H.a intermediateCertKeyPair, java.util.Date date2) {
        kotlin.jvm.internal.p.f((Object) state, "state");
        kotlin.jvm.internal.p.f((Object) personalName, "personalName");
        kotlin.jvm.internal.p.f((Object) intermediateName, "intermediateName");
        kotlin.jvm.internal.p.f((Object) certKeyPair, "certKeyPair");
        kotlin.jvm.internal.p.f((Object) intermediateCertKeyPair, "intermediateCertKeyPair");
        this.a = state;
        this.b = personalName;
        this.c = intermediateName;
        this.d = certKeyPair;
        this.e = date;
        this.f = intermediateCertKeyPair;
        this.g = date2;
    }

    public final H.a a() {
        return this.d;
    }

    public final H.a b() {
        return this.f;
    }

    public final String c() {
        return this.c;
    }

    public final java.util.Date d() {
        return this.g;
    }

    public final String e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H.b;
            if (flag) {
                H.b item = (H.b) object;
                H.c item2 = this.a;
                H.c item3 = item.a;
                if (item2 == item3) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                    if (flag2) {
                        String text3 = this.c;
                        String text4 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                        if (flag3) {
                            H.a item4 = this.d;
                            H.a item5 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                            if (flag4) {
                                java.util.Date date = this.e;
                                java.util.Date date2 = item.e;
                                boolean flag5 = kotlin.jvm.internal.p.a((Object) date, (Object) date2);
                                if (flag5) {
                                    H.a item6 = this.f;
                                    H.a item7 = item.f;
                                    boolean flag6 = kotlin.jvm.internal.p.a((Object) item6, (Object) item7);
                                    if (flag6) {
                                        java.util.Date date3 = this.g;
                                        java.util.Date date4 = item.g;
                                        boolean flag7 = kotlin.jvm.internal.p.a((Object) date3, (Object) date4);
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

    public final java.util.Date f() {
        return this.e;
    }

    public final H.c g() {
        return this.a;
    }

    public int hashCode() {
        H.c item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        String text = this.b;
        int value3 = text.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text2 = this.c;
        int value6 = text2.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        H.a item2 = this.d;
        int value9 = item2.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        java.util.Date date = this.e;
        if (date != null) {
            int value12 = date.hashCode();
            int value13 = (value11 + value12);
            int value14 = (value13 * 31);
            H.a item3 = this.f;
            int value15 = item3.hashCode();
            int value16 = (value14 + value15);
            int value17 = (value16 * 31);
            java.util.Date date2 = this.g;
            if (date2 != null) {
                int value18 = date2.hashCode();
                return (value17 + value18);
            }
            return (value17 + 0);
        }
        int value19 = (value11 + 0);
        int value20 = (value19 * 31);
        H.a item4 = this.f;
        int value21 = item4.hashCode();
        int value22 = (value20 + value21);
        int value23 = (value22 * 31);
        java.util.Date date3 = this.g;
        if (date3 != null) {
            int value24 = date3.hashCode();
            return (value23 + value24);
        }
        return (value23 + 0);
    }

    public String toString() {
        H.c item = this.a;
        String text = this.b;
        String text2 = this.c;
        H.a item2 = this.d;
        java.util.Date date = this.e;
        H.a item3 = this.f;
        java.util.Date date2 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CertificateInfo(state=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", personalName=");
        stringBuilder.append(text);
        stringBuilder.append(", intermediateName=");
        stringBuilder.append(text2);
        stringBuilder.append(", certKeyPair=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", personalValidationDate=");
        stringBuilder.append((Object) date);
        stringBuilder.append(", intermediateCertKeyPair=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(", intermediateValidationDate=");
        stringBuilder.append((Object) date2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
