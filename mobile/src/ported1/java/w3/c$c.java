package w3;

/** PrivateDnsConflict.kt */
public final class c$c implements w3.c {
    public final String a;

    public c$c(String reason) {
        kotlin.jvm.internal.p.g((Object) reason, "reason");
        this.a = reason;
    }

    public boolean a(w3.c item) {
        return w3.c$a.a((w3.c) this, item);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof w3.c$c;
            if (flag) {
                w3.c$c item = (w3.c$c) object;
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

    public String getMessage() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No conflict: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }

    public int hashCode() {
        String text = this.a;
        return text.hashCode();
    }

    public String toString() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("None(reason=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
