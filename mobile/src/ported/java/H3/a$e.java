package H3;

/** DnsProvidersParser.kt */
public final class a$e {
    public static final H3.a$e$a g;
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final java.util.List f;

    static {
        H3.a$e$a item = new H3.a$e$a((kotlin.jvm.internal.h) null);
        g = item;
    }

    public a$e(int value, String name, String description, String text, String text2, java.util.List servers) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) description, "description");
        kotlin.jvm.internal.p.g((Object) servers, "servers");
        this.a = value;
        this.b = name;
        this.c = description;
        this.d = text;
        this.e = text2;
        this.f = servers;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.e;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.b;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H3.a$e;
            if (flag) {
                H3.a$e item = (H3.a$e) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag2) {
                        String text3 = this.c;
                        String text4 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                        if (flag3) {
                            String text5 = this.d;
                            String text6 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
                            if (flag4) {
                                String text7 = this.e;
                                String text8 = item.e;
                                boolean flag5 = kotlin.jvm.internal.p.b((Object) text7, (Object) text8);
                                if (flag5) {
                                    java.util.List list = this.f;
                                    java.util.List list2 = item.f;
                                    boolean flag6 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                                    if (flag6) {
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
        return true;
    }

    public final java.util.List f() {
        return this.f;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        String text = this.b;
        int value4 = text.hashCode();
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        String text2 = this.c;
        int value7 = text2.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        String text3 = this.d;
        if (text3 != null) {
            int value10 = text3.hashCode();
            int value11 = (value9 + value10);
            int value12 = (value11 * 31);
            String text4 = this.e;
            if (text4 != null) {
                int value13 = text4.hashCode();
                int value14 = (value12 + value13);
                int value15 = (value14 * 31);
                java.util.List list = this.f;
                int value16 = list.hashCode();
                return (value15 + value16);
            }
            int value17 = (value12 + 0);
            int value18 = (value17 * 31);
            java.util.List list2 = this.f;
            int value19 = list2.hashCode();
            return (value18 + value19);
        }
        int value20 = (value9 + 0);
        int value21 = (value20 * 31);
        String text5 = this.e;
        if (text5 != null) {
            int value22 = text5.hashCode();
            int value23 = (value21 + value22);
            int value24 = (value23 * 31);
            java.util.List list3 = this.f;
            int value25 = list3.hashCode();
            return (value24 + value25);
        }
        int value26 = (value21 + 0);
        int value27 = (value26 * 31);
        java.util.List list4 = this.f;
        int value28 = list4.hashCode();
        return (value27 + value28);
    }

    public String toString() {
        int value = this.a;
        String text = this.b;
        String text2 = this.c;
        String text3 = this.d;
        String text4 = this.e;
        java.util.List list = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProviderJson(providerId=");
        stringBuilder.append(value);
        stringBuilder.append(", name=");
        stringBuilder.append(text);
        stringBuilder.append(", description=");
        stringBuilder.append(text2);
        stringBuilder.append(", logo=");
        stringBuilder.append(text3);
        stringBuilder.append(", homepage=");
        stringBuilder.append(text4);
        stringBuilder.append(", servers=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
