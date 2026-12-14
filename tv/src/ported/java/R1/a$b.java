package R1;

/** LocaleSwitchAssistant.kt */
public final class a$b extends R1.a {
    public final String a;

    public a$b(String code) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) code, "code");
        this.a = code;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof R1.a$b;
            if (flag) {
                R1.a$b item = (R1.a$b) object;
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
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StoredLanguage(code=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
