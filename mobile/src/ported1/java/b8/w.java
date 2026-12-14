package b8;

/** MemberSignature.kt */
public final class w {
    public static final b8.w$a b;
    public final String a;

    static {
        b8.w$a item = new b8.w$a((kotlin.jvm.internal.h) null);
        b = item;
    }

    public w(String text) {
        this.a = text;
    }

    public w(String text, kotlin.jvm.internal.h item) {
        this(text);
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b8.w;
            if (flag) {
                b8.w item = (b8.w) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String text = this.a;
        return text.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberSignature(signature=");
        String text = this.a;
        stringBuilder.append(text);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
