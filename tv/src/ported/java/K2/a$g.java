package K2;

/** DnsProvidersParser.kt */
public final class a$g {
    public static final K2.a$g$a g;
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final java.util.List e;
    public final java.util.List f;

    static {
        K2.a$g$a item = new K2.a$g$a((kotlin.jvm.internal.h) null);
        g = item;
    }

    public a$g(int value, int value2, String name, String type, java.util.List upstreams, java.util.List features) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) type, "type");
        kotlin.jvm.internal.p.f((Object) upstreams, "upstreams");
        kotlin.jvm.internal.p.f((Object) features, "features");
        this.a = value;
        this.b = value2;
        this.c = name;
        this.d = type;
        this.e = upstreams;
        this.f = features;
    }

    public final java.util.List a() {
        return this.f;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final java.util.List e() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K2.a$g;
            if (flag) {
                K2.a$g item = (K2.a$g) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    int value3 = this.b;
                    int value4 = item.b;
                    if (value3 == value4) {
                        String text = this.c;
                        String text2 = item.c;
                        boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                        if (flag2) {
                            String text3 = this.d;
                            String text4 = item.d;
                            boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                            if (flag3) {
                                java.util.List list = this.e;
                                java.util.List list2 = item.e;
                                boolean flag4 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
                                if (flag4) {
                                    java.util.List list3 = this.f;
                                    java.util.List list4 = item.f;
                                    boolean flag5 = kotlin.jvm.internal.p.a((Object) list3, (Object) list4);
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
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        int value4 = this.b;
        int value5 = Integer.hashCode(value4);
        int value6 = (value3 + value5);
        int value7 = (value6 * 31);
        String text = this.c;
        int value8 = text.hashCode();
        int value9 = (value7 + value8);
        int value10 = (value9 * 31);
        String text2 = this.d;
        int value11 = text2.hashCode();
        int value12 = (value10 + value11);
        int value13 = (value12 * 31);
        java.util.List list = this.e;
        int value14 = list.hashCode();
        int value15 = (value13 + value14);
        int value16 = (value15 * 31);
        java.util.List list2 = this.f;
        int value17 = list2.hashCode();
        return (value16 + value17);
    }

    public String toString() {
        int value = this.a;
        int value2 = this.b;
        String text = this.c;
        String text2 = this.d;
        java.util.List list = this.e;
        java.util.List list2 = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ServerJson(id=");
        stringBuilder.append(value);
        stringBuilder.append(", providerId=");
        stringBuilder.append(value2);
        stringBuilder.append(", name=");
        stringBuilder.append(text);
        stringBuilder.append(", type=");
        stringBuilder.append(text2);
        stringBuilder.append(", upstreams=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", features=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
