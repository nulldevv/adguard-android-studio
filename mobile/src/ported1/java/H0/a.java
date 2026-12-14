package H0;

/** OriginalCertificateInfo.kt */
public final class a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final java.util.Date f;
    public final java.util.Date g;
    public final String h;
    public final String i;
    public final java.util.List j;
    public final boolean k;

    public a(String issuedToCommonName, String issuedToOrganization, String issuedByCommonName, String issuedByOrganization, String text, java.util.Date issuedOnDate, java.util.Date expiresOnDate, String text2, String text3, java.util.List subjectAlternativeNames, boolean flag) {
        kotlin.jvm.internal.p.g((Object) issuedToCommonName, "issuedToCommonName");
        kotlin.jvm.internal.p.g((Object) issuedToOrganization, "issuedToOrganization");
        kotlin.jvm.internal.p.g((Object) issuedByCommonName, "issuedByCommonName");
        kotlin.jvm.internal.p.g((Object) issuedByOrganization, "issuedByOrganization");
        kotlin.jvm.internal.p.g((Object) issuedOnDate, "issuedOnDate");
        kotlin.jvm.internal.p.g((Object) expiresOnDate, "expiresOnDate");
        kotlin.jvm.internal.p.g((Object) subjectAlternativeNames, "subjectAlternativeNames");
        this.a = issuedToCommonName;
        this.b = issuedToOrganization;
        this.c = issuedByCommonName;
        this.d = issuedByOrganization;
        this.e = text;
        this.f = issuedOnDate;
        this.g = expiresOnDate;
        this.h = text2;
        this.i = text3;
        this.j = subjectAlternativeNames;
        this.k = flag;
    }

    public final java.util.Date a() {
        return this.g;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.d;
    }

    public final java.util.Date d() {
        return this.f;
    }

    public final String e() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.a;
            if (flag) {
                H0.a item = (H0.a) object;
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
                            String text7 = this.d;
                            String text8 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) text7, (Object) text8);
                            if (flag5) {
                                String text9 = this.e;
                                String text10 = item.e;
                                boolean flag6 = kotlin.jvm.internal.p.b((Object) text9, (Object) text10);
                                if (flag6) {
                                    java.util.Date date = this.f;
                                    java.util.Date date2 = item.f;
                                    boolean flag7 = kotlin.jvm.internal.p.b((Object) date, (Object) date2);
                                    if (flag7) {
                                        java.util.Date date3 = this.g;
                                        java.util.Date date4 = item.g;
                                        boolean flag8 = kotlin.jvm.internal.p.b((Object) date3, (Object) date4);
                                        if (flag8) {
                                            String text11 = this.h;
                                            String text12 = item.h;
                                            boolean flag9 = kotlin.jvm.internal.p.b((Object) text11, (Object) text12);
                                            if (flag9) {
                                                String text13 = this.i;
                                                String text14 = item.i;
                                                boolean flag10 = kotlin.jvm.internal.p.b((Object) text13, (Object) text14);
                                                if (flag10) {
                                                    java.util.List list = this.j;
                                                    java.util.List list2 = item.j;
                                                    boolean flag11 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                                                    if (flag11) {
                                                        boolean flag12 = this.k;
                                                        boolean flag13 = item.k;
                                                        if (flag12 == flag13) {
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
                return false;
            }
            return false;
        }
        return true;
    }

    public final String f() {
        return this.b;
    }

    public final String g() {
        return this.e;
    }

    public final String h() {
        return this.i;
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
        int value6 = text3.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        String text4 = this.d;
        int value9 = text4.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        String text5 = this.e;
        if (text5 != null) {
            int value12 = text5.hashCode();
            int value13 = (value11 + value12);
            int value14 = (value13 * 31);
            java.util.Date date = this.f;
            int value15 = date.hashCode();
            int value16 = (value14 + value15);
            int value17 = (value16 * 31);
            java.util.Date date2 = this.g;
            int value18 = date2.hashCode();
            int value19 = (value17 + value18);
            int value20 = (value19 * 31);
            String text6 = this.h;
            if (text6 != null) {
                int value21 = text6.hashCode();
                int value22 = (value20 + value21);
                int value23 = (value22 * 31);
                String text7 = this.i;
                if (text7 != null) {
                    int value24 = text7.hashCode();
                    int value25 = (value23 + value24);
                    int value26 = (value25 * 31);
                    java.util.List list = this.j;
                    int value27 = list.hashCode();
                    int value28 = (value26 + value27);
                    int value29 = (value28 * 31);
                    boolean flag = this.k;
                    int value30 = Boolean.hashCode(flag);
                    return (value29 + value30);
                }
                int value31 = (value23 + 0);
                int value32 = (value31 * 31);
                java.util.List list2 = this.j;
                int value33 = list2.hashCode();
                int value34 = (value32 + value33);
                int value35 = (value34 * 31);
                boolean flag2 = this.k;
                int value36 = Boolean.hashCode(flag2);
                return (value35 + value36);
            }
            int value37 = (value20 + 0);
            int value38 = (value37 * 31);
            String text8 = this.i;
            if (text8 != null) {
                int value39 = text8.hashCode();
                int value40 = (value38 + value39);
                int value41 = (value40 * 31);
                java.util.List list3 = this.j;
                int value42 = list3.hashCode();
                int value43 = (value41 + value42);
                int value44 = (value43 * 31);
                boolean flag3 = this.k;
                int value45 = Boolean.hashCode(flag3);
                return (value44 + value45);
            }
            int value46 = (value38 + 0);
            int value47 = (value46 * 31);
            java.util.List list4 = this.j;
            int value48 = list4.hashCode();
            int value49 = (value47 + value48);
            int value50 = (value49 * 31);
            boolean flag4 = this.k;
            int value51 = Boolean.hashCode(flag4);
            return (value50 + value51);
        }
        int value52 = (value11 + 0);
        int value53 = (value52 * 31);
        java.util.Date date3 = this.f;
        int value54 = date3.hashCode();
        int value55 = (value53 + value54);
        int value56 = (value55 * 31);
        java.util.Date date4 = this.g;
        int value57 = date4.hashCode();
        int value58 = (value56 + value57);
        int value59 = (value58 * 31);
        String text9 = this.h;
        if (text9 != null) {
            int value60 = text9.hashCode();
            int value61 = (value59 + value60);
            int value62 = (value61 * 31);
            String text10 = this.i;
            if (text10 != null) {
                int value63 = text10.hashCode();
                int value64 = (value62 + value63);
                int value65 = (value64 * 31);
                java.util.List list5 = this.j;
                int value66 = list5.hashCode();
                int value67 = (value65 + value66);
                int value68 = (value67 * 31);
                boolean flag5 = this.k;
                int value69 = Boolean.hashCode(flag5);
                return (value68 + value69);
            }
            int value70 = (value62 + 0);
            int value71 = (value70 * 31);
            java.util.List list6 = this.j;
            int value72 = list6.hashCode();
            int value73 = (value71 + value72);
            int value74 = (value73 * 31);
            boolean flag6 = this.k;
            int value75 = Boolean.hashCode(flag6);
            return (value74 + value75);
        }
        int value76 = (value59 + 0);
        int value77 = (value76 * 31);
        String text11 = this.i;
        if (text11 != null) {
            int value78 = text11.hashCode();
            int value79 = (value77 + value78);
            int value80 = (value79 * 31);
            java.util.List list7 = this.j;
            int value81 = list7.hashCode();
            int value82 = (value80 + value81);
            int value83 = (value82 * 31);
            boolean flag7 = this.k;
            int value84 = Boolean.hashCode(flag7);
            return (value83 + value84);
        }
        int value85 = (value77 + 0);
        int value86 = (value85 * 31);
        java.util.List list8 = this.j;
        int value87 = list8.hashCode();
        int value88 = (value86 + value87);
        int value89 = (value88 * 31);
        boolean flag8 = this.k;
        int value90 = Boolean.hashCode(flag8);
        return (value89 + value90);
    }

    public final String i() {
        return this.h;
    }

    public final java.util.List j() {
        return this.j;
    }

    public final boolean k() {
        return this.k;
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        String text4 = this.d;
        String text5 = this.e;
        java.util.Date date = this.f;
        java.util.Date date2 = this.g;
        String text6 = this.h;
        String text7 = this.i;
        java.util.List list = this.j;
        boolean flag = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OriginalCertificateInfo(issuedToCommonName=");
        stringBuilder.append(text);
        stringBuilder.append(", issuedToOrganization=");
        stringBuilder.append(text2);
        stringBuilder.append(", issuedByCommonName=");
        stringBuilder.append(text3);
        stringBuilder.append(", issuedByOrganization=");
        stringBuilder.append(text4);
        stringBuilder.append(", serialNumber=");
        stringBuilder.append(text5);
        stringBuilder.append(", issuedOnDate=");
        stringBuilder.append((Object) date);
        stringBuilder.append(", expiresOnDate=");
        stringBuilder.append((Object) date2);
        stringBuilder.append(", sha256fingerprint=");
        stringBuilder.append(text6);
        stringBuilder.append(", sha1fingerprint=");
        stringBuilder.append(text7);
        stringBuilder.append(", subjectAlternativeNames=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", valid=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
