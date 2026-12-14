package J;

/** HttpCertificateAssistant.kt */
public final class e$a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public e$a(String text, String text2, String text3, String text4) {
        this.a = text;
        this.b = text2;
        this.c = text3;
        this.d = text4;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof J.e$a;
            if (flag) {
                J.e$a item = (J.e$a) object;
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
        return true;
    }

    public int hashCode() {
        String text = this.a;
        if (text != null) {
            int value = text.hashCode();
            int value2 = (value * 31);
            String text2 = this.b;
            if (text2 != null) {
                int value3 = text2.hashCode();
                int value4 = (value2 + value3);
                int value5 = (value4 * 31);
                String text3 = this.c;
                if (text3 != null) {
                    int value6 = text3.hashCode();
                    int value7 = (value5 + value6);
                    int value8 = (value7 * 31);
                    String text4 = this.d;
                    if (text4 != null) {
                        int value9 = text4.hashCode();
                        return (value8 + value9);
                    }
                    return (value8 + 0);
                }
                int value10 = (value5 + 0);
                int value11 = (value10 * 31);
                String text5 = this.d;
                if (text5 != null) {
                    int value12 = text5.hashCode();
                    return (value11 + value12);
                }
                return (value11 + 0);
            }
            int value13 = (value2 + 0);
            int value14 = (value13 * 31);
            String text6 = this.c;
            if (text6 != null) {
                int value15 = text6.hashCode();
                int value16 = (value14 + value15);
                int value17 = (value16 * 31);
                String text7 = this.d;
                if (text7 != null) {
                    int value18 = text7.hashCode();
                    return (value17 + value18);
                }
                return (value17 + 0);
            }
            int value19 = (value14 + 0);
            int value20 = (value19 * 31);
            String text8 = this.d;
            if (text8 != null) {
                int value21 = text8.hashCode();
                return (value20 + value21);
            }
            return (value20 + 0);
        }
        int value22 = (0 * 31);
        String text9 = this.b;
        if (text9 != null) {
            int value23 = text9.hashCode();
            int value24 = (value22 + value23);
            int value25 = (value24 * 31);
            String text10 = this.c;
            if (text10 != null) {
                int value26 = text10.hashCode();
                int value27 = (value25 + value26);
                int value28 = (value27 * 31);
                String text11 = this.d;
                if (text11 != null) {
                    int value29 = text11.hashCode();
                    return (value28 + value29);
                }
                return (value28 + 0);
            }
            int value30 = (value25 + 0);
            int value31 = (value30 * 31);
            String text12 = this.d;
            if (text12 != null) {
                int value32 = text12.hashCode();
                return (value31 + value32);
            }
            return (value31 + 0);
        }
        int value33 = (value22 + 0);
        int value34 = (value33 * 31);
        String text13 = this.c;
        if (text13 != null) {
            int value35 = text13.hashCode();
            int value36 = (value34 + value35);
            int value37 = (value36 * 31);
            String text14 = this.d;
            if (text14 != null) {
                int value38 = text14.hashCode();
                return (value37 + value38);
            }
            return (value37 + 0);
        }
        int value39 = (value34 + 0);
        int value40 = (value39 * 31);
        String text15 = this.d;
        if (text15 != null) {
            int value41 = text15.hashCode();
            return (value40 + value41);
        }
        return (value40 + 0);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        String text4 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CertificatesStorageState(personalInUserAlias=");
        stringBuilder.append(text);
        stringBuilder.append(", intermediateInUserAlias=");
        stringBuilder.append(text2);
        stringBuilder.append(", personalInSystemAlias=");
        stringBuilder.append(text3);
        stringBuilder.append(", intermediateInSystemAlias=");
        stringBuilder.append(text4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
