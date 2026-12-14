package C2;

/** LocaleSwitchAssistant.kt */
public final class b$a extends C2.b {
    public final String a;

    public b$a(String code) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) code, "code");
        this.a = code;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof C2.b$a;
            if (flag) {
                C2.b$a item = (C2.b$a) object;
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
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClearedToSystem(code=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
