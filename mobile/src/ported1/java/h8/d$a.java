package h8;

/** JvmMemberSignature.kt */
public final class d$a extends h8.d {
    public final String a;
    public final String b;

    public d$a(String name, String desc) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) desc, "desc");
        this.a = name;
        this.b = desc;
    }

    public String a() {
        StringBuilder stringBuilder = new StringBuilder();
        String text = this.c();
        stringBuilder.append(text);
        stringBuilder.append((char) 58);
        String text2 = this.b();
        stringBuilder.append(text2);
        return stringBuilder.toString();
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public final String d() {
        return this.a;
    }

    public final String e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof h8.d$a;
            if (flag) {
                h8.d$a item = (h8.d$a) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        return true;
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
        return (value2 + value3);
    }
}
