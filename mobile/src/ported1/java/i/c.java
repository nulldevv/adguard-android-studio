package i;

/** AppBackendUpdateInfo.kt */
public final class c {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public c(String text, String text2, String updateUrl, String text3) {
        kotlin.jvm.internal.p.g((Object) updateUrl, "updateUrl");
        this.a = text;
        this.b = text2;
        this.c = updateUrl;
        this.d = text3;
    }

    public final String a() {
        return this.d;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof i.c;
            if (flag) {
                i.c item = (i.c) object;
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
            int value10 = (value2 + 0);
            int value11 = (value10 * 31);
            String text5 = this.c;
            int value12 = text5.hashCode();
            int value13 = (value11 + value12);
            int value14 = (value13 * 31);
            String text6 = this.d;
            if (text6 != null) {
                int value15 = text6.hashCode();
                return (value14 + value15);
            }
            return (value14 + 0);
        }
        int value16 = (0 * 31);
        String text7 = this.b;
        if (text7 != null) {
            int value17 = text7.hashCode();
            int value18 = (value16 + value17);
            int value19 = (value18 * 31);
            String text8 = this.c;
            int value20 = text8.hashCode();
            int value21 = (value19 + value20);
            int value22 = (value21 * 31);
            String text9 = this.d;
            if (text9 != null) {
                int value23 = text9.hashCode();
                return (value22 + value23);
            }
            return (value22 + 0);
        }
        int value24 = (value16 + 0);
        int value25 = (value24 * 31);
        String text10 = this.c;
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

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        String text4 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppBackendUpdateInfo(version=");
        stringBuilder.append(text);
        stringBuilder.append(", versionTitle=");
        stringBuilder.append(text2);
        stringBuilder.append(", updateUrl=");
        stringBuilder.append(text3);
        stringBuilder.append(", releaseNotes=");
        stringBuilder.append(text4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
