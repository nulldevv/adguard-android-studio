package C2;

/** LocaleSwitchAssistant.kt */
public final class b$b extends C2.b {
    public final String a;

    public b$b(String code) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) code, "code");
        this.a = code;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof C2.b$b;
            if (flag) {
                C2.b$b item = (C2.b$b) object;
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
        stringBuilder.append("StoredLanguage(code=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
