package H3;

/** DnsProvidersParser.kt */
public final class a$a {
    public static final H3.a$a$a e;
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    static {
        H3.a$a$a item = new H3.a$a$a((kotlin.jvm.internal.h) null);
        e = item;
    }

    public a$a(String name, String type, String description, String logo) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) type, "type");
        kotlin.jvm.internal.p.g((Object) description, "description");
        kotlin.jvm.internal.p.g((Object) logo, "logo");
        this.a = name;
        this.b = type;
        this.c = description;
        this.d = logo;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H3.a$a;
            if (flag) {
                H3.a$a item = (H3.a$a) object;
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
        return (value8 + value9);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        String text4 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FeatureJson(name=");
        stringBuilder.append(text);
        stringBuilder.append(", type=");
        stringBuilder.append(text2);
        stringBuilder.append(", description=");
        stringBuilder.append(text3);
        stringBuilder.append(", logo=");
        stringBuilder.append(text4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
