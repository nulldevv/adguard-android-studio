package B1;

/** Filter_N97_b4ffe63840.kt */
public final class a implements a3.b {
    public static final B1.a$a p;
    public int e;
    public String i;
    public String j;
    public String k;
    public boolean l;
    public boolean m;
    public Long n;
    public String o;

    static {
        B1.a$a item = new B1.a$a((kotlin.jvm.internal.h) null);
        p = item;
    }

    public a(int value, String text, String text2, String downloadUrl, boolean flag, boolean flag2, Long item, String filterBody) {
        kotlin.jvm.internal.p.f((Object) downloadUrl, "downloadUrl");
        kotlin.jvm.internal.p.f((Object) filterBody, "filterBody");
        this.e = value;
        this.i = text;
        this.j = text2;
        this.k = downloadUrl;
        this.l = flag;
        this.m = flag2;
        this.n = item;
        this.o = filterBody;
    }

    public final String a() {
        return this.j;
    }

    public final String b() {
        return this.k;
    }

    public final String c() {
        return this.o;
    }

    public final int d() {
        return this.e;
    }

    public final Long e() {
        return this.n;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof B1.a;
            if (flag) {
                B1.a item = (B1.a) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    String text = this.i;
                    String text2 = item.i;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                    if (flag2) {
                        String text3 = this.j;
                        String text4 = item.j;
                        boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                        if (flag3) {
                            String text5 = this.k;
                            String text6 = item.k;
                            boolean flag4 = kotlin.jvm.internal.p.a((Object) text5, (Object) text6);
                            if (flag4) {
                                boolean flag5 = this.l;
                                boolean flag6 = item.l;
                                if (flag5 == flag6) {
                                    boolean flag7 = this.m;
                                    boolean flag8 = item.m;
                                    if (flag7 == flag8) {
                                        Long item2 = this.n;
                                        Long item3 = item.n;
                                        boolean flag9 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                                        if (flag9) {
                                            String text7 = this.o;
                                            String text8 = item.o;
                                            boolean flag10 = kotlin.jvm.internal.p.a((Object) text7, (Object) text8);
                                            if (flag10) {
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
        return true;
    }

    public final String f() {
        return this.i;
    }

    public final boolean g() {
        return this.l;
    }

    public final boolean h() {
        return this.m;
    }

    public int hashCode() {
        int value = this.e;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        String text = this.i;
        if (text != null) {
            int value4 = text.hashCode();
            int value5 = (value3 + value4);
            int value6 = (value5 * 31);
            String text2 = this.j;
            if (text2 != null) {
                int value7 = text2.hashCode();
                int value8 = (value6 + value7);
                int value9 = (value8 * 31);
                String text3 = this.k;
                int value10 = text3.hashCode();
                int value11 = (value9 + value10);
                int value12 = (value11 * 31);
                boolean flag = this.l;
                int value13 = Boolean.hashCode(flag);
                int value14 = (value12 + value13);
                int value15 = (value14 * 31);
                boolean flag2 = this.m;
                int value16 = Boolean.hashCode(flag2);
                int value17 = (value15 + value16);
                int value18 = (value17 * 31);
                Long item = this.n;
                if (item != null) {
                    int value19 = item.hashCode();
                    int value20 = (value18 + value19);
                    int value21 = (value20 * 31);
                    String text4 = this.o;
                    int value22 = text4.hashCode();
                    return (value21 + value22);
                }
                int value23 = (value18 + 0);
                int value24 = (value23 * 31);
                String text5 = this.o;
                int value25 = text5.hashCode();
                return (value24 + value25);
            }
            int value26 = (value6 + 0);
            int value27 = (value26 * 31);
            String text6 = this.k;
            int value28 = text6.hashCode();
            int value29 = (value27 + value28);
            int value30 = (value29 * 31);
            boolean flag3 = this.l;
            int value31 = Boolean.hashCode(flag3);
            int value32 = (value30 + value31);
            int value33 = (value32 * 31);
            boolean flag4 = this.m;
            int value34 = Boolean.hashCode(flag4);
            int value35 = (value33 + value34);
            int value36 = (value35 * 31);
            Long item2 = this.n;
            if (item2 != null) {
                int value37 = item2.hashCode();
                int value38 = (value36 + value37);
                int value39 = (value38 * 31);
                String text7 = this.o;
                int value40 = text7.hashCode();
                return (value39 + value40);
            }
            int value41 = (value36 + 0);
            int value42 = (value41 * 31);
            String text8 = this.o;
            int value43 = text8.hashCode();
            return (value42 + value43);
        }
        int value44 = (value3 + 0);
        int value45 = (value44 * 31);
        String text9 = this.j;
        if (text9 != null) {
            int value46 = text9.hashCode();
            int value47 = (value45 + value46);
            int value48 = (value47 * 31);
            String text10 = this.k;
            int value49 = text10.hashCode();
            int value50 = (value48 + value49);
            int value51 = (value50 * 31);
            boolean flag5 = this.l;
            int value52 = Boolean.hashCode(flag5);
            int value53 = (value51 + value52);
            int value54 = (value53 * 31);
            boolean flag6 = this.m;
            int value55 = Boolean.hashCode(flag6);
            int value56 = (value54 + value55);
            int value57 = (value56 * 31);
            Long item3 = this.n;
            if (item3 != null) {
                int value58 = item3.hashCode();
                int value59 = (value57 + value58);
                int value60 = (value59 * 31);
                String text11 = this.o;
                int value61 = text11.hashCode();
                return (value60 + value61);
            }
            int value62 = (value57 + 0);
            int value63 = (value62 * 31);
            String text12 = this.o;
            int value64 = text12.hashCode();
            return (value63 + value64);
        }
        int value65 = (value45 + 0);
        int value66 = (value65 * 31);
        String text13 = this.k;
        int value67 = text13.hashCode();
        int value68 = (value66 + value67);
        int value69 = (value68 * 31);
        boolean flag7 = this.l;
        int value70 = Boolean.hashCode(flag7);
        int value71 = (value69 + value70);
        int value72 = (value71 * 31);
        boolean flag8 = this.m;
        int value73 = Boolean.hashCode(flag8);
        int value74 = (value72 + value73);
        int value75 = (value74 * 31);
        Long item4 = this.n;
        if (item4 != null) {
            int value76 = item4.hashCode();
            int value77 = (value75 + value76);
            int value78 = (value77 * 31);
            String text14 = this.o;
            int value79 = text14.hashCode();
            return (value78 + value79);
        }
        int value80 = (value75 + 0);
        int value81 = (value80 * 31);
        String text15 = this.o;
        int value82 = text15.hashCode();
        return (value81 + value82);
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.g("id", integer);
        String text = this.i;
        view.b("title", text);
        String text2 = this.j;
        view.b("description", text2);
        String text3 = this.k;
        view.b("downloadUrl", text3);
        boolean flag = this.l;
        Boolean item = Boolean.valueOf(flag);
        view.l("isEnabled", item);
        boolean flag2 = this.m;
        Boolean item2 = Boolean.valueOf(flag2);
        view.l("isTrusted", item2);
        String text4 = this.o;
        view.b("filterBody", text4);
        Long item3 = this.n;
        if (item3 == null) {
            return;
        }
        long value2 = ((Number) item3).longValue();
        Long item4 = Long.valueOf(value2);
        view.c("lastDownloadTime", item4);
    }

    public String toString() {
        int value = this.e;
        String text = this.i;
        String text2 = this.j;
        String text3 = this.k;
        boolean flag = this.l;
        boolean flag2 = this.m;
        Long item = this.n;
        String text4 = this.o;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Filter_N97_b4ffe63840(id=");
        stringBuilder.append(value);
        stringBuilder.append(", title=");
        stringBuilder.append(text);
        stringBuilder.append(", description=");
        stringBuilder.append(text2);
        stringBuilder.append(", downloadUrl=");
        stringBuilder.append(text3);
        stringBuilder.append(", isEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", isTrusted=");
        stringBuilder.append(flag2);
        stringBuilder.append(", lastDownloadTime=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", filterBody=");
        stringBuilder.append(text4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
