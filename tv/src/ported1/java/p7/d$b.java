package p7;

/** JvmMemberSignature.kt */
public final class d$b extends p7.d {
    public final String a;
    public final String b;

    public d$b(String name, String desc) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) desc, "desc");
        this.a = name;
        this.b = desc;
    }

    public static p7.d$b e(p7.d$b item, String text, String text2, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.d(text, text2);
            }
            String text3 = item.b;
            return item.d(text, text3);
        }
        String text4 = item.a;
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.d(text4, text2);
        }
        String text5 = item.b;
        return item.d(text4, text5);
    }

    public String a() {
        StringBuilder stringBuilder = new StringBuilder();
        String text = this.c();
        stringBuilder.append(text);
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

    public final p7.d$b d(String name, String desc) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) desc, "desc");
        return new p7.d$b(name, desc);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof p7.d$b;
            if (flag) {
                p7.d$b item = (p7.d$b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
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
