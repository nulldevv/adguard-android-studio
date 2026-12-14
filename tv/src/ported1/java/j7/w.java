package j7;

/** MemberSignature.kt */
public final class w {
    public static final j7.w$a b;
    public final String a;

    static {
        j7.w$a item = new j7.w$a((kotlin.jvm.internal.h) null);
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
            boolean flag = object instanceof j7.w;
            if (flag) {
                j7.w item = (j7.w) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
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
